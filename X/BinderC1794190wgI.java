package X;

import android.app.Application;
import android.content.Intent;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.feedback.FeedbackRecordActivity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class BinderC1794190wgI extends AbstractBinderC1794200wgJ {
    @Override // X.InterfaceC1794250wgO
    public final void LJIJJ(InterfaceC1794240wgN interfaceC1794240wgN) {
        if (((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication() != null) {
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            FeedbackRecordActivity.d = interfaceC1794240wgN;
            Intent intent = new Intent(hostApplication, (Class<?>) FeedbackRecordActivity.class);
            intent.setFlags(268435456);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(hostApplication, intent);
        }
    }

    @Override // X.InterfaceC1794250wgO
    public final void LJLL(InterfaceC1794240wgN interfaceC1794240wgN) {
        C1794550wgs c1794550wgs = C1794300wgT.LIZ;
        if (c1794550wgs != null && c1794550wgs.LIZJ()) {
            try {
                interfaceC1794240wgN.onSuccess("ok");
                return;
            } catch (RemoteException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.scr3.scr33", "sto", "android/os/RemoteException", ProfileManager.VERSION);
                BdpLogger.printStacktrace(e);
                return;
            }
        }
        try {
            interfaceC1794240wgN.onSuccess("fail");
        } catch (RemoteException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.fee2.scr3.scr33", "sto", "android/os/RemoteException", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e2);
        }
    }
}
