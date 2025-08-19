package com.bytedance.android.livesdk.chatroom.vs_impl.message;

import O.O;
import X.AnonymousClass0701;
import X.C05F3;
import X.C07JV;
import X.C07OP;
import X.C0XNL;
import X.C1621630sBy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1600530rdw;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vs_impl.message.BusinessMsgView;
import com.bytedance.android.livesdk.common.MarqueeTextView;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessBarrageConfigure;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessResourceConfigure;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS85S1200000_3;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class BusinessMsgView extends FrameLayout implements InterfaceC1600530rdw {
    public final C07OP a;
    public final View b;
    public final View c;
    public final View d;
    public final MarqueeTextView e;
    public final ImageView f;
    public final ImageView g;
    public final View h;
    public final ImageView i;
    public boolean j;
    public boolean k;
    public final BusinessMsgView$animationRunnable$1 l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6402m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;

    @Override // X.InterfaceC1600530rdw
    public View getView() {
        return this;
    }

    private final Animation getInAnimation() {
        return (Animation) this.n.getValue();
    }

    private final AnimatorSet getInAnimationSet() {
        return (AnimatorSet) this.f6402m.getValue();
    }

    private final Animation getOutAnimation() {
        return (Animation) this.p.getValue();
    }

    private final AnimatorSet getOutAnimationSet() {
        return (AnimatorSet) this.o.getValue();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_2.mes.bus15", "com_bytedance_android_livesdk_chatroom_vs_impl_message_BusinessMsgView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int rawX;
        int rawY;
        boolean zOnInterceptTouchEvent;
        Rect rect = new Rect();
        this.c.getGlobalVisibleRect(rect);
        if (motionEvent != null) {
            rawX = (int) motionEvent.getRawX();
            rawY = (int) motionEvent.getRawY();
        } else {
            rawX = 0;
            rawY = 0;
        }
        if (rect.contains(rawX, rawY)) {
            zOnInterceptTouchEvent = true;
            this.k = true;
        } else {
            this.k = false;
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_2.mes.bus15", "com_bytedance_android_livesdk_chatroom_vs_impl_message_BusinessMsgView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static Integer LIZLLL(String str, String str2) {
        boolean z;
        boolean z2 = false;
        if (str != null) {
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                z2 = true;
            }
        }
        if (z2) {
            try {
                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_2.mes.bus15", "pacol", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                ALogger.e("BusinessMsgView", O.C("color ", str, " parse fail, scene ", str2));
                return null;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1600530rdw
    public final void LIZJ(final Function0 endAction, boolean z) {
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        if (this.b.getVisibility() == 8) {
            return;
        }
        AnimatorSet inAnimationSet = getInAnimationSet();
        if (inAnimationSet != null) {
            inAnimationSet.cancel();
        }
        if (z) {
            final AnimatorSet outAnimationSet = getOutAnimationSet();
            if (outAnimationSet != null) {
                TimonTransmit.android_animation_Animator_addListener(outAnimationSet, new Animator.AnimatorListener() { // from class: X.0rhN
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        outAnimationSet.removeAllListeners();
                        UtilityKotlinExtentionsKt.LJIJI(this.b);
                        BusinessMsgView businessMsgView = this;
                        TimonTransmit.android_view_View_removeCallbacks(businessMsgView.e, businessMsgView.l);
                        endAction.invoke();
                    }
                });
                if (outAnimationSet.isRunning()) {
                    outAnimationSet.cancel();
                }
                outAnimationSet.start();
                return;
            }
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(this.b);
    }

    public final boolean LJ(final String str, final Function0<Unit> showAction) {
        Intrinsics.checkNotNullParameter(showAction, "showAction");
        if (this.b.getVisibility() == 0) {
            return true;
        }
        AnimatorSet outAnimationSet = getOutAnimationSet();
        if (outAnimationSet != null) {
            outAnimationSet.cancel();
        }
        final AnimatorSet inAnimationSet = getInAnimationSet();
        if (inAnimationSet != null) {
            TimonTransmit.android_animation_Animator_addListener(inAnimationSet, new Animator.AnimatorListener() { // from class: X.0rhM
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    inAnimationSet.removeAllListeners();
                    BusinessMsgView businessMsgView = this;
                    TimonTransmit.android_view_View_post(businessMsgView.e, businessMsgView.l);
                    showAction.invoke();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    UtilityKotlinExtentionsKt.LJIL(this.b);
                    String currentUserId = C1696306dq.LIZ().getCurrentUserId();
                    if (str != null) {
                        C651402Zh<String, Integer> c651402ZhLIZ = LivePluginProperties.BUSINESS_CONFIGURE_SHOW_TIME.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(currentUserId);
                        sb.append('_');
                        sb.append(str);
                        c651402ZhLIZ.put(StringBuilderCache.release(sb), 1);
                    }
                }
            });
            if (inAnimationSet.isRunning()) {
                inAnimationSet.cancel();
            }
            inAnimationSet.start();
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1600530rdw
    public final void LIZIZ(BusinessConfigure businessConfigure, String str) {
        BusinessBarrageConfigure businessBarrageConfigure;
        GradientDrawable gradientDrawable;
        ConstraintLayout.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ConstraintLayout.LayoutParams layoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ConstraintLayout.LayoutParams layoutParams4;
        GradientDrawable gradientDrawable2;
        Intrinsics.checkNotNullParameter(businessConfigure, "businessConfigure");
        BusinessResourceConfigure businessResourceConfigure = businessConfigure.resourceConfig;
        if (businessResourceConfigure != null && (businessBarrageConfigure = businessResourceConfigure.barrageConfig) != null) {
            this.j = false;
            UtilityKotlinExtentionsKt.LJIJI(this.b);
            MarqueeTextView marqueeTextView = this.e;
            marqueeTextView.setTextWithEllipsisImmediately("");
            marqueeTextView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            UtilityKotlinExtentionsKt.LJIJI(this.f);
            UtilityKotlinExtentionsKt.LJIJI(this.g);
            Drawable background = this.h.getBackground();
            if (background instanceof GradientDrawable) {
                gradientDrawable = (GradientDrawable) background;
            } else {
                gradientDrawable = null;
            }
            if (gradientDrawable != null) {
                gradientDrawable.setColor(0);
                gradientDrawable.setStroke(C1621630sBy.LIZJ(1.0f), -1);
                this.h.setBackground(gradientDrawable);
            }
            ViewGroup.LayoutParams layoutParams5 = this.e.getLayoutParams();
            if (layoutParams5 instanceof ConstraintLayout.LayoutParams) {
                layoutParams = (ConstraintLayout.LayoutParams) layoutParams5;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.constrainedWidth = Intrinsics.areEqual("business_info_portrait", str);
            }
            this.e.setIncludeFontPadding(true);
            Integer numLIZLLL = LIZLLL(businessBarrageConfigure.l, "atomsTextColor");
            if (numLIZLLL != null) {
                this.e.setTextColor(numLIZLLL.intValue());
            } else {
                this.e.setTextColor(-1);
            }
            Drawable background2 = this.h.getBackground();
            if ((background2 instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) background2) != null) {
                Integer numLIZLLL2 = LIZLLL(businessBarrageConfigure.j, null);
                if (numLIZLLL2 != null) {
                    gradientDrawable2.setColor(numLIZLLL2.intValue());
                } else {
                    gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66FF308A"));
                }
                Integer numLIZLLL3 = LIZLLL(businessBarrageConfigure.k, null);
                if (numLIZLLL3 != null) {
                    gradientDrawable2.setStroke(C1621630sBy.LIZJ(1.0f), numLIZLLL3.intValue());
                } else {
                    gradientDrawable2.setStroke(C1621630sBy.LIZJ(1.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7FFFE5F1"));
                }
                this.h.setBackground(gradientDrawable2);
            }
            long j = businessConfigure.businessType;
            int i = R.id.ctb;
            if (j == 2) {
                Bitmap bitmap = businessBarrageConfigure.a;
                if (bitmap != null) {
                    this.f.setImageBitmap(bitmap);
                    UtilityKotlinExtentionsKt.LJIL(this.f);
                } else {
                    UtilityKotlinExtentionsKt.LJIJI(this.f);
                }
                Bitmap bitmap2 = businessBarrageConfigure.c;
                if (bitmap2 != null) {
                    this.g.setImageBitmap(bitmap2);
                    UtilityKotlinExtentionsKt.LJIL(this.g);
                } else {
                    UtilityKotlinExtentionsKt.LJIJI(this.g);
                }
                ViewGroup.LayoutParams layoutParams6 = this.e.getLayoutParams();
                if ((layoutParams6 instanceof ConstraintLayout.LayoutParams) && (layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams6) != null) {
                    layoutParams4.setMargins(0, 0, 0, 0);
                    layoutParams4.leftToRight = R.id.ctd;
                    if (businessBarrageConfigure.getJumpIconBitmap() == null) {
                        i = R.id.ctj;
                    }
                    layoutParams4.rightToLeft = i;
                    layoutParams4.leftToLeft = -1;
                    layoutParams4.rightToRight = -1;
                }
                ViewGroup.LayoutParams layoutParams7 = this.i.getLayoutParams();
                if ((layoutParams7 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams7) != null) {
                    marginLayoutParams3.setMargins(C1621630sBy.LIZJ(3.0f), C1621630sBy.LIZJ(1.5f), 0, 0);
                }
            } else if (businessBarrageConfigure.getJumpIconBitmap() != null) {
                ViewGroup.LayoutParams layoutParams8 = this.e.getLayoutParams();
                if ((layoutParams8 instanceof ConstraintLayout.LayoutParams) && (layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams8) != null) {
                    layoutParams3.setMargins(C1621630sBy.LIZJ(12.0f), 0, 0, 0);
                    layoutParams3.leftToLeft = 0;
                    layoutParams3.rightToLeft = R.id.ctb;
                    layoutParams3.leftToRight = -1;
                    layoutParams3.rightToRight = -1;
                }
                ViewGroup.LayoutParams layoutParams9 = this.i.getLayoutParams();
                if ((layoutParams9 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams9) != null) {
                    marginLayoutParams2.setMargins(C1621630sBy.LIZJ(3.0f), C1621630sBy.LIZJ(1.5f), C1621630sBy.LIZJ(8.0f), 0);
                }
            } else {
                ViewGroup.LayoutParams layoutParams10 = this.e.getLayoutParams();
                if ((layoutParams10 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams10) != null) {
                    layoutParams2.setMargins(C1621630sBy.LIZJ(12.0f), 0, C1621630sBy.LIZJ(12.0f), 0);
                    layoutParams2.leftToLeft = 0;
                    layoutParams2.rightToRight = 0;
                    layoutParams2.leftToRight = -1;
                    layoutParams2.rightToLeft = -1;
                }
                ViewGroup.LayoutParams layoutParams11 = this.i.getLayoutParams();
                if ((layoutParams11 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams11) != null) {
                    marginLayoutParams.setMargins(C1621630sBy.LIZJ(3.0f), C1621630sBy.LIZJ(1.5f), 0, 0);
                }
            }
            Bitmap jumpIconBitmap = businessBarrageConfigure.getJumpIconBitmap();
            if (jumpIconBitmap != null) {
                this.i.setImageBitmap(jumpIconBitmap);
                UtilityKotlinExtentionsKt.LJIL(this.i);
            } else {
                UtilityKotlinExtentionsKt.LJIJI(this.i);
            }
            String schema = businessBarrageConfigure.getSchema();
            if (schema != null && schema.length() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, C05F3.LIZ(500L, new ALambdaS85S1200000_3(this, schema, businessConfigure, 0)));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
            }
            if (Intrinsics.areEqual("business_info_portrait", str)) {
                this.e.setTextWithEllipsis(businessBarrageConfigure.i);
            } else {
                this.e.setTextWithEllipsisImmediately(businessBarrageConfigure.i);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v22, types: [com.bytedance.android.livesdk.chatroom.vs_impl.message.BusinessMsgView$animationRunnable$1] */
    public BusinessMsgView(Context context, AttributeSet attributeSet, int i, int i2) throws Throwable {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIL;
        attributeSet = (i2 & 2) != 0 ? null : attributeSet;
        boolean z = false;
        i = (i2 & 4) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, i);
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(null, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtLJJIL = c07jvLJIJI.LJJIL()) != null && interfaceC1162204ZtLJJIL.getValue().booleanValue()) {
            z = true;
        }
        this.a = new C07OP(true, z);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d38bb, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ctf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cte);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ctk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (MarqueeTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ctd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ctj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cte);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ctb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.l = new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.vs_impl.message.BusinessMsgView$animationRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BusinessMsgView businessMsgView = this.a;
                if (!businessMsgView.j) {
                    businessMsgView.e.startMarqueeIfNeed(new ALambdaS916S0100000_32(businessMsgView, 246));
                }
            }
        };
        this.f6402m = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 20));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(context, 41));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 21));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(context, 42));
        UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.InterfaceC1600530rdw
    public final void LIZ(int i, int i2, int i3, int i4, int i5, int i6) {
        ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
        layoutParams.height = i;
        layoutParams.width = i2;
        ViewGroup.LayoutParams layoutParams2 = this.g.getLayoutParams();
        layoutParams2.height = i3;
        layoutParams2.width = i4;
        this.e.setTextSize(1, C1621630sBy.LJJIJ(i5));
        this.d.getLayoutParams().height = i6;
    }
}
