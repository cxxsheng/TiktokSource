package X;

import Y.ACListenerS55S0100000_18;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Rect;
import android.util.Property;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GestureDetectorCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.PublishNewPreviewOptimizeExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishcontainer.VideoPublishScrollView;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0U1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769730U1g extends LogicComponent<InterfaceC758850Tiy> implements InterfaceC758850Tiy, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final Scene a;
    public final ObjectContainer b;
    public final C769730U1g c;
    public final String d;
    public final C680150QfK e;
    public final C680150QfK f;
    public VideoPublishScrollView g;
    public ViewGroup h;
    public FrameLayout i;
    public View j;
    public final Lazy k;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    public final C0TMB s0() {
        return (C0TMB) this.e.getValue(this, l[0]);
    }

    @Override // X.InterfaceC758850Tiy
    public final void Ma0() {
        VideoPublishScrollView videoPublishScrollView;
        VideoPublishScrollView videoPublishScrollView2 = this.g;
        if (videoPublishScrollView2 != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(videoPublishScrollView2) > 0 && (videoPublishScrollView = this.g) != null) {
            videoPublishScrollView.smoothScrollTo(0, 0);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C769730U1g.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C769730U1g.class, "baseCoverApi", "getBaseCoverApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/cover/BaseCoverApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.g = (VideoPublishScrollView) this.a.findViewById(R.id.i5j);
        this.h = (ViewGroup) this.a.findViewById(R.id.i5h);
        this.i = (FrameLayout) this.a.findViewById(R.id.ivn);
        this.j = this.a.findViewById(R.id.i8j);
        if (((InterfaceC748890TJc) this.f.getValue(this, l[1])).wh1() && PublishNewPreviewOptimizeExperiment.LIZ()) {
            View view = this.j;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS55S0100000_18(this, 16));
            }
            VideoPublishScrollView videoPublishScrollView = this.g;
            if (videoPublishScrollView != null) {
                videoPublishScrollView.setGestureDetector(new GestureDetectorCompat(C2274291DtI.LJFF(this), new GestureDetector.SimpleOnGestureListener() { // from class: X.0U1E
                    public final Rect a = new Rect();

                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                        CharSequence text;
                        Intrinsics.checkNotNullParameter(e2, "e2");
                        this.b.s0().C21().LIZ.getGlobalVisibleRect(this.a);
                        if (Intrinsics.areEqual(this.b.s0().i01().getValue(), Boolean.TRUE) && Math.abs(f2) > Math.abs(f) * 2) {
                            CharSequence text2 = this.b.s0().N40().LIZ.getText();
                            if ((text2 == null || text2.length() == 0) && ((text = this.b.s0().C21().LIZ.getText()) == null || text.length() == 0)) {
                                this.b.s0().GX0(C759010TjE.LIZ);
                            } else {
                                int i = this.b.s0().cB0()[1];
                                int i2 = this.a.bottom;
                                int iRoundToInt = MathKt__MathJVMKt.roundToInt(e2.getRawY());
                                if (i > iRoundToInt || iRoundToInt > i2) {
                                    this.b.s0().GX0(C759010TjE.LIZ);
                                }
                            }
                        }
                        return super.onScroll(motionEvent, e2, f, f2);
                    }
                }));
            }
        }
    }

    @Override // X.InterfaceC758850Tiy
    public final void wq(boolean z) {
        VideoPublishScrollView videoPublishScrollView = this.g;
        if (videoPublishScrollView != null) {
            videoPublishScrollView.setForbidScroller(z);
        }
    }

    @Override // X.InterfaceC758850Tiy
    public final Animator FP0(int i) {
        final VideoPublishScrollView videoPublishScrollView = this.g;
        if (videoPublishScrollView != null) {
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(videoPublishScrollView, PropertyValuesHolder.ofInt("scrollY", i));
            if (i > 0) {
                Intrinsics.checkNotNull(objectAnimatorOfPropertyValuesHolder);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfPropertyValuesHolder, new Animator.AnimatorListener(this) { // from class: X.0U1h
                    public DelegateAnimatorListener _d_p;
                    public final /* synthetic */ C769730U1g c;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        VideoPublishScrollView videoPublishScrollView2 = videoPublishScrollView;
                        long scrollBarDefaultDelayBeforeFade = videoPublishScrollView2.getScrollBarDefaultDelayBeforeFade() + videoPublishScrollView.getScrollBarFadeDuration();
                        final VideoPublishScrollView videoPublishScrollView3 = videoPublishScrollView;
                        TimonTransmit.android_view_View_postDelayed(videoPublishScrollView2, new Runnable() { // from class: X.0U1m
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                videoPublishScrollView3.setVerticalScrollBarEnabled(true);
                            }
                        }, scrollBarDefaultDelayBeforeFade);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        videoPublishScrollView.setVerticalScrollBarEnabled(false);
                        C769730U1g c769730U1g = this.c;
                        ViewGroup viewGroup = c769730U1g.h;
                        if (viewGroup != null && viewGroup.indexOfChild((View) c769730U1g.k.getValue()) != -1) {
                            View view = (View) this.c.k.getValue();
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = this.c.a.getView().getHeight();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                                return;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        C769730U1g c769730U1g2 = this.c;
                        ViewGroup viewGroup2 = c769730U1g2.h;
                        if (viewGroup2 == null) {
                            return;
                        }
                        View view2 = (View) c769730U1g2.k.getValue();
                        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-1, this.c.a.getView().getHeight());
                        layoutParams2.topToBottom = R.id.i6u;
                        viewGroup2.addView(view2, layoutParams2);
                    }

                    {
                        this.c = this;
                    }
                });
                return objectAnimatorOfPropertyValuesHolder;
            }
            Intrinsics.checkNotNull(objectAnimatorOfPropertyValuesHolder);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfPropertyValuesHolder, new Animator.AnimatorListener() { // from class: X.0U1i
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    videoPublishScrollView.setVerticalScrollBarEnabled(false);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    C769730U1g c769730U1g = this.a;
                    ViewGroup viewGroup = c769730U1g.h;
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) c769730U1g.k.getValue());
                    }
                    VideoPublishScrollView videoPublishScrollView2 = videoPublishScrollView;
                    long scrollBarDefaultDelayBeforeFade = videoPublishScrollView2.getScrollBarDefaultDelayBeforeFade() + videoPublishScrollView.getScrollBarFadeDuration();
                    final VideoPublishScrollView videoPublishScrollView3 = videoPublishScrollView;
                    TimonTransmit.android_view_View_postDelayed(videoPublishScrollView2, new Runnable() { // from class: X.0U1l
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            videoPublishScrollView3.setVerticalScrollBarEnabled(true);
                        }
                    }, scrollBarDefaultDelayBeforeFade);
                }
            });
            return objectAnimatorOfPropertyValuesHolder;
        }
        return null;
    }

    @Override // X.InterfaceC758850Tiy
    public final Animator UK(boolean z) {
        if (z) {
            final View view = this.j;
            if (view == null) {
                return null;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0U1k
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    view.setVisibility(0);
                }
            });
            objectAnimatorOfFloat.setAutoCancel(true);
            objectAnimatorOfFloat.setDuration(250L);
            return objectAnimatorOfFloat;
        }
        final View view2 = this.j;
        if (view2 == null) {
            return null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, 0.0f);
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0U1j
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                view2.setVisibility(8);
            }
        });
        objectAnimatorOfFloat2.setAutoCancel(true);
        objectAnimatorOfFloat2.setDuration(250L);
        return objectAnimatorOfFloat2;
    }

    public C769730U1g(ObjectContainer diContainer, BasePublishRootScene rootScene) {
        Intrinsics.checkNotNullParameter(rootScene, "rootScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = rootScene;
        this.b = diContainer;
        this.c = this;
        this.d = "VideoPublishContainerComponent";
        this.e = C680170QfM.LIZ(diContainer, C0TMB.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC748890TJc.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 206));
    }
}
