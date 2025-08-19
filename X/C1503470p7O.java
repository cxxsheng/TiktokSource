package X;

import Y.ACListenerS539S0100000_10;
import android.app.Activity;
import android.content.DialogInterface;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.runtime.depend.DialogBuilder;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p7O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1503470p7O extends AbstractC1496950ows {
    public final String d = "add shortcut failed";
    public final String e = "load icon failed";
    public final String f = "前往设置";
    public final String g = "若添加失败，请前往系统设置，为本应用打开\"创建桌面快捷方式\"的权限";
    public final String h = "已尝试添加到桌面";
    public final String i = "取消";

    public final void LIZ(Activity activity, IBDXBridgeContext iBDXBridgeContext) {
        Boolean boolShowDialog;
        ACListenerS539S0100000_10 aCListenerS539S0100000_10 = new ACListenerS539S0100000_10(activity, 0);
        DialogInterfaceOnClickListenerC1503480p7P dialogInterfaceOnClickListenerC1503480p7P = new DialogInterface.OnClickListener() { // from class: X.0p7P
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
            }
        };
        String str = this.f;
        DialogBuilder dialogBuilder = new DialogBuilder(activity, this.h, this.g, str, aCListenerS539S0100000_10, this.i, dialogInterfaceOnClickListenerC1503480p7P, null, true);
        IHostStyleUIDepend iHostStyleUIDependLJII = C0KVJ.LJII(iBDXBridgeContext);
        if (iHostStyleUIDependLJII != null) {
            boolShowDialog = iHostStyleUIDependLJII.showDialog(dialogBuilder);
        } else {
            boolShowDialog = null;
        }
        if (!Intrinsics.areEqual(boolShowDialog, Boolean.TRUE)) {
            new C1501490p4C().showDialog(dialogBuilder);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:39|(3:42|(2:99|97)(3:96|46|(8:48|(1:51)|50|88|53|(3:89|55|(1:57)(1:58))|70|(2:76|(2:78|79)(2:80|81))(2:74|75))(0))|40)|94|52|48|(0)|50|88|53|(0)|70|(1:72)|76|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0198, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0199, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.sd.xb.cn.sys3.ut.sho125", "qlau2", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(final com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r23, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r24, final com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r25) {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1503470p7O.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }
}
