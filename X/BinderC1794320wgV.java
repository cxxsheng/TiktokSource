package X;

import android.app.Application;
import android.content.Intent;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.feedback.FeedbackRecordActivity;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0wgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class BinderC1794320wgV extends AbstractBinderC1794330wgW {
    @Override // X.InterfaceC1794380wgb
    public final void LJLILLLLZI(InterfaceC1794370wga interfaceC1794370wga) {
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        FeedbackRecordActivity.i = interfaceC1794370wga;
        Intent intent = new Intent(hostApplication, (Class<?>) FeedbackRecordActivity.class);
        intent.setFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(hostApplication, intent);
    }

    @Override // X.InterfaceC1794380wgb
    public final void LJJJJI(InterfaceC1794370wga interfaceC1794370wga) {
        C1794540wgr c1794540wgr = C1794310wgU.LIZ;
        if (c1794540wgr != null && c1794540wgr.LIZJ()) {
            try {
                interfaceC1794370wga.onSuccess("ok");
                return;
            } catch (RemoteException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.scr3.scr33", "sto", "android/os/RemoteException", ProfileManager.VERSION);
                AppBrandLogger.stacktrace(6, "ScreenRecordControl", e.getStackTrace());
                return;
            }
        }
        try {
            interfaceC1794370wga.onSuccess("fail");
        } catch (RemoteException e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.fee2.scr3.scr33", "sto", "android/os/RemoteException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "ScreenRecordControl", e2.getStackTrace());
        }
    }
}
