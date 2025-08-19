package X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;

/* renamed from: X.16Ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20782516Ea {
    /* JADX WARN: Type inference failed for: r1v0, types: [X.16Ec, X.16Ed] */
    public static void LIZ() {
        ?? r1 = new AbstractC20782716Ec() { // from class: X.16Ed
            public final void LIZ() {
                C20783016Ef c20783016Ef = InterfaceC20783116Eg.LIZ;
                ((HashMap) this.LIZIZ).put("enter_from", c20783016Ef.LIZ());
            }
        };
        r1.LIZ();
        Worker.postWorker(new RunnableC20782616Eb(r1));
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1754250vds legacy = platformAbility.getLegacy();
        Activity activityLJ = C1740710vI2.LJ();
        C0MIK c0mikLJJIJIIJIL = platformAbility.getLegacy().LJJIJIIJIL("aweme://bind/mobile/");
        c0mikLJJIJIIJIL.LIZ.LIZIZ("ENTER_REASON", "chat");
        legacy.LJJIL(activityLJ, c0mikLJJIJIIJIL.LIZIZ());
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.16Ec, X.16Ee] */
    public static void LIZIZ(Context context, String str, String str2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        ?? r1 = new AbstractC20782716Ec() { // from class: X.16Ee
            public final void LIZ() {
                C20783016Ef c20783016Ef = InterfaceC20783116Eg.LIZ;
                ((HashMap) this.LIZIZ).put("enter_from", c20783016Ef.LIZ());
            }
        };
        r1.LIZ();
        Worker.postWorker(new RunnableC20782616Eb(r1));
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.__res_0x7f1205e6);
        builder.setTitle(str);
        builder.setMessage(str2);
        builder.setNegativeButton(R.string.__res_0x7f113e4d, onClickListener);
        builder.setPositiveButton(R.string.__res_0x7f113bb0, onClickListener2);
        AlertDialog alertDialogCreate = builder.create();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
            alertDialogCreate.getButton(-1).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060156));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.dia24", "sdi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
