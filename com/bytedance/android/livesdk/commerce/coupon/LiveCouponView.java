package com.bytedance.android.livesdk.commerce.coupon;

import X.C0A43;
import X.C0OPI;
import X.C0XNL;
import X.C1478810oTc;
import X.C1486070ofK;
import X.C1621630sBy;
import X.C1650430swQ;
import X.C1752906my;
import X.C1775590wCI;
import X.C19852012f5;
import X.C1EQP;
import X.C1EQY;
import X.C2240071CfC;
import Y.ACallableS3S1001000_35;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper;
import com.bytedance.android.livesdk.commerce.coupon.LiveCouponView;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class LiveCouponView extends RelativeLayout implements View.OnClickListener, WeakHandler.IHandler {
    public final WeakHandler a;
    public C19852012f5 b;
    public C2240071CfC c;
    public RelativeLayout d;
    public TextView e;
    public TextView f;
    public LottieAnimationView g;
    public LottieAnimationView h;
    public C1EQY i;
    public FrameLayout j;
    public ImageView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public int f6426m;
    public C0OPI n;
    public C0A43 o;
    public C1775590wCI p;
    public String q;
    public ImageView r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public final C1EQP f6427t;

    public final ImageView getMBehindView() {
        return this.s;
    }

    public final int getMButtonState() {
        return this.f6426m;
    }

    public final RelativeLayout getMCenterArea() {
        return this.d;
    }

    public final ImageView getMCloseView() {
        return this.k;
    }

    public final C1EQY getMCouponClick() {
        return this.i;
    }

    public final C0OPI getMCouponMsg() {
        return this.n;
    }

    public final C19852012f5 getMCouponResourcePath() {
        return this.b;
    }

    public final FrameLayout getMCouponView() {
        return this.j;
    }

    public final TextView getMDescView() {
        return this.f;
    }

    public final ImageView getMDoubleCoupon() {
        return this.l;
    }

    public final LottieAnimationView getMDoubleCouponLottie() {
        return this.g;
    }

    public final ImageView getMFrontView() {
        return this.r;
    }

    public final LottieAnimationView getMHappyLottie() {
        return this.h;
    }

    public final C1775590wCI getMHideLottieEntity() {
        return this.p;
    }

    public final C2240071CfC getMLottieHelper() {
        return this.c;
    }

    public final String getMMetaId() {
        return this.q;
    }

    public final TextView getMTryGetButton() {
        return this.e;
    }

    public final void setMButtonState(int i) {
        this.f6426m = i;
    }

    public final void setMCouponClick(C1EQY c1eqy) {
        this.i = c1eqy;
    }

    public final void setMCouponMsg(C0OPI c0opi) {
        this.n = c0opi;
    }

    public final void setMCouponResourcePath(C19852012f5 c19852012f5) {
        this.b = c19852012f5;
    }

    public final void setMHideLottieEntity(C1775590wCI c1775590wCI) {
        this.p = c1775590wCI;
    }

    public final void setMLottieHelper(C2240071CfC c2240071CfC) {
        this.c = c2240071CfC;
    }

    public final void setMMetaId(String str) {
        this.q = str;
    }

    public final void setMBehindView(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.s = imageView;
    }

    public final void setMCenterArea(RelativeLayout relativeLayout) {
        Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
        this.d = relativeLayout;
    }

    public final void setMCloseView(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.k = imageView;
    }

    public final void setMCouponView(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.j = frameLayout;
    }

    public final void setMDescView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.f = textView;
    }

    public final void setMDoubleCoupon(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.l = imageView;
    }

    public final void setMDoubleCouponLottie(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<set-?>");
        this.g = lottieAnimationView;
    }

    public final void setMFrontView(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.r = imageView;
    }

    public final void setMHappyLottie(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<set-?>");
        this.h = lottieAnimationView;
    }

    public final void setMTryGetButton(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.e = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, LiveCouponView.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(C19852012f5 c19852012f5) {
        this.b = c19852012f5;
        if (c19852012f5 != null) {
            try {
                this.s.setImageURI(Uri.parse(c19852012f5.LJI));
                this.r.setImageURI(Uri.parse(c19852012f5.LJFF));
                this.l.setImageURI(Uri.parse(c19852012f5.LJII));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.com2.cou.liv485", "ures2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.com2.cou.liv485", "com_bytedance_android_livesdk_commerce_coupon_LiveCouponView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setActivityData(C0A43 c0a43) {
        String strLJJIII;
        String strLJJIII2;
        this.o = c0a43;
        if (c0a43 != null && c0a43.LIZ == 1 && 1 != 0) {
            TextView textView = this.f;
            String str = c0a43.LIZIZ;
            if (str == null || str.length() == 0 || (strLJJIII = c0a43.LIZIZ) == null) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a37a);
            }
            textView.setText(strLJJIII);
            this.f.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e5c));
            this.f.setAlpha(1.0f);
            this.f.setTextSize(1, 13.0f);
            TextView textView2 = this.e;
            String str2 = c0a43.LIZJ;
            if (str2 == null || str2.length() == 0 || (strLJJIII2 = c0a43.LIZJ) == null) {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a50e);
            }
            textView2.setText(strLJJIII2);
            this.e.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061f31));
            this.e.setTextSize(1, 15.0f);
            this.e.setBackgroundDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086e81));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v39, types: [X.1EQP] */
    public LiveCouponView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "LiveCouponView_<init>_mHandler");
        this.a = weakHandler;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d38f7, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c_n_res_0x7f0a1951);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._08h_res_0x7f0ab0e5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fw__res_0x7f0a2a58);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gbx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.khs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vhb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.j = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dkl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.k = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gbw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.l = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bvl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.s = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jm1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.r = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.e.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06233b));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, this);
        this.f6427t = new Animator.AnimatorListener() { // from class: X.1EQP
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
                this.a.getMDoubleCoupon().setVisibility(4);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                LiveCouponView liveCouponView = this.a;
                C0A43 c0a43 = liveCouponView.o;
                if (c0a43 != null && c0a43.LIZ == 1 && 1 != 0) {
                    C2285241EQd.LIZIZ().LIZ(liveCouponView.a, null, 400);
                    return;
                }
                C19852012f5 c19852012f5 = liveCouponView.b;
                if (c19852012f5 == null) {
                    return;
                }
                C2285241EQd.LIZIZ().LIZ(liveCouponView.a, new ACallableS3S1001000_35(c19852012f5.LJ, 0), 300);
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        C1775590wCI c1775590wCI;
        C1775590wCI c1775590wCI2;
        if (message != null) {
            Integer numValueOf = Integer.valueOf(message.what);
            Object obj = message.obj;
            if (numValueOf != null) {
                if (numValueOf.intValue() == 200) {
                    if ((obj instanceof C1775590wCI) && (c1775590wCI2 = (C1775590wCI) obj) != null && c1775590wCI2.LIZ == 5) {
                        this.p = c1775590wCI2;
                        this.g.cancelAnimation();
                        this.g.setProgress(0.0f);
                        this.g.setVisibility(0);
                        this.l.setVisibility(8);
                        C2240071CfC c2240071CfC = this.c;
                        if (c2240071CfC != null) {
                            c2240071CfC.LIZ(c1775590wCI2, this.g, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (numValueOf == null) {
                    return;
                }
                if (numValueOf.intValue() == 300) {
                    if (!(obj instanceof C1775590wCI) || (c1775590wCI = (C1775590wCI) obj) == null || c1775590wCI.LIZ != 5) {
                        return;
                    }
                    this.j.setVisibility(0);
                    float translationY = this.j.getTranslationY();
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.j, (Property<FrameLayout, Float>) View.TRANSLATION_Y, translationY, (translationY - this.j.getHeight()) + C1752906my.LIZ(getContext(), 2.0f));
                    objectAnimatorOfFloat.setDuration(600L);
                    objectAnimatorOfFloat.start();
                    C2240071CfC c2240071CfC2 = this.c;
                    if (c2240071CfC2 == null) {
                        return;
                    }
                    c2240071CfC2.LIZ(c1775590wCI, this.h, true);
                    return;
                }
                if (numValueOf.intValue() != 400) {
                    return;
                }
                this.j.setVisibility(0);
                this.g.setVisibility(8);
                float translationY2 = this.j.getTranslationY();
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.j, (Property<FrameLayout, Float>) View.TRANSLATION_Y, translationY2, (translationY2 - this.j.getHeight()) + C1752906my.LIZ(getContext(), 25.0f));
                objectAnimatorOfFloat2.setDuration(600L);
                LottieAnimationView lottieAnimationView = this.g;
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(lottieAnimationView, (Property<LottieAnimationView, Float>) View.TRANSLATION_Y, lottieAnimationView.getTranslationY(), -10.0f);
                objectAnimatorOfFloat3.setDuration(500L);
                objectAnimatorOfFloat3.start();
                objectAnimatorOfFloat2.start();
            }
        }
    }

    public static void LIZ(LiveCouponView liveCouponView, View view) throws JSONException {
        String simpleName;
        C1EQY c1eqy;
        String str;
        liveCouponView.getClass();
        if (view != null) {
            if (view.getId() == R.id._08h_res_0x7f0ab0e5) {
                int i = liveCouponView.f6426m;
                if (i == 0) {
                    liveCouponView.f6426m = 2;
                    C1EQY c1eqy2 = liveCouponView.i;
                    if (c1eqy2 != null) {
                        c1eqy2.LIZ(liveCouponView.q, new ALambdaS880S0100000_49(liveCouponView, 85));
                    }
                } else if (i == 2) {
                    C1478810oTc.LIZIZ(liveCouponView.getContext(), C1621630sBy.LJJIII(R.string.__res_0x7f11a09e));
                } else if (i == 1 && liveCouponView.n != null) {
                    IHostCommerceServiceLive iHostCommerceServiceLiveLIZJ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZJ();
                    if (iHostCommerceServiceLiveLIZJ != null) {
                        Context context = liveCouponView.getContext();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("entry_name", "coupon");
                        C0OPI c0opi = liveCouponView.n;
                        if (c0opi == null || (str = c0opi.LIZ) == null) {
                            str = "";
                        }
                        jSONObject.put("coupon_id", str);
                        PlatformMessageHelper.INSTANCE.setFollowGuideBarrier("EC_GOOD_LIST_DIALOG", new C1650430swQ(iHostCommerceServiceLiveLIZJ.showLivePromotionListFragment(context, jSONObject)));
                    }
                    C1EQY c1eqy3 = liveCouponView.i;
                    if (c1eqy3 != null) {
                        c1eqy3.LIZIZ();
                    }
                }
            } else if (view.getId() == R.id.dkl && (c1eqy = liveCouponView.i) != null) {
                c1eqy.onCloseClick();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(liveCouponView.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.com2.cou.liv485", "com_bytedance_android_livesdk_commerce_coupon_LiveCouponView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
