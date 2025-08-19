package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0p6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1503100p6n extends AbstractC1503080p6l {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return true;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        String file;
        String function;
        String message;
        String tag;
        InterfaceC1503110p6o params = (InterfaceC1503110p6o) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int iIntValue = 0;
        try {
            String level = params.getLevel();
            if (level == null || level.length() == 0 || (message = params.getMessage()) == null || message.length() == 0 || (tag = params.getTag()) == null || tag.length() == 0) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
            }
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.log.xre2", "h", "java/lang/NullPointerException", ProfileManager.VERSION);
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
        }
        String message2 = params.getMessage();
        String tag2 = params.getTag();
        String level2 = params.getLevel();
        InterfaceC1503120p6p codePosition = params.getCodePosition();
        if (codePosition == null) {
            file = "";
            function = "";
        } else {
            iIntValue = codePosition.getLine().intValue();
            function = codePosition.getFunction();
            file = codePosition.getFile();
        }
        try {
            C1501670p4U.LIZ(iIntValue, message2, tag2, level2, file, function);
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1503130p6q.class));
            InterfaceC1503130p6q interfaceC1503130p6q = (InterfaceC1503130p6q) xBaseModelCreateXModel;
            interfaceC1503130p6q.setCode(1);
            interfaceC1503130p6q.setMsg("");
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sd.xb.cn.log.xre2", "h", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            XBridge.LIZ(String.valueOf(e2.getMessage()));
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "Level is illegal!", null, 4, null);
        }
    }
}
