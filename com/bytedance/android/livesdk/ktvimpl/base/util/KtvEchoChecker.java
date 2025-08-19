package com.bytedance.android.livesdk.ktvimpl.base.util;

import X.C0PCZ;
import X.C0PWP;
import X.C1261704pw;
import X.C1281104t4;
import X.C1621630sBy;
import X.C309360Bxj;
import X.C310600Bzj;
import X.C648300POf;
import X.C648350POk;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC650530PWu;
import android.content.Context;
import android.content.DialogInterface;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.text.SpannableString;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvEchoChecker;
import com.bytedance.android.livesdk.ktvimpl.base.view.CommonBottomDialog;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.earmonitor.KtvEarMonitor;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvEchoChecker {
    public static boolean LIZ;
    public static boolean LIZIZ;

    public static void LIZ(Context context) {
        boolean zBooleanValue;
        boolean z;
        KtvEarMonitor ktvEarMonitorLJ;
        UsbManager usbManager;
        HashMap<String, UsbDevice> deviceList;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNb;
        if (context == null || LIZ) {
            return;
        }
        KtvContext.L1.getClass();
        if (!C0PWP.LIZJ(8) && !C0PWP.LIZJ(32) && !C0PWP.LIZJ(1) && !C310600Bzj.LIZJ()) {
            LIZIZ = true;
            return;
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (interfaceC1162204ZtNb = interfaceC1591810rPsLJIIJ.nb()) != null) {
            zBooleanValue = interfaceC1162204ZtNb.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        Object systemService = context.getSystemService("usb");
        if ((systemService instanceof UsbManager) && (usbManager = (UsbManager) systemService) != null && (deviceList = usbManager.getDeviceList()) != null && !deviceList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!zBooleanValue && !z) {
            return;
        }
        LIZIZ = false;
        if (((Boolean) C668970Q5s.LJLLI.getValue(null, C668970Q5s.LIZ[88])).booleanValue()) {
            LIZ = true;
            if (C310600Bzj.LIZJ()) {
                C648350POk.f.getClass();
                C0PCZ c0pczLIZIZ = C648300POf.LIZIZ();
                if (c0pczLIZIZ != null && (ktvEarMonitorLJ = c0pczLIZIZ.LJ()) != null) {
                    C1281104t4 c1281104t4 = new C1281104t4(context);
                    c1281104t4.LIZ(R.string.__res_0x7f119e1e, new ALambdaS952S0100000_15(ktvEarMonitorLJ, 28));
                    c1281104t4.LIZ(R.string.__res_0x7f119e1f, new ALambdaS952S0100000_15(ktvEarMonitorLJ, 29));
                    AFLambdaS417S0000000_4 listener = AFLambdaS417S0000000_4.get$arr$(8);
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    c1281104t4.LIZIZ.LIZJ = new C1261704pw(new SpannableString(C1621630sBy.LJJIII(R.string.__res_0x7f11921e)), listener);
                    CommonBottomDialog commonBottomDialog = new CommonBottomDialog(c1281104t4.LIZ, c1281104t4.LIZIZ);
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(commonBottomDialog, new DialogInterface.OnDismissListener() { // from class: X.0PXv
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            KtvEchoChecker.LIZ = false;
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonBottomDialog);
                    return;
                }
                return;
            }
            InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
            C1281104t4 c1281104t42 = new C1281104t4(context);
            c1281104t42.LIZ(R.string.__res_0x7f119e1e, new ALambdaS952S0100000_15(interfaceC650530PWuLIZLLL, 30));
            c1281104t42.LIZ(R.string.__res_0x7f119e1f, new ALambdaS952S0100000_15(interfaceC650530PWuLIZLLL, 31));
            AFLambdaS417S0000000_4 listener2 = AFLambdaS417S0000000_4.get$arr$(9);
            Intrinsics.checkNotNullParameter(listener2, "listener");
            c1281104t42.LIZIZ.LIZJ = new C1261704pw(new SpannableString(C1621630sBy.LJJIII(R.string.__res_0x7f11921e)), listener2);
            CommonBottomDialog commonBottomDialog2 = new CommonBottomDialog(c1281104t42.LIZ, c1281104t42.LIZIZ);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(commonBottomDialog2, new DialogInterface.OnDismissListener() { // from class: X.0PXw
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    KtvEchoChecker.LIZ = false;
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonBottomDialog2);
        }
    }
}
