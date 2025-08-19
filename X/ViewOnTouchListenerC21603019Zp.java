package X;

import Y.AConsumerS106S0100000_19;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.ui.AvatarImageWithLive;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19Zp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class ViewOnTouchListenerC21603019Zp extends AbstractC1312530k9Q implements View.OnTouchListener, View.OnClickListener {
    public final String i;
    public SmartAvatarBorderView j;
    public AvatarImageWithLive k;
    public LiveCircleView l;

    /* renamed from: m, reason: collision with root package name */
    public C0YU2 f4522m;
    public AConsumerS106S0100000_19 n;
    public final float o;
    public final float p;

    @Override // X.AbstractC1312530k9Q
    public final void LIZIZ() {
    }

    @Override // X.AbstractC1312530k9Q
    public final void LIZJ() {
    }

    @Override // X.AbstractC1312530k9Q
    public final void LJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC1312530k9Q
    public final void LJIIJ() {
    }

    @Override // X.AbstractC1312530k9Q
    public final void LJII() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.user_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = (SmartAvatarBorderView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._3z6_res_0x7f0ac27b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.k = (AvatarImageWithLive) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._3zx_res_0x7f0ac272);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.l = (LiveCircleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        SmartAvatarBorderView smartAvatarBorderView = this.j;
        AvatarImageWithLive avatarImageWithLive = null;
        if (smartAvatarBorderView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            smartAvatarBorderView = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(smartAvatarBorderView, this);
        AvatarImageWithLive avatarImageWithLive2 = this.k;
        if (avatarImageWithLive2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarLiveView");
            avatarImageWithLive2 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(avatarImageWithLive2, this);
        SmartAvatarBorderView smartAvatarBorderView2 = this.j;
        if (smartAvatarBorderView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            smartAvatarBorderView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarBorderView2, this);
        AvatarImageWithLive avatarImageWithLive3 = this.k;
        if (avatarImageWithLive3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarLiveView");
        } else {
            avatarImageWithLive = avatarImageWithLive3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageWithLive, this);
        LJIIJJI();
    }

    public final void LJIIJJI() {
        if (this.k == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarLiveView");
        }
        if (this.j == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
        }
        if (this.l == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarBorderView");
        }
        final User author = LJ().getAuthor();
        SmartAvatarBorderView smartAvatarBorderView = null;
        LiveCircleView liveCircleView = null;
        SmartAvatarBorderView smartAvatarBorderView2 = null;
        if (author != null) {
            C0YU2 c0yu2 = this.f4522m;
            if (c0yu2 == null) {
                boolean zIsLive = author.isLive();
                AvatarImageWithLive avatarImageWithLive = this.k;
                if (avatarImageWithLive == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatarLiveView");
                    avatarImageWithLive = null;
                }
                SmartAvatarBorderView smartAvatarBorderView3 = this.j;
                if (smartAvatarBorderView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
                    smartAvatarBorderView3 = null;
                }
                LiveCircleView liveCircleView2 = this.l;
                if (liveCircleView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatarBorderView");
                } else {
                    liveCircleView = liveCircleView2;
                }
                C0YU2 c0yu22 = new C0YU2(zIsLive, avatarImageWithLive, smartAvatarBorderView3, liveCircleView, 0);
                this.f4522m = c0yu22;
                Intrinsics.checkNotNull(c0yu22);
            } else {
                Intrinsics.checkNotNull(c0yu2);
                SmartAvatarBorderView smartAvatarBorderView4 = this.j;
                if (smartAvatarBorderView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
                } else {
                    smartAvatarBorderView2 = smartAvatarBorderView4;
                }
                c0yu2.LJFF = smartAvatarBorderView2;
            }
            if (LJ() != null && LJ().getAuthor() != null) {
                if (this.n == null) {
                    this.n = new AConsumerS106S0100000_19(this, 235);
                }
                if (this.f4522m != null) {
                    this.f.post(new Runnable() { // from class: X.19Zs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewOnTouchListenerC21603019Zp viewOnTouchListenerC21603019Zp = this.a;
                            C0YU2 c0yu23 = viewOnTouchListenerC21603019Zp.f4522m;
                            if (c0yu23 != null) {
                                User author2 = viewOnTouchListenerC21603019Zp.LJ().getAuthor();
                                this.a.getClass();
                                ViewOnTouchListenerC21603019Zp viewOnTouchListenerC21603019Zp2 = this.a;
                                c0yu23.LIZ(author2, viewOnTouchListenerC21603019Zp2.n, viewOnTouchListenerC21603019Zp2.LJ());
                            }
                        }
                    });
                }
            }
            this.f.post(new Runnable() { // from class: X.19Zq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObjectOptJSONObject;
                    AvatarImageWithLive avatarImageWithLive2 = null;
                    if (this.a.LJIILLIIL(author)) {
                        AvatarImageWithLive avatarImageWithLive3 = this.a.k;
                        if (avatarImageWithLive3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAvatarLiveView");
                            avatarImageWithLive3 = null;
                        }
                        avatarImageWithLive3.setBorderColor(R.color.SDQuaternary);
                        ViewOnTouchListenerC21603019Zp viewOnTouchListenerC21603019Zp = this.a;
                        AvatarImageWithLive avatarImageWithLive4 = viewOnTouchListenerC21603019Zp.k;
                        if (avatarImageWithLive4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAvatarLiveView");
                            avatarImageWithLive4 = null;
                        }
                        SmartAvatarBorderView avatarImageView = avatarImageWithLive4.getAvatarImageView();
                        Intrinsics.checkNotNullExpressionValue(avatarImageView, "getAvatarImageView(...)");
                        viewOnTouchListenerC21603019Zp.LJIILJJIL(avatarImageView);
                        ViewOnTouchListenerC21603019Zp viewOnTouchListenerC21603019Zp2 = this.a;
                        User user = author;
                        viewOnTouchListenerC21603019Zp2.getClass();
                        if (user != null && !TextUtils.isEmpty(user.roomData)) {
                            try {
                                jSONObjectOptJSONObject = new JSONObject(user.roomData).optJSONObject("live_status_info");
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.bu.gue1.uiwidget.com3.AvatarComponent", "glivstai", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        } else {
                            jSONObjectOptJSONObject = null;
                        }
                        int iLIZ = AvatarImageWithLive.LIZ(author);
                        AvatarImageWithLive avatarImageWithLive5 = this.a.k;
                        if (avatarImageWithLive5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAvatarLiveView");
                        } else {
                            avatarImageWithLive2 = avatarImageWithLive5;
                        }
                        avatarImageWithLive2.LIZLLL(true, iLIZ, jSONObjectOptJSONObject);
                        ViewOnTouchListenerC21603019Zp viewOnTouchListenerC21603019Zp3 = this.a;
                        viewOnTouchListenerC21603019Zp3.f.post(new RunnableC21603219Zr(viewOnTouchListenerC21603019Zp3));
                        return;
                    }
                    SmartAvatarBorderView smartAvatarBorderView5 = this.a.j;
                    if (smartAvatarBorderView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
                        smartAvatarBorderView5 = null;
                    }
                    smartAvatarBorderView5.setBorderColor(R.color.ConstTextInverse);
                    ViewOnTouchListenerC21603019Zp viewOnTouchListenerC21603019Zp4 = this.a;
                    SmartAvatarBorderView smartAvatarBorderView6 = viewOnTouchListenerC21603019Zp4.j;
                    if (smartAvatarBorderView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
                        smartAvatarBorderView6 = null;
                    }
                    viewOnTouchListenerC21603019Zp4.LJIILJJIL(smartAvatarBorderView6);
                    AvatarImageWithLive avatarImageWithLive6 = this.a.k;
                    if (avatarImageWithLive6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAvatarLiveView");
                    } else {
                        avatarImageWithLive2 = avatarImageWithLive6;
                    }
                    avatarImageWithLive2.LIZJ();
                    ViewOnTouchListenerC21603019Zp viewOnTouchListenerC21603019Zp5 = this.a;
                    viewOnTouchListenerC21603019Zp5.f.post(new RunnableC21603219Zr(viewOnTouchListenerC21603019Zp5));
                }
            });
            return;
        }
        if (this.k == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarLiveView");
        }
        this.f.post(new Runnable() { // from class: X.19Zu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AvatarImageWithLive avatarImageWithLive2 = this.a.k;
                AvatarImageWithLive avatarImageWithLive3 = null;
                if (avatarImageWithLive2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatarLiveView");
                    avatarImageWithLive2 = null;
                }
                avatarImageWithLive2.setVisibility(4);
                AvatarImageWithLive avatarImageWithLive4 = this.a.k;
                if (avatarImageWithLive4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatarLiveView");
                } else {
                    avatarImageWithLive3 = avatarImageWithLive4;
                }
                avatarImageWithLive3.LIZJ();
            }
        });
        this.f.post(new Runnable() { // from class: X.19Zt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SmartAvatarBorderView smartAvatarBorderView5 = this.a.j;
                SmartAvatarBorderView smartAvatarBorderView6 = null;
                if (smartAvatarBorderView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
                    smartAvatarBorderView5 = null;
                }
                smartAvatarBorderView5.setVisibility(0);
                SmartAvatarBorderView smartAvatarBorderView7 = this.a.j;
                if (smartAvatarBorderView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
                } else {
                    smartAvatarBorderView6 = smartAvatarBorderView7;
                }
                smartAvatarBorderView6.setBorderColor(R.color.ConstTextInverse);
            }
        });
        SmartAvatarBorderView smartAvatarBorderView5 = this.j;
        if (smartAvatarBorderView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
        } else {
            smartAvatarBorderView = smartAvatarBorderView5;
        }
        LJIILJJIL(smartAvatarBorderView);
        this.f.post(new RunnableC21603219Zr(this));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIL(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnTouchListenerC21603019Zp.class.getName());
            LJIIL(this, view);
        }
    }

    public final boolean LJIILLIIL(User user) {
        if (!LJIILIIL(LJ())) {
            if (user != null && user.isLive() && !user.isBlock() && !C10W6.LJIIIZ()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LJIILIIL(Aweme aweme) {
        boolean z;
        Boolean boolValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        AwemeSplashInfo splashInfo2 = null;
        if (awemeRawAdLIZIZ2 != null) {
            splashInfo2 = awemeRawAdLIZIZ2.getSplashInfo();
        }
        if (splashInfo2 == null) {
            boolValueOf = Boolean.FALSE;
        } else {
            if (!TextUtils.isEmpty(splashInfo2.getAwesomeSplashId()) && splashInfo2.getSplashFeedType() == 1) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        Intrinsics.checkNotNull(boolValueOf);
        if (!boolValueOf.booleanValue() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) == null) {
            return false;
        }
        return !splashInfo.hasUpdateLiving;
    }

    public final void LJIILJJIL(SmartAvatarBorderView smartAvatarBorderView) {
        String aid;
        List<String> urlList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.i);
        sb.append('_');
        if (LJ() == null) {
            aid = "no_aid";
        } else {
            aid = LJ().getAid();
        }
        sb.append(aid);
        String strRelease = StringBuilderCache.release(sb);
        if (LJ() != null && LJ().getAuthor() != null) {
            User author = LJ().getAuthor();
            Intrinsics.checkNotNull(author);
            if (author.getAvatarThumb() != null) {
                User author2 = LJ().getAuthor();
                Intrinsics.checkNotNull(author2);
                UrlModel avatarThumb = author2.getAvatarThumb();
                if (avatarThumb != null) {
                    urlList = avatarThumb.getUrlList();
                } else {
                    urlList = null;
                }
                if (!CollectionUtils.isEmpty(urlList)) {
                    User author3 = LJ().getAuthor();
                    Intrinsics.checkNotNull(author3);
                    smartAvatarBorderView.LJIIL(author3.getAvatarThumb(), C10K4.LIZ(101), 0, 0, strRelease, true, new DummyImageDisplayListener() { // from class: X.0Lkh
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view, Throwable th) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                        }
                    }, false);
                    return;
                }
            }
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.ic_img_signin_defaultavatar);
        lightenImageRequestBuilderLoad.LJJIZ = true;
        lightenImageRequestBuilderLoad.callerId(strRelease);
        lightenImageRequestBuilderLoad.into(smartAvatarBorderView);
        lightenImageRequestBuilderLoad.display();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC21603019Zp(Fragment fragment, View view) {
        super(fragment, view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = "AvatarComponent";
        this.o = 0.5f;
        this.p = 1.0f;
    }

    public static void LJIIL(ViewOnTouchListenerC21603019Zp viewOnTouchListenerC21603019Zp, View view) {
        String simpleName;
        viewOnTouchListenerC21603019Zp.getClass();
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            ComplianceServiceProvider.businessService().showExitGuestModeDialog(viewOnTouchListenerC21603019Zp.c);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnTouchListenerC21603019Zp.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.gue1.uiwidget.com3.AvatarComponent", "com_ss_android_ugc_aweme_compliance_business_guestmode_uiwidget_component_AvatarComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                Intrinsics.checkNotNull(view);
                view.setAlpha(this.o);
            } else if (numValueOf != null && (numValueOf.intValue() == 3 || numValueOf.intValue() == 1)) {
                Intrinsics.checkNotNull(view);
                if (view.getAlpha() == this.o) {
                    view.setAlpha(this.p);
                    return false;
                }
            }
        }
        return false;
    }
}
