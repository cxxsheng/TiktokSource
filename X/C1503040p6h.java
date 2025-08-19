package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0p6h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1503040p6h extends AbstractC1503010p6e {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        String file;
        String function;
        String message;
        String tag;
        InterfaceC1503050p6i params = (InterfaceC1503050p6i) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        int iIntValue = 0;
        try {
            String level = params.getLevel();
            if (level == null || level.length() == 0 || (message = params.getMessage()) == null || message.length() == 0 || (tag = params.getTag()) == null || tag.length() == 0) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
            }
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.log.idl3.xre2", "h", "java/lang/NullPointerException", ProfileManager.VERSION);
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
        }
        String message2 = params.getMessage();
        String tag2 = params.getTag();
        String level2 = params.getLevel();
        InterfaceC1503060p6j codePosition = params.getCodePosition();
        if (codePosition == null) {
            file = "";
            function = "";
        } else {
            iIntValue = codePosition.getLine().intValue();
            function = codePosition.getFunction();
            file = codePosition.getFile();
        }
        try {
            C1161460gDl.LIZ(iIntValue, message2, tag2, level2, file, function);
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1503030p6g.class));
            InterfaceC1503030p6g interfaceC1503030p6g = (InterfaceC1503030p6g) xBaseModelCreateXModel;
            interfaceC1503030p6g.setCode(1);
            interfaceC1503030p6g.setMsg("");
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.xb.log.idl3.xre2", "h", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            ALog.w("XReportALogMethod", e2);
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "Level is illegal!", null, 4, null);
        }
    }
}
