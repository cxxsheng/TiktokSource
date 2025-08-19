package com.bytedance.android.gamecp.business.gamedetail;

import X.C0IQF;
import X.C0WPS;
import X.C19545111Sc;
import X.C19608111gq;
import X.C19686511tU;
import X.C19691211uF;
import X.C19721311z6;
import X.C406690FqK;
import X.C406800FqV;
import X.C646030PFm;
import X.InterfaceC19661911pW;
import Y.AUListenerS223S0100000_39;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpVideoOuterService;
import com.bytedance.android.gamecp.base.core.service.OnGameDetailPageHeightChangeListener;
import com.bytedance.android.gamecp.business.gamedetail.PageVideoAndLiveProcessor;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveRoomLandScapeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class PageVideoAndLiveProcessor implements InterfaceC19661911pW {
    public static boolean LJIILL;
    public static boolean LJIILLIIL;
    public final DialogFragment LIZ;
    public final FrameLayout LIZIZ;
    public final Bundle LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final float LJIIIZ;
    public final boolean LJIIJ;
    public final C19691211uF LJIIJJI;
    public boolean LJIIL;
    public final WeakReference<OnGameDetailPageHeightChangeListener> LJIILIIL;
    public final WeakReference<Object> LJIILJJIL;

    @Override // X.InterfaceC19661911pW
    public final void LJ() {
        LJI();
        LJIILIIL();
    }

    @Override // X.InterfaceC19661911pW
    public final void LJFF() {
        this.LJIIL = false;
        LJIILJJIL();
        LJIIL();
    }

    public static void LJIIJJI() {
        if (!HostProxy.getHostService().getLiveService().isLivePlayerClientMute()) {
            HostProxy.getHostService().getLiveService().muteLivePlayerClient();
        }
    }

    public final boolean LJII() {
        if (this.LJIIJ && this.LJ && new SettingKey<Boolean>() { // from class: X.0FqT
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && LJIIIZ()) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJ() {
        String string;
        String string2;
        Bundle bundle = this.LIZJ;
        if (bundle != null && (string2 = bundle.getString("promote_scene")) != null) {
            string = StringsKt__StringsKt.trim((CharSequence) string2).toString();
        } else {
            string = null;
        }
        return Intrinsics.areEqual(string, ProfileManager.VERSION);
    }

    public final void LJIIL() {
        if (this.LJIIJ && !this.LJIIIIZZ && LJIIJ()) {
            HostProxy.getHostService().getHostVideoPlayerService().pauseVideoPlaying(this.LJIILJJIL.get());
        }
    }

    public final void LJIILIIL() {
        if (this.LJIIJ && LJIIJ()) {
            HostProxy.getHostService().getHostVideoPlayerService().recoverVideoPlay(this.LJIILJJIL.get());
        }
    }

    public final boolean LJIIIZ() {
        String string;
        String string2;
        Bundle bundle = this.LIZJ;
        if (bundle != null && (string2 = bundle.getString("promote_scene")) != null) {
            string = StringsKt__StringsKt.trim((CharSequence) string2).toString();
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            return true;
        }
        return Intrinsics.areEqual(string, "0");
    }

    public final void LJIILJJIL() {
        ILiveFloatViewService liveFloatViewService;
        if (!this.LJIIIIZZ && LJII()) {
            if (LJIILL) {
                LJIIJJI();
                return;
            }
            FrameLayout frameLayout = this.LIZIZ;
            if (frameLayout == null || (liveFloatViewService = HostProxy.getHostService().getLiveService().getLiveFloatViewService()) == null) {
                return;
            }
            liveFloatViewService.showFloatViewNow(this.LIZ, frameLayout, null, !this.LJFF, this.LJIIL, null, C19686511tU.LIZ());
        }
    }

    public final void LJIILL() {
        if (this.LJI || !LJIIIIZZ()) {
            return;
        }
        this.LJI = true;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS223S0100000_39(this, 2));
        valueAnimatorOfFloat.start();
    }

    @Override // X.InterfaceC19661911pW
    public final void onDismiss() {
        ILiveFloatViewService liveFloatViewService;
        LJI();
        LJIILIIL();
        LJIILL();
        this.LJIIIIZZ = true;
        if (this.LJFF && (liveFloatViewService = HostProxy.getHostService().getLiveService().getLiveFloatViewService()) != null) {
            liveFloatViewService.removeFloatViewStatusObserver(this.LJIIJJI);
        }
        LJIILLIIL(false);
    }

    @Override // X.InterfaceC19661911pW
    public final void LIZLLL() {
        ILiveRoomLandScapeService liveRoomLandScapeService;
        if (!this.LJIIJ && C406800FqV.LIZ.getValue().booleanValue() && LJIIIZ() && (liveRoomLandScapeService = HostProxy.getHostService().getLiveService().getLiveRoomLandScapeService()) != null) {
            String simpleName = this.LIZ.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            liveRoomLandScapeService.dismissDialog(simpleName);
        }
        LJIILIIL();
        LJI();
        LJIILL();
        this.LJIIIIZZ = true;
        LJIILLIIL(false);
    }

    public final void LJI() {
        ILiveFloatViewService liveFloatViewService;
        if (LJII()) {
            ILiveFloatViewService liveFloatViewService2 = HostProxy.getHostService().getLiveService().getLiveFloatViewService();
            if (liveFloatViewService2 != null && liveFloatViewService2.isFloatViewShowing() && (liveFloatViewService = HostProxy.getHostService().getLiveService().getLiveFloatViewService()) != null) {
                liveFloatViewService.stopFloatView();
            }
            if (this.LJFF && HostProxy.getHostService().getLiveService().isLivePlayerClientMute()) {
                HostProxy.getHostService().getLiveService().unMuteLivePlayerClient();
            }
        }
    }

    public final boolean LJIIIIZZ() {
        String string;
        C19608111gq c19608111gq;
        Object objCreateFailure;
        String str;
        String string2;
        if (this.LIZLLL && this.LJIIJ && C406690FqK.LIZ.getValue().booleanValue() && this.LJIILIIL.get() != null && LJIIJ()) {
            Bundle bundle = this.LIZJ;
            String strLIZIZ = null;
            if (bundle != null && (string2 = bundle.getString("is_fullscreen")) != null) {
                string = StringsKt__StringsKt.trim((CharSequence) string2).toString();
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                C0IQF c0iqfLJII = GamecpTracker.LJII(this.LIZIZ, C19721311z6.class);
                if (c0iqfLJII instanceof C19608111gq) {
                    c19608111gq = (C19608111gq) c0iqfLJII;
                } else {
                    c19608111gq = null;
                }
                if (LJIIJ()) {
                    if (c19608111gq != null) {
                        strLIZIZ = c19608111gq.LIZIZ();
                    }
                    if (Intrinsics.areEqual("click_comment", strLIZIZ)) {
                        c19608111gq.getClass();
                        Object obj = "";
                        try {
                            Map<String, String> map = c19608111gq.LIZ;
                            if (map == null || (str = map.get("traffic_extra")) == null) {
                                str = "{}";
                            }
                            objCreateFailure = new JSONObject(str).optString("enter_sub_method");
                            if (objCreateFailure == null) {
                                objCreateFailure = "";
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.g.com.tr.fi.tra29", "gensubmet", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (!Result.m1872isFailureimpl(objCreateFailure)) {
                            obj = objCreateFailure;
                        }
                        if (!Intrinsics.areEqual("click_comment_top", obj)) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC19661911pW
    public final void LIZ(boolean z) {
        if (z && LJII()) {
            this.LJIIL = HostProxy.getHostService().getLiveService().isLivePlayerClientMute();
        }
    }

    public final void LJIILLIIL(boolean z) {
        FragmentActivity activity;
        if (LJIIJ() && (activity = this.LIZ.getActivity()) != null) {
            HostProxy.getHostService().getHostVideoPlayerService().onGameDetailDialogStateChange(activity, z);
        }
    }

    @Override // X.InterfaceC19661911pW
    public final void LIZJ(float f) {
        boolean z;
        if (LJIIIIZZ()) {
            if (f < 0.0f) {
                OnGameDetailPageHeightChangeListener onGameDetailPageHeightChangeListener = this.LJIILIIL.get();
                z = true;
                if (onGameDetailPageHeightChangeListener != null) {
                    float f2 = this.LJIIIZ;
                    onGameDetailPageHeightChangeListener.onShowHeightChange((1 + f) * f2, f2);
                }
            } else {
                z = false;
            }
            this.LJI = z;
        }
    }

    @Override // X.InterfaceC19661911pW
    public final void onResume(boolean z) {
        if (!this.LJII && LJIIIIZZ()) {
            this.LJII = true;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS223S0100000_39(this, 4));
            valueAnimatorOfFloat.start();
        }
        if (z) {
            if (LJII() && this.LJIIL) {
                LJIIJJI();
            }
            UtilityKotlinExtentionsKt.LJI(800L, false, true, new ALambdaS870S0100000_39(this, 72));
        }
        LJIILLIIL(true);
    }

    @Override // X.InterfaceC19661911pW
    public final void LIZIZ(boolean z) {
        Window window;
        this.LJIIIIZZ = false;
        if (this.LJFF) {
            ILiveFloatViewService liveFloatViewService = HostProxy.getHostService().getLiveService().getLiveFloatViewService();
            if (liveFloatViewService != null) {
                liveFloatViewService.removeFloatViewStatusObserver(this.LJIIJJI);
            }
            ILiveFloatViewService liveFloatViewService2 = HostProxy.getHostService().getLiveService().getLiveFloatViewService();
            if (liveFloatViewService2 != null) {
                liveFloatViewService2.addFloatViewStatusObserver(this.LJIIJJI);
            }
        }
        if (!this.LJIIJ && C406800FqV.LIZ.getValue().booleanValue() && LJIIIZ()) {
            Dialog dialog = this.LIZ.getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setDimAmount(0.0f);
            }
            ILiveRoomLandScapeService liveRoomLandScapeService = HostProxy.getHostService().getLiveService().getLiveRoomLandScapeService();
            if (liveRoomLandScapeService != null) {
                String simpleName = this.LIZ.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                ILiveRoomLandScapeService.DefaultImpls.showDialog$default(liveRoomLandScapeService, simpleName, this.LIZ, null, 4, null);
            }
        }
        if (z) {
            LJIIL();
            this.LJIIL = false;
            LJIILJJIL();
        } else {
            if (C406690FqK.LIZ.getValue().booleanValue()) {
                return;
            }
            LJIIL();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.11uF] */
    public PageVideoAndLiveProcessor(DialogFragment page, FrameLayout frameLayout, Bundle bundle, boolean z, boolean z2) {
        OnGameDetailPageHeightChangeListener gameDetailPageHeightChangeListener;
        IGameCpVideoOuterService gameCpVideoService;
        IGameCpVideoOuterService gameCpVideoService2;
        Intrinsics.checkNotNullParameter(page, "page");
        this.LIZ = page;
        this.LIZIZ = frameLayout;
        this.LIZJ = bundle;
        this.LIZLLL = z;
        this.LJ = true;
        this.LJFF = z2;
        this.LJIIIZ = C19545111Sc.LIZ();
        this.LJIIJ = true ^ C0WPS.LIZ();
        this.LJIIJJI = new ILiveFloatViewStatusObserver() { // from class: X.11uF
            @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
            public final void onMuteButtonClick(boolean z3) {
            }

            @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
            public final void onReturnClick() {
            }

            @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
            public final void onShow() {
            }

            @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
            public final void onClick() {
                if (!this.a.LIZ.isDetached()) {
                    ILiveFloatViewService liveFloatViewService = HostProxy.getHostService().getLiveService().getLiveFloatViewService();
                    if (liveFloatViewService != null) {
                        liveFloatViewService.stopFloatView();
                    }
                    this.a.LIZ.dismissAllowingStateLoss();
                }
            }

            @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
            public final void onClose(boolean z3) {
                if (z3) {
                    PageVideoAndLiveProcessor.LJIILL = z3;
                    this.a.getClass();
                    PageVideoAndLiveProcessor.LJIIJJI();
                    ILiveFloatViewService liveFloatViewService = HostProxy.getHostService().getLiveService().getLiveFloatViewService();
                    if (liveFloatViewService != null) {
                        liveFloatViewService.stopFloatView();
                    }
                }
            }
        };
        if (z2) {
            LJIILL = false;
            LJIILLIIL = false;
        }
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        Object videoItemParams = null;
        if (iGameCPService != null && (gameCpVideoService2 = iGameCPService.getGameCpVideoService()) != null) {
            gameDetailPageHeightChangeListener = gameCpVideoService2.getGameDetailPageHeightChangeListener();
        } else {
            gameDetailPageHeightChangeListener = null;
        }
        this.LJIILIIL = new WeakReference<>(gameDetailPageHeightChangeListener);
        IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService2 != null && (gameCpVideoService = iGameCPService2.getGameCpVideoService()) != null) {
            videoItemParams = gameCpVideoService.getVideoItemParams();
        }
        this.LJIILJJIL = new WeakReference<>(videoItemParams);
    }
}
