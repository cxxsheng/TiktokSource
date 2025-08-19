package X;

import android.content.ClipData;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1493810oro extends AbstractC1492620opt {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC1495410ouO interfaceC1495410ouO;
        XBaseRuntime xBaseRuntime;
        IHostContextDepend iHostContextDepend;
        InterfaceC1492630opu params = (InterfaceC1492630opu) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String content = params.getContent();
        if (content != null && content.length() != 0) {
            try {
                Context applicationContext = (Context) provideContext(Context.class);
                if (applicationContext == null && ((xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class)) == null || (iHostContextDepend = xBaseRuntime.LJ) == null || (applicationContext = iHostContextDepend.getApplicationContext()) == null)) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context is null", null, 4, null);
                    return;
                }
                XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
                if (instance != null && (interfaceC1495410ouO = instance.LJIILJJIL) != null) {
                    ClipData clipDataNewPlainText = ClipData.newPlainText(content, content);
                    Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(content, content)");
                    interfaceC1495410ouO.LIZJ(applicationContext, clipDataNewPlainText);
                    if (interfaceC1495410ouO.LIZIZ(applicationContext)) {
                        callback.onSuccess((XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1492640opv.class), "success");
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "no permission to copy", null, 4, null);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xb.sec10.pas4.idl2.xco3", "h", "java/lang/Exception", ProfileManager.VERSION);
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, String.valueOf(e.getMessage()), null, 4, null);
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "The content parameter should not be empty.", null, 4, null);
    }
}
