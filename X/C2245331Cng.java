package X;

import Y.ACListenerS40S0100000_2;
import Y.AUListenerS0S0100001_1;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1Cng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245331Cng extends BaseBannerView {
    public final View a;
    public final View b;
    public final CircleImageView c;
    public final FrameLayout d;
    public final DmtTextView e;
    public final DuxTextView f;
    public final DmtTextView g;
    public final DmtTextView h;
    public final FrameLayout i;
    public final RemoteImageView j;
    public final FrameLayout k;
    public final RelativeLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final RelativeLayout f4665m;
    public final ConstraintLayout n;
    public final RemoteImageView o;
    public final DmtTextView p;
    public final DmtTextView q;
    public InterfaceC1861020yQ5 r;
    public Function1<? super Integer, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final int f4666t;
    public NotificationContent u;
    public InterfaceC2245341Cnh v;
    public LiveCircleView w;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object obj = this.v;
        if (obj != null) {
            ((C0YU2) obj).LJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Object obj = this.v;
        if (obj != null) {
            ((C0YU2) obj).LIZJ();
        }
    }

    public C2245331Cng() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d1cba, this);
        this.a = viewInflate;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content);
        this.c = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_iv);
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bev);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.si5);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dfx);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rya);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ehv);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxe);
        this.i = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_container);
        this.j = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3z6_res_0x7f0ac27b);
        this.k = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bd5);
        this.l = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u8a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u7_);
        this.f4665m = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.r_c_res_0x7f0a78d6);
        this.n = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o6n);
        this.o = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o6p);
        this.p = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o6s);
        this.q = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o6r);
        this.f4666t = UIUtils.getStatusBarHeight(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS40S0100000_2(this, 2851));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
        this.s = function1;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowDismiss(boolean z) throws JSONException {
        if (z) {
            C2245971Coi.LJIIIIZZ(this.u, "slide_up", null, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.NotificationWidget", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_NotificationWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void showBannerContent(BannerInfo content) {
        boolean z;
        C10935049i c10935049iLLLLL;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof NotificationContent)) {
            return;
        }
        NotificationContent notificationContent = (NotificationContent) content;
        this.u = notificationContent;
        if (notificationContent.getType() != 14 && notificationContent.getType() != 16) {
            this.n.setVisibility(8);
            CircleImageView mAvatarIv = this.c;
            Intrinsics.checkNotNullExpressionValue(mAvatarIv, "mAvatarIv");
            Integer conversationType = notificationContent.getConversationType();
            int i2 = IMEnum.ConversationType.GROUP_CHAT;
            if (conversationType != null && conversationType.intValue() == i2) {
                z = true;
            } else {
                z = false;
            }
            C1749930vWu.LIZ(mAvatarIv, z);
            this.k.setVisibility(0);
            this.l.setVisibility(8);
            this.d.setVisibility(8);
            this.f.setVisibility(8);
            InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.r;
            if (interfaceC1861020yQ5 != null) {
                interfaceC1861020yQ5.setViewVisibility(8);
            }
            if (notificationContent.getType() == 4) {
                if (getContext() != null) {
                    ViewGroup.LayoutParams layoutParams = this.k.getLayoutParams();
                    layoutParams.height = (int) UIUtils.dip2Px(getContext(), 42.0f);
                    layoutParams.width = (int) UIUtils.dip2Px(getContext(), 42.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, layoutParams);
                    ViewGroup.LayoutParams layoutParams2 = this.c.getLayoutParams();
                    layoutParams2.height = (int) UIUtils.dip2Px(getContext(), 42.0f);
                    layoutParams2.width = (int) UIUtils.dip2Px(getContext(), 42.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams2);
                }
                if (notificationContent.getAvatar() != null) {
                    ImFrescoHelper.LIZ(this.c, notificationContent.getAvatar(), "NotificationWidget");
                } else {
                    ImFrescoHelper.LIZIZ(this.c, notificationContent.getAvatarUrl(), "NotificationWidget1");
                }
                IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
                C2246781Cq1 c2246781Cq1LJJLIIIJILLIZJL = null;
                if (proxy != null && proxy.getLiveProxy() != null) {
                    c10935049iLLLLL = LiveOuterService.LLLLLLIL().LLLLL(getContext());
                } else {
                    c10935049iLLLLL = null;
                }
                if (c10935049iLLLLL instanceof LiveCircleView) {
                    this.w = c10935049iLLLLL;
                    C0YGY.LIZ("premiere".equals(notificationContent.getEpisodeStage()), this.w);
                    LiveCircleView liveCircleView = this.w;
                    if (liveCircleView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveCircleView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.llx).getLayoutParams());
                    }
                    int iDip2Px = (int) UIUtils.dip2Px(getContext(), 3.0f);
                    LiveCircleView liveCircleView2 = this.w;
                    if (liveCircleView2 != null) {
                        liveCircleView2.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
                    }
                    this.i.addView(this.w, 0);
                }
                this.j.setVisibility(0);
                IIMMainProxy proxy2 = C1754270vdu.LIZ().getProxy();
                if (proxy2 != null && proxy2.getLiveProxy() != null) {
                    c2246781Cq1LJJLIIIJILLIZJL = LiveOuterService.LLLLLLIL().LJJLIIIJILLIZJL();
                }
                this.v = c2246781Cq1LJJLIIIJILLIZJL;
                RemoteImageView remoteImageView = this.j;
                if ("premiere".equals(notificationContent.getEpisodeStage())) {
                    i = R.drawable.im_ic_im_live_avatar_premiere;
                } else {
                    i = R.drawable.im_ic_im_live_avatar;
                }
                remoteImageView.setBackgroundResource(i);
                Object obj = this.v;
                if (obj != null) {
                    ((C0YU2) obj).LIZIZ(this.k, this.w);
                }
                Object obj2 = this.v;
                if (obj2 != null) {
                    ((C0YU2) obj2).LIZLLL(0);
                }
                Object obj3 = this.v;
                if (obj3 != null) {
                    ((C0YU2) obj3).LJI();
                }
                String conversationId = notificationContent.getConversationId();
                if (conversationId != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.y_m)) != null) {
                    if (this.r == null) {
                        this.r = C20553215Nv.LIZIZ.LJIILLIIL();
                    }
                    StreakUIConfigParams.Companion.getClass();
                    C1849310y7C c1849310y7C = new C1849310y7C();
                    c1849310y7C.LIZ.setIconWidth(14);
                    c1849310y7C.LIZ.setIconHeight(18);
                    c1849310y7C.LIZ.setIcon2TextMargin(2);
                    c1849310y7C.LIZ.setTextSizeDp(14);
                    C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, conversationId, "inner_push", false, c1849310y7C.LIZ, 32);
                    DuxTextView duxTextView = this.f;
                    if (duxTextView != null) {
                        duxTextView.setVisibility(8);
                    }
                    InterfaceC1861020yQ5 interfaceC1861020yQ52 = this.r;
                    if (interfaceC1861020yQ52 != null) {
                        interfaceC1861020yQ52.setViewVisibility(0);
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    InterfaceC1861020yQ5 interfaceC1861020yQ53 = this.r;
                    if (interfaceC1861020yQ53 != null) {
                        interfaceC1861020yQ53.LIZ(c15ny);
                    }
                }
            }
            this.g.setText(notificationContent.getSecondTitle());
            this.e.setText(notificationContent.getTitle());
            this.h.setText(notificationContent.getDescription());
            return;
        }
        this.n.setVisibility(0);
        this.f4665m.setVisibility(8);
        this.p.setText(notificationContent.getTitle());
        this.q.setText(notificationContent.getDescription());
        if (notificationContent.getAvatar() != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(this.o);
            c555440Ljf.LIZ.setUrlModel(notificationContent.getAvatar());
            c555440Ljf.LIZ("cause_NotificationWidget1");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            return;
        }
        C555440Ljf c555440Ljf2 = new C555440Ljf(this.o);
        c555440Ljf2.LIZ("cause_NotificationWidget2");
        c555440Ljf2.LIZ.setConfig(Bitmap.Config.ARGB_8888);
        String avatarUrl = notificationContent.getAvatarUrl();
        FrescoLoadParams frescoLoadParams = c555440Ljf2.LIZ;
        frescoLoadParams.LIZLLL = avatarUrl;
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void showAnimation(Function0<Unit> function0, Function0<Unit> function02) {
        if (canExeAnim()) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a, "translationY", (-UIUtils.dip2Px(getContext(), 80.0f)) - this.f4666t, 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void hideAnimation(boolean z, Function0<Unit> function0) {
        if (canExeAnim() && z) {
            float f = (-getMeasuredHeight()) - this.f4666t;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a, "translationY", 0.0f, f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100001_1(f, function0, 17));
            objectAnimatorOfFloat.start();
            return;
        }
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }
}
