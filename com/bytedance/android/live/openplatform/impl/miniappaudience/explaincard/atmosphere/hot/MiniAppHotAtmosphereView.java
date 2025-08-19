package com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.atmosphere.hot;

import X.C0XNL;
import X.C10743041y;
import X.C1478400oSx;
import X.C1752906my;
import X.InterfaceC1473470oL0;
import X.RunnableC1356420lID;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Animatable;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.atmosphere.hot.MiniAppHotAtmosphereView;
import com.bytedance.android.livesdk.wrds.syncdata.openplatform.ShelfCardAtmosphereSyncData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class MiniAppHotAtmosphereView extends LinearLayout {
    public SimpleDraweeView a;
    public boolean b;
    public ViewGroup c;
    public C10743041y d;
    public Animator e;
    public float f;
    public Animator g;
    public final RunnableC1356420lID h;
    public Integer i;
    public boolean j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6026m;
    public boolean n;
    public final LinkedList<ShelfCardAtmosphereSyncData> o;
    public ShelfCardAtmosphereSyncData p;
    public ShelfCardAtmosphereSyncData q;
    public InterfaceC1473470oL0 r;

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasTransientState() {
        return false;
    }

    public final ShelfCardAtmosphereSyncData getCurrentItem() {
        return this.p;
    }

    private final Paint getBorderPaint() {
        return (Paint) this.f6026m.getValue();
    }

    private final Path getPath() {
        return (Path) this.k.getValue();
    }

    private final Paint getSolidPaint() {
        return (Paint) this.l.getValue();
    }

    public final void LIZJ() {
        ShelfCardAtmosphereSyncData shelfCardAtmosphereSyncDataPoll;
        ViewGroup viewGroup;
        String strLIZ;
        if (this.n && this.e == null && (shelfCardAtmosphereSyncDataPoll = this.o.poll()) != null && (viewGroup = this.c) != null) {
            this.p = shelfCardAtmosphereSyncDataPoll;
            viewGroup.setVisibility(0);
            String strLIZ2 = shelfCardAtmosphereSyncDataPoll.LIZ();
            ShelfCardAtmosphereSyncData shelfCardAtmosphereSyncData = this.p;
            if (shelfCardAtmosphereSyncData != null) {
                strLIZ = shelfCardAtmosphereSyncData.LIZ();
            } else {
                strLIZ = null;
            }
            if (!Intrinsics.areEqual(strLIZ2, strLIZ) || !this.b) {
                this.b = false;
                SimpleDraweeView simpleDraweeView = this.a;
                if (simpleDraweeView != null) {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                    pipelineDraweeControllerBuilder.setUri(shelfCardAtmosphereSyncDataPoll.LIZ());
                    pipelineDraweeControllerBuilder.setAutoPlayAnimations(true);
                    AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
                    abstractDraweeControllerBuild.addControllerListener(new BaseControllerListener<Object>() { // from class: X.0oSz
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                            this.LIZ.b = true;
                        }
                    });
                    simpleDraweeView.setController(abstractDraweeControllerBuild);
                }
            }
            C10743041y c10743041y = this.d;
            if (c10743041y != null) {
                long jLIZIZ = shelfCardAtmosphereSyncDataPoll.LIZIZ();
                C1478400oSx c1478400oSx = new C1478400oSx(new SpannableStringBuilder());
                c1478400oSx.LIZLLL(12, AFLambdaS388S0000000_30.get$arr$(218));
                c1478400oSx.LJ((int) LIZ(1.0f), 0, AFLambdaS388S0000000_30.get$arr$(194));
                c1478400oSx.LIZLLL(20, new ALambdaS56S0100100_30(this, jLIZIZ, 25));
                if (shelfCardAtmosphereSyncDataPoll.LIZIZ() >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    c1478400oSx.LJ((int) LIZ(2.5f), 0, AFLambdaS388S0000000_30.get$arr$(194));
                    c1478400oSx.LIZLLL(13, AFLambdaS388S0000000_30.get$arr$(220));
                }
                c10743041y.setText(new SpannedString(c1478400oSx.LIZ));
            }
            AnimatorSet animatorSetScaleAnimatorOf = AnimatorUtilsKt.scaleAnimatorOf(viewGroup, 1.0f, 1.3f, 1.0f);
            animatorSetScaleAnimatorOf.setDuration(250L);
            AnimatorUtilsKt.doOnEnd(animatorSetScaleAnimatorOf, new ALambdaS914S0100000_30(this, 947));
            this.e = animatorSetScaleAnimatorOf;
            animatorSetScaleAnimatorOf.start();
        }
    }

    public final void setCallback(InterfaceC1473470oL0 interfaceC1473470oL0) {
        this.r = interfaceC1473470oL0;
    }

    public final void setMaxWidth(int i) {
        this.i = Integer.valueOf(i);
    }

    public final float LIZ(float f) {
        return C1752906my.LIZ(getContext(), f);
    }

    public static int LIZLLL(String str) {
        if (StringsKt__StringsKt.isBlank(str)) {
            return 0;
        }
        try {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(str);
                str = StringBuilderCache.release(sb);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min8.exp17.atm.hot43.min164", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            return ViewCompat.MEASURED_STATE_MASK;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min8.exp17.atm.hot43.min164", "com_bytedance_android_live_openplatform_impl_miniappaudience_explaincard_atmosphere_hot_MiniAppHotAtmosphereView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0lID] */
    public MiniAppHotAtmosphereView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = new Runnable() { // from class: X.0lID
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MiniAppHotAtmosphereView miniAppHotAtmosphereView = this.a;
                if (!miniAppHotAtmosphereView.n) {
                    return;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final MiniAppHotAtmosphereView miniAppHotAtmosphereView2 = this.a;
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(miniAppHotAtmosphereView2, 6));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lHh
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        miniAppHotAtmosphereView2.f = 1.0f;
                    }
                });
                valueAnimatorOfFloat.setDuration(160L);
                miniAppHotAtmosphereView.g = valueAnimatorOfFloat;
                Animator animator = this.a.g;
                if (animator != null) {
                    animator.start();
                }
            }
        };
        this.j = true;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(352));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(353));
        this.f6026m = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(context, 47));
        this.o = new LinkedList<>();
        setWillNotDraw(false);
        setClipToPadding(false);
        setOrientation(1);
    }

    public static String LIZIZ(long j) {
        if (j > 9999) {
            if ((j / 1000) % 10 == 0) {
                return String.valueOf(j / 10000);
            }
            String str = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(j / 10000.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        return String.valueOf(j);
    }

    public final void setHotAtmosphereData(ShelfCardAtmosphereSyncData item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ShelfCardAtmosphereSyncData shelfCardAtmosphereSyncDataPeekLast = this.o.peekLast();
        if ((shelfCardAtmosphereSyncDataPeekLast == null && (shelfCardAtmosphereSyncDataPeekLast = this.p) == null) || (shelfCardAtmosphereSyncDataPeekLast.LIZIZ() < item.LIZIZ() && !Intrinsics.areEqual(LIZIZ(shelfCardAtmosphereSyncDataPeekLast.LIZIZ()), LIZIZ(item.LIZIZ())))) {
            this.o.offer(item);
        }
        if (this.n && !this.o.isEmpty()) {
            LIZJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x010a A[PHI: r12
      0x010a: PHI (r12v1 boolean) = (r12v0 boolean), (r12v5 boolean) binds: [B:24:0x0106, B:13:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r21) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.atmosphere.hot.MiniAppHotAtmosphereView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        C10743041y c10743041y;
        int measuredWidth;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE), i2);
        Integer numValueOf = this.i;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(View.MeasureSpec.getSize(i));
        }
        if (getMeasuredWidth() > numValueOf.intValue()) {
            setMeasuredDimension(numValueOf.intValue(), getMeasuredHeight());
        }
        if (getMeasuredWidth() > 0 && (c10743041y = this.d) != null) {
            int measuredWidth2 = (getMeasuredWidth() - getPaddingRight()) - getPaddingLeft();
            SimpleDraweeView simpleDraweeView = this.a;
            if (simpleDraweeView != null) {
                measuredWidth = simpleDraweeView.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            float measuredWidth3 = (measuredWidth2 - measuredWidth) / c10743041y.getMeasuredWidth();
            if (measuredWidth3 < 1.0f) {
                c10743041y.setScaleX(measuredWidth3);
                c10743041y.setScaleY(measuredWidth3);
                c10743041y.setPivotX(0.0f);
                c10743041y.setPivotY(c10743041y.getMeasuredHeight() / 2.0f);
                return;
            }
            c10743041y.setScaleX(1.0f);
            c10743041y.setScaleY(1.0f);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.j = true;
        }
    }
}
