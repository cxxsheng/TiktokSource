package X;

import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kr5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534560Kr5 extends AbstractC534520Kr1 implements StatefulMethod {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        boolean zBooleanValue;
        InterfaceC534550Kr4 params = (InterfaceC534550Kr4) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String eventName = params.getEventName();
        Map<String, ? extends Object> params2 = params.getParams();
        Boolean boolIsBroadcast = params.isBroadcast();
        if (boolIsBroadcast != null) {
            zBooleanValue = boolIsBroadcast.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (eventName != null && eventName.length() != 0) {
            Number timestamp = params.getTimestamp();
            if ((timestamp instanceof Number) || (timestamp instanceof Integer)) {
                double dAsDouble = asDouble(params.getTimestamp());
                Event event = new Event(eventName, (long) dAsDouble, null);
                event.setMapParams(params2);
                event.setBroadcast(zBooleanValue);
                EventCenter.enqueueEvent(event);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC534530Kr2.class), null, 2, null);
                return;
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
    }
}
