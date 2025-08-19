package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.widget.AvatarImageWithVerifyAndLive2;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.UserVerify;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YGL, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YGL {
    public final ViewGroup LIZ;
    public AvatarImageWithVerifyAndLive2 LIZIZ;
    public LiveCircleView LIZJ;
    public int LIZLLL;
    public C0YU2 LJ;
    public boolean LJFF;

    public C0YGL(ViewGroup avatarLayout) {
        Intrinsics.checkNotNullParameter(avatarLayout, "avatarLayout");
        this.LIZ = avatarLayout;
        this.LJFF = true;
    }

    public final void LIZIZ(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (LiveCircleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LIZJ(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (AvatarImageWithVerifyAndLive2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LIZLLL(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AvatarImageWithVerifyAndLive2 avatarImageWithVerifyAndLive2 = this.LIZIZ;
        if (avatarImageWithVerifyAndLive2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
            avatarImageWithVerifyAndLive2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageWithVerifyAndLive2, listener);
    }

    public final void LIZ(User user) {
        FrameLayout frameLayout;
        AvatarImageWithVerifyAndLive2 avatarImageWithVerifyAndLive2 = this.LIZIZ;
        AvatarImageWithVerifyAndLive2 avatarImageWithVerifyAndLive22 = null;
        if (avatarImageWithVerifyAndLive2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
            avatarImageWithVerifyAndLive2 = null;
        }
        int i = this.LIZLLL;
        avatarImageWithVerifyAndLive2.setRequestImgSize(new int[]{i, i});
        if (user != null) {
            AvatarImageWithVerifyAndLive2 avatarImageWithVerifyAndLive23 = this.LIZIZ;
            if (avatarImageWithVerifyAndLive23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarView");
                avatarImageWithVerifyAndLive23 = null;
            }
            avatarImageWithVerifyAndLive23.setUserData(new UserVerify(user.getAvatarThumb(), user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), user.getAccountCertInfoStruct()));
            LiveCircleView liveCircleView = this.LIZJ;
            if (liveCircleView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarBorderView");
                liveCircleView = null;
            }
            liveCircleView.setStrokeWidth(DimensUtilKt.LIZIZ(1));
            LiveCircleView liveCircleView2 = this.LIZJ;
            if (liveCircleView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarBorderView");
                liveCircleView2 = null;
            }
            liveCircleView2.setPaintWidth(DimensUtilKt.LIZIZ(1));
            if (this.LJ == null) {
                AvatarImageWithVerifyAndLive2 avatarImageWithVerifyAndLive24 = this.LIZIZ;
                if (avatarImageWithVerifyAndLive24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("avatarView");
                    avatarImageWithVerifyAndLive24 = null;
                }
                FrameLayout animationWrapperView = avatarImageWithVerifyAndLive24.getAnimationWrapperView();
                if (animationWrapperView == null) {
                    frameLayout = this.LIZIZ;
                    if (frameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("avatarView");
                        frameLayout = null;
                    }
                    animationWrapperView = this.LIZIZ;
                    if (animationWrapperView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("avatarView");
                        animationWrapperView = null;
                    }
                } else {
                    frameLayout = animationWrapperView;
                }
                LiveCircleView liveCircleView3 = this.LIZJ;
                if (liveCircleView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("avatarBorderView");
                    liveCircleView3 = null;
                }
                this.LJ = new C0YU2(true, frameLayout, animationWrapperView, liveCircleView3);
            }
            LiveOuterService.LLLLLLIL().LLL().getClass();
            boolean zShowLive = Live.showLive(user);
            C0YU2 c0yu2 = this.LJ;
            if (c0yu2 != null) {
                c0yu2.LJIILIIL = true;
                c0yu2.LIZ(user, null, null);
            }
            if (zShowLive) {
                AvatarImageWithVerifyAndLive2 avatarImageWithVerifyAndLive25 = this.LIZIZ;
                if (avatarImageWithVerifyAndLive25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("avatarView");
                    avatarImageWithVerifyAndLive25 = null;
                }
                avatarImageWithVerifyAndLive25.n.setImageURI("http://p3-ecom-search.byteimg.com/tos-cn-i-nwfy1fis1k/7fe86f976e902251543f2c51a6b43bdf.png~tplv-nwfy1fis1k-webp.webp");
                AvatarImageWithVerifyAndLive2 avatarImageWithVerifyAndLive26 = this.LIZIZ;
                if (avatarImageWithVerifyAndLive26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("avatarView");
                    avatarImageWithVerifyAndLive26 = null;
                }
                avatarImageWithVerifyAndLive26.LJII(this.LJFF);
                try {
                    LiveCircleView liveCircleView4 = this.LIZJ;
                    if (liveCircleView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("avatarBorderView");
                        liveCircleView4 = null;
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(liveCircleView4.getContext(), R.color.__res_0x7f061865);
                    LiveCircleView liveCircleView5 = this.LIZJ;
                    if (liveCircleView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("avatarBorderView");
                        liveCircleView5 = null;
                    }
                    liveCircleView5.LIZJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.ui.w.sea383", "dis1livsta", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                AvatarImageWithVerifyAndLive2 avatarImageWithVerifyAndLive27 = this.LIZIZ;
                if (avatarImageWithVerifyAndLive27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("avatarView");
                    avatarImageWithVerifyAndLive27 = null;
                }
                AvatarImageWithVerifyAndLive2 avatarImageWithVerifyAndLive28 = this.LIZIZ;
                if (avatarImageWithVerifyAndLive28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("avatarView");
                } else {
                    avatarImageWithVerifyAndLive22 = avatarImageWithVerifyAndLive28;
                }
                avatarImageWithVerifyAndLive27.setContentDescription(avatarImageWithVerifyAndLive22.getContext().getString(R.string.__res_0x7f117904));
                return;
            }
            LiveCircleView liveCircleView6 = this.LIZJ;
            if (liveCircleView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarBorderView");
                liveCircleView6 = null;
            }
            liveCircleView6.setVisibility(8);
            AvatarImageWithVerifyAndLive2 avatarImageWithVerifyAndLive29 = this.LIZIZ;
            if (avatarImageWithVerifyAndLive29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarView");
                avatarImageWithVerifyAndLive29 = null;
            }
            avatarImageWithVerifyAndLive29.LJII(false);
            AvatarImageWithVerifyAndLive2 avatarImageWithVerifyAndLive210 = this.LIZIZ;
            if (avatarImageWithVerifyAndLive210 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarView");
                avatarImageWithVerifyAndLive210 = null;
            }
            avatarImageWithVerifyAndLive210.setContentDescription(null);
        }
    }
}
