package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tencent.connect.auth.a;
import com.tencent.open.TDialog;
import com.tencent.open.web.security.JniInterface;
import java.lang.ref.WeakReference;
import t.TimonTransmit;

/* renamed from: X.0IGG, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IGG implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ InterfaceC467770IFw b;
    public final /* synthetic */ C467800IFz c;

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        final Activity activity;
        C467730IFs.LJI(C467800IFz.LJIIIIZZ, C467800IFz.LJIIIZ);
        JniInterface.LIZ();
        WeakReference<Activity> weakReference = this.c.LJII;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0IGF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (JniInterface.LIZ) {
                        Activity activity2 = activity;
                        C0IGG c0igg = this.b;
                        String str = c0igg.a;
                        InterfaceC467770IFw interfaceC467770IFw = c0igg.b;
                        C467800IFz c467800IFz = c0igg.c;
                        String str2 = C467800IFz.LJIIIIZZ;
                        a aVar = new a(activity2, "action_login", str, interfaceC467770IFw, c467800IFz.LIZ);
                        if (!activity.isFinishing()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(aVar);
                            return;
                        }
                        return;
                    }
                    C0IFT.LJIIIIZZ("openSDK_LOG.AuthAgent", "OpenUi, secure so load failed, goto download QQ.");
                    Activity activity3 = activity;
                    C467800IFz c467800IFz2 = this.b.c;
                    String str3 = C467800IFz.LJIIIIZZ;
                    String strLJFF = c467800IFz2.LJFF();
                    C0IGG c0igg2 = this.b;
                    TDialog tDialog = new TDialog(activity3, "", strLJFF, c0igg2.b, c0igg2.c.LIZ);
                    if (activity.isFinishing()) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(tDialog);
                }
            });
        }
    }

    public C0IGG(C467800IFz c467800IFz, String str, C0IG2 c0ig2) {
        this.c = c467800IFz;
        this.a = str;
        this.b = c0ig2;
    }
}
