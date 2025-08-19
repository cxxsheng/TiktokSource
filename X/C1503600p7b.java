package X;

import Y.ACListenerS555S0100000_31;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.DialogBuilder;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostStyleUIDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0p7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1503600p7b extends AbstractC1503570p7Y {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        String confirmText;
        String cancelText;
        ACListenerS555S0100000_31 aCListenerS555S0100000_31;
        DialogInterface.OnCancelListener onCancelListener;
        XBaseRuntime instance;
        IHostStyleUIDepend iHostStyleUIDepend;
        InterfaceC1503610p7c params = (InterfaceC1503610p7c) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context actContext = XBridgeMethodHelper.INSTANCE.getActContext((Context) provideContext(Context.class));
        if (actContext == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        boolean tapMaskToDismiss = params.getTapMaskToDismiss();
        String confirmText2 = params.getConfirmText();
        if (confirmText2 != null && confirmText2.length() > 0) {
            confirmText = params.getConfirmText();
        } else {
            confirmText = "confirm";
        }
        String content = params.getContent();
        String title = params.getTitle();
        ACListenerS555S0100000_31 aCListenerS555S0100000_312 = new ACListenerS555S0100000_31(callback, 7);
        Boolean boolShowDialog = null;
        if (params.getShowCancel()) {
            String cancelText2 = params.getCancelText();
            if (cancelText2 != null && cancelText2.length() > 0) {
                cancelText = params.getCancelText();
            } else {
                cancelText = "cancel";
            }
            aCListenerS555S0100000_31 = new ACListenerS555S0100000_31(callback, 6);
        } else {
            cancelText = null;
            aCListenerS555S0100000_31 = null;
        }
        if (tapMaskToDismiss) {
            onCancelListener = new DialogInterface.OnCancelListener() { // from class: X.0p7d
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    CompletionBlock<InterfaceC1503590p7a> completionBlock = callback;
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1503590p7a.class));
                    ((InterfaceC1503590p7a) xBaseModelCreateXModel).setAction("mask");
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                }
            };
        } else {
            onCancelListener = null;
        }
        DialogBuilder dialogBuilder = new DialogBuilder(actContext, title, content, confirmText, aCListenerS555S0100000_312, cancelText, aCListenerS555S0100000_31, onCancelListener, tapMaskToDismiss);
        XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if ((xBaseRuntime != null && (iHostStyleUIDepend = xBaseRuntime.LJFF) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostStyleUIDepend = instance.LJFF) != null)) {
            boolShowDialog = iHostStyleUIDepend.showDialog(dialogBuilder);
        }
        if (Intrinsics.areEqual(boolShowDialog, Boolean.TRUE)) {
            return;
        }
        new C1500940p3J().showDialog(dialogBuilder);
    }
}
