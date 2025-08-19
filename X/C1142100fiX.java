package X;

import android.app.Activity;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fiX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1142100fiX extends AbstractC1142110fiY {
    public static C1141870fiA d;
    public static C856600XcF e;
    public static final TransmitHandler f;
    public static final RunnableC1142090fiW g;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckycatShowFlashSaleBigRedPacketMethod_<clinit>_handler");
        f = transmitHandler;
        g = RunnableC1142090fiW.a;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
        C1141870fiA c1141870fiA;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && (c1141870fiA = d) != null) {
            QmiHandler.removeCallbacks2(f, g);
            BigRedPacketDialog bigRedPacketDialog = new BigRedPacketDialog(currentActivity, "lynx", c1141870fiA, new ALambdaS856S0100000_25(callback, (CompletionBlock<InterfaceC1142120fiZ>) 208), AFLambdaS323S0000000_25.get$arr$(291), new ALambdaS909S0100000_25(callback, (CompletionBlock<InterfaceC1192080h19>) 134), true, false, 0L, 0L);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(bigRedPacketDialog, new DialogInterface.OnDismissListener() { // from class: X.0fia
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    C1141870fiA c1141870fiA2 = C1142100fiX.d;
                    C856600XcF c856600XcF = C1142100fiX.e;
                    if (c856600XcF != null) {
                        c856600XcF.LIZIZ();
                    }
                }
            });
            C856600XcF c856600XcF = e;
            if (c856600XcF != null) {
                c856600XcF.LJ();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bigRedPacketDialog);
            return;
        }
        C856600XcF c856600XcF2 = e;
        if (c856600XcF2 == null) {
            return;
        }
        c856600XcF2.LIZIZ();
    }
}
