package X;

import android.content.Context;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostStyleUIDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.ToastBuilder;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1500740p2z extends AbstractC1500670p2s {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        Number numberValueOf;
        Integer numValueOf;
        XBaseRuntime instance;
        Boolean boolShowToast;
        IHostStyleUIDepend iHostStyleUIDepend;
        InterfaceC1500730p2y params = (InterfaceC1500730p2y) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            callback.onFailure(0, "context not provided in host", (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1500680p2t.class));
            return;
        }
        if (params.getType() == null && params.getIcon() == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "either type or icon should have value", null, 4, null);
            return;
        }
        if (params.getMessage().length() == 0) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "message can not be empty", null, 4, null);
            return;
        }
        if (params.getDuration() == null) {
            numberValueOf = 3000;
        } else if (params.getDuration() instanceof Integer) {
            numberValueOf = params.getDuration();
        } else if (params.getDuration() != null) {
            Number duration = params.getDuration();
            Intrinsics.checkNotNull(duration);
            numberValueOf = Integer.valueOf((int) asDouble(duration));
        } else {
            numberValueOf = 3000;
        }
        String message = params.getMessage();
        String type2 = params.getType();
        if (numberValueOf != null) {
            numValueOf = Integer.valueOf(numberValueOf.intValue());
        } else {
            numValueOf = null;
        }
        ToastBuilder toastBuilder = new ToastBuilder(context, message, type2, numValueOf, params.getIcon(), params.getCustomIcon());
        XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if ((xBaseRuntime != null && (iHostStyleUIDepend = xBaseRuntime.LJFF) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostStyleUIDepend = instance.LJFF) != null)) {
            boolShowToast = iHostStyleUIDepend.showToast(toastBuilder);
        } else {
            boolShowToast = null;
        }
        if (!Intrinsics.areEqual(boolShowToast, Boolean.TRUE)) {
            new C1500940p3J().showToast(toastBuilder);
        }
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1500680p2t.class), null, 2, null);
    }
}
