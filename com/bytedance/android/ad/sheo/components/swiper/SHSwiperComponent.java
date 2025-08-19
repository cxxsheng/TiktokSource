package com.bytedance.android.ad.sheo.components.swiper;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.android.ad.sheo.SHComponent;
import com.bytedance.android.ad.sheo.SHEngine;
import com.bytedance.android.ad.sheo.SHLogger;
import com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent;
import com.bytedance.android.ad.sheo.components.swiper.pagetransformer.ModeCarryTransformer;
import com.bytedance.android.ad.sheo.components.swiper.pagetransformer.ModeCoverFlowTransformer;
import com.bytedance.android.ad.sheo.p003native.SheoNative;
import com.bytedance.android.ad.sheo.utils.CoroutineExtendKt;
import com.bytedance.android.ad.sheo.utils.ICoroutineJobManager;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class SHSwiperComponent extends SHComponent<ViewPager2> implements ICoroutineJobManager {
    public SHSwiperViewPagerAdapter adapter;
    public boolean autoPlay;
    public final Context context;
    public SHSwiperDirection direction;
    public long duration;
    public long interval;
    public boolean isCircular;
    public boolean isFirstLoad;
    public boolean isPlaying;
    public final List<Job> jobList;
    public int mode;
    public ViewPager2 viewPager;

    @Override // com.bytedance.android.ad.sheo.utils.ICoroutineJobManager
    public void cancelAllJob() {
        ICoroutineJobManager.DefaultImpls.cancelAllJob(this);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.bytedance.android.ad.sheo.utils.ICoroutineJobManager
    public List<Job> getJobList() {
        return this.jobList;
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void release() {
        super.release();
        cancelAllJob();
    }

    public final void stop() {
        cancelAllJob();
        this.isPlaying = false;
    }

    private final boolean isVertical() {
        SHSwiperDirection sHSwiperDirection = this.direction;
        if (sHSwiperDirection != SHSwiperDirection.Vertical && sHSwiperDirection != SHSwiperDirection.VerticalReverse) {
            return false;
        }
        return true;
    }

    public final boolean isReverse() {
        SHSwiperDirection sHSwiperDirection = this.direction;
        if (sHSwiperDirection != SHSwiperDirection.VerticalReverse && sHSwiperDirection != SHSwiperDirection.HorizontalReverse) {
            return false;
        }
        return true;
    }

    private final void play() {
        cancelAllJob();
        BuildersKt__Builders_commonKt.launch$default(CoroutineExtendKt.MainImmediateScope(this), null, null, new AnonymousClass1(null), 3, null);
        this.isPlaying = true;
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public ViewPager2 createView() {
        ViewPager2 viewPager2 = new ViewPager2(this.context);
        this.viewPager = viewPager2;
        viewPager2.setUserInputEnabled(false);
        viewPager2.getOffscreenPageLimit();
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent$createView$1$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i) {
                SheoNative sheoNative = this.this$0.getSheoNative();
                if (sheoNative != null) {
                    SHSwiperComponent sHSwiperComponent = this.this$0;
                    int realPosition = sHSwiperComponent.adapter.getRealPosition(i);
                    int realItemCount = sHSwiperComponent.adapter.getRealItemCount();
                    if (sHSwiperComponent.isReverse()) {
                        if (realItemCount > 0) {
                            sheoNative.sendSwiperEvent(sheoNative.getId(), sHSwiperComponent.getNodeId(), (realItemCount - realPosition) - 1);
                            return;
                        }
                        return;
                    }
                    sheoNative.sendSwiperEvent(sheoNative.getId(), sHSwiperComponent.getNodeId(), realPosition);
                }
            }
        });
        return viewPager2;
    }

    private final void start() {
        SHLogger.INSTANCE.alogI("swiper start");
        ViewPager2 viewPager2 = this.viewPager;
        if (viewPager2 != null) {
            viewPager2.setAdapter(this.adapter);
        }
        if (isReverse()) {
            ViewPager2 viewPager22 = this.viewPager;
            if (viewPager22 != null) {
                viewPager22.setCurrentItem(this.adapter.getItemCount() - 1, false);
            }
        } else {
            ViewPager2 viewPager23 = this.viewPager;
            if (viewPager23 != null) {
                viewPager23.setCurrentItem(0, false);
            }
        }
        if (this.autoPlay) {
            play();
        }
    }

    public final boolean needNext() {
        ViewPager2 viewPager2 = this.viewPager;
        if (viewPager2 == null) {
            return false;
        }
        int currentItem = viewPager2.getCurrentItem();
        if (this.adapter.getRealItemCount() < 2) {
            return false;
        }
        if (this.isCircular) {
            return true;
        }
        if (isReverse() && this.adapter.getRealPosition(currentItem) == 0) {
            return false;
        }
        if (isReverse() && currentItem == this.adapter.getRealItemCount() - 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void renderSelf() {
        super.renderSelf();
        setDirection(getIntProperties()[4]);
        this.duration = (long) getFloatProperties()[31];
        this.interval = (long) getFloatProperties()[32];
        this.isCircular = getBooleanProperties()[0];
        this.mode = getIntProperties()[3];
        boolean z = getBooleanProperties()[1];
        if (this.isFirstLoad) {
            this.isFirstLoad = false;
        } else if (this.autoPlay != z) {
            if (z) {
                play();
            } else {
                stop();
            }
        }
        this.autoPlay = z;
    }

    @Override // com.bytedance.android.ad.sheo.utils.ICoroutineJobManager
    public void addJob(Job job) {
        ICoroutineJobManager.DefaultImpls.addJob(this, job);
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void addChild(SHComponent<View> child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (isReverse()) {
            getMChildren().add(0, child);
        } else {
            getMChildren().add(child);
        }
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void applyLayout(SHComponent<?> component) {
        Intrinsics.checkNotNullParameter(component, "component");
        View view = component.getView();
        view.measure(View.MeasureSpec.makeMeasureSpec(component.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(component.getHeight(), 1073741824));
        view.layout(component.getX(), component.getY(), component.getX() + component.getWidth(), component.getY() + component.getHeight());
    }

    @DebugMetadata(c = "com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent$play$1", f = "SHSwiperComponent.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent$play$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SHSwiperComponent.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004c A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004a -> B:6:0x000e). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r11.label
                r0 = 1
                if (r2 == 0) goto L6c
                if (r2 != r0) goto L73
                kotlin.ResultKt.throwOnFailure(r12)
            Le:
                com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent r2 = com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent.this
                androidx.viewpager2.widget.ViewPager2 r2 = r2.viewPager
                if (r2 == 0) goto L70
                int r3 = r2.getCurrentItem()
                com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent r2 = com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent.this
                boolean r2 = r2.needNext()
                if (r2 == 0) goto L66
                com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent r2 = com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent.this
                boolean r2 = r2.isReverse()
                if (r2 == 0) goto L4d
                com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent r2 = com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent.this
                androidx.viewpager2.widget.ViewPager2 r4 = r2.viewPager
                if (r4 == 0) goto L40
                int r5 = r3 + (-1)
                long r6 = r2.duration
                com.bytedance.android.ad.sheo.components.swiper.SHSwiperDirection r8 = r2.direction
                com.bytedance.android.ad.sheo.SHEngine r9 = r2.getEngine()
                android.view.animation.AccelerateDecelerateInterpolator r10 = new android.view.animation.AccelerateDecelerateInterpolator
                r10.<init>()
                com.bytedance.android.ad.sheo.components.swiper.SwiperExtendKt.setCurrentItem(r4, r5, r6, r8, r9, r10)
            L40:
                com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent r2 = com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent.this
                long r2 = r2.interval
                r11.label = r0
                java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r2, r11)
                if (r2 != r1) goto Le
                return r1
            L4d:
                com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent r2 = com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent.this
                androidx.viewpager2.widget.ViewPager2 r4 = r2.viewPager
                if (r4 == 0) goto L40
                int r5 = r3 + 1
                long r6 = r2.duration
                com.bytedance.android.ad.sheo.components.swiper.SHSwiperDirection r8 = r2.direction
                com.bytedance.android.ad.sheo.SHEngine r9 = r2.getEngine()
                android.view.animation.AccelerateDecelerateInterpolator r10 = new android.view.animation.AccelerateDecelerateInterpolator
                r10.<init>()
                com.bytedance.android.ad.sheo.components.swiper.SwiperExtendKt.setCurrentItem(r4, r5, r6, r8, r9, r10)
                goto L40
            L66:
                com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent r2 = com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent.this
                r2.stop()
                goto L40
            L6c:
                kotlin.ResultKt.throwOnFailure(r12)
                goto L40
            L70:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L73:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final void setDirection(int i) {
        ViewPager2 viewPager2;
        for (SHSwiperDirection sHSwiperDirection : SHSwiperDirection.values()) {
            if (sHSwiperDirection.ordinal() == i) {
                this.direction = sHSwiperDirection;
                if (i != SHSwiperDirection.Vertical.ordinal() && i != SHSwiperDirection.VerticalReverse.ordinal()) {
                    if ((i == SHSwiperDirection.Horizontal.ordinal() || i == SHSwiperDirection.HorizontalReverse.ordinal()) && (viewPager2 = this.viewPager) != null) {
                        viewPager2.setOrientation(0);
                        return;
                    }
                    return;
                }
                ViewPager2 viewPager22 = this.viewPager;
                if (viewPager22 == null) {
                    return;
                }
                viewPager22.setOrientation(1);
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final void setMode$lambda$10(SHSwiperComponent this$0) {
        int height;
        int width;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ViewPager2 viewPager2 = this$0.viewPager;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(1);
            View childAt = viewPager2.getChildAt(0);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView = (RecyclerView) childAt;
            if (!this$0.isVertical()) {
                ViewPager2 viewPager22 = this$0.viewPager;
                if (viewPager22 != null) {
                    width = viewPager22.getWidth();
                } else {
                    width = 0;
                }
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(width * 0.2f);
                recyclerView.setPadding(iRoundToInt, 0, iRoundToInt, 0);
            } else {
                ViewPager2 viewPager23 = this$0.viewPager;
                if (viewPager23 != null) {
                    height = viewPager23.getHeight();
                } else {
                    height = 0;
                }
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(height * 0.2f);
                recyclerView.setPadding(0, iRoundToInt2, 0, iRoundToInt2);
            }
            recyclerView.setClipToPadding(false);
        }
    }

    public static final void setMode$lambda$13(SHSwiperComponent this$0) {
        int height;
        int width;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ViewPager2 viewPager2 = this$0.viewPager;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(1);
            View childAt = viewPager2.getChildAt(0);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView = (RecyclerView) childAt;
            if (!this$0.isVertical()) {
                ViewPager2 viewPager22 = this$0.viewPager;
                if (viewPager22 != null) {
                    width = viewPager22.getWidth();
                } else {
                    width = 0;
                }
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(width * 0.2f);
                recyclerView.setPadding(iRoundToInt, 0, iRoundToInt, 0);
            } else {
                ViewPager2 viewPager23 = this$0.viewPager;
                if (viewPager23 != null) {
                    height = viewPager23.getHeight();
                } else {
                    height = 0;
                }
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(height * 0.2f);
                recyclerView.setPadding(0, iRoundToInt2, 0, iRoundToInt2);
            }
            recyclerView.setClipToPadding(false);
        }
    }

    public static final void setMode$lambda$4(SHSwiperComponent this$0) {
        int height;
        int width;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ViewPager2 viewPager2 = this$0.viewPager;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(1);
            View childAt = viewPager2.getChildAt(0);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView = (RecyclerView) childAt;
            if (!this$0.isVertical()) {
                ViewPager2 viewPager22 = this$0.viewPager;
                if (viewPager22 != null) {
                    width = viewPager22.getWidth();
                } else {
                    width = 0;
                }
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(width * 0.1f);
                recyclerView.setPadding(iRoundToInt, 0, iRoundToInt, 0);
            } else {
                ViewPager2 viewPager23 = this$0.viewPager;
                if (viewPager23 != null) {
                    height = viewPager23.getHeight();
                } else {
                    height = 0;
                }
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(height * 0.1f);
                recyclerView.setPadding(0, iRoundToInt2, 0, iRoundToInt2);
            }
            recyclerView.setClipToPadding(false);
        }
        ViewPager2 viewPager24 = this$0.viewPager;
        if (viewPager24 != null) {
            viewPager24.setPageTransformer(null);
        }
    }

    public static final void setMode$lambda$7(SHSwiperComponent this$0) {
        int height;
        int width;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ViewPager2 viewPager2 = this$0.viewPager;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(1);
            View childAt = viewPager2.getChildAt(0);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView = (RecyclerView) childAt;
            if (!this$0.isVertical()) {
                ViewPager2 viewPager22 = this$0.viewPager;
                if (viewPager22 != null) {
                    width = viewPager22.getWidth();
                } else {
                    width = 0;
                }
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(width * 0.2f);
                recyclerView.setPadding(iRoundToInt, 0, iRoundToInt, 0);
            } else {
                ViewPager2 viewPager23 = this$0.viewPager;
                if (viewPager23 != null) {
                    height = viewPager23.getHeight();
                } else {
                    height = 0;
                }
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(height * 0.2f);
                recyclerView.setPadding(0, iRoundToInt2, 0, iRoundToInt2);
            }
            recyclerView.setClipToPadding(false);
        }
    }

    public final void setMode(int i) {
        this.mode = i;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        ViewPager2 viewPager2 = this.viewPager;
                        if (viewPager2 != null) {
                            TimonTransmit.android_view_View_post(viewPager2, new Runnable() { // from class: X.18mX
                                @Override // java.lang.Runnable
                                public final void run() {
                                    SHSwiperComponent.setMode$lambda$13(this.a);
                                }
                            });
                        }
                        ViewPager2 viewPager22 = this.viewPager;
                        if (viewPager22 != null) {
                            viewPager22.setPageTransformer(new ModeCarryTransformer(isVertical()));
                            return;
                        }
                        return;
                    }
                    return;
                }
                ViewPager2 viewPager23 = this.viewPager;
                if (viewPager23 != null) {
                    TimonTransmit.android_view_View_post(viewPager23, new Runnable() { // from class: X.18mW
                        @Override // java.lang.Runnable
                        public final void run() {
                            SHSwiperComponent.setMode$lambda$10(this.a);
                        }
                    });
                }
                ViewPager2 viewPager24 = this.viewPager;
                if (viewPager24 == null) {
                    return;
                }
                viewPager24.setPageTransformer(null);
                return;
            }
            ViewPager2 viewPager25 = this.viewPager;
            if (viewPager25 != null) {
                TimonTransmit.android_view_View_post(viewPager25, new Runnable() { // from class: X.18mV
                    @Override // java.lang.Runnable
                    public final void run() {
                        SHSwiperComponent.setMode$lambda$7(this.a);
                    }
                });
            }
            ViewPager2 viewPager26 = this.viewPager;
            if (viewPager26 == null) {
                return;
            }
            viewPager26.setPageTransformer(new ModeCoverFlowTransformer(isVertical()));
            return;
        }
        ViewPager2 viewPager27 = this.viewPager;
        if (viewPager27 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(viewPager27, new Runnable() { // from class: X.18mU
            @Override // java.lang.Runnable
            public final void run() {
                SHSwiperComponent.setMode$lambda$4(this.a);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHSwiperComponent(Context context, SHEngine engine) {
        super(context, engine);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.context = context;
        this.adapter = new SHSwiperViewPagerAdapter(getMChildren());
        this.interval = 1000L;
        this.autoPlay = true;
        this.isCircular = true;
        this.duration = 500L;
        this.direction = SHSwiperDirection.Horizontal;
        this.isFirstLoad = true;
        this.jobList = new ArrayList();
    }
}
