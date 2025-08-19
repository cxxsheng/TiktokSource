package X;

import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;

/* renamed from: X.0pB2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505730pB2 extends C1505700pAz implements StatefulMethod {
    public final /* synthetic */ XBridgeMethod b;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        XCoreBridgeMethod xCoreBridgeMethod;
        XContextProviderFactory contextProviderFactory;
        if (IConditionCallKt.enableBridgeProviderRelease()) {
            XBridgeMethod xBridgeMethod = this.b;
            if ((xBridgeMethod instanceof XCoreBridgeMethod) && (xCoreBridgeMethod = (XCoreBridgeMethod) xBridgeMethod) != null && (contextProviderFactory = xCoreBridgeMethod.getContextProviderFactory()) != null) {
                contextProviderFactory.removeAll();
            }
            this.b.setProviderFactory(null);
        }
        this.b.release();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1505730pB2(XBridgeMethod xBridgeMethod) {
        super(xBridgeMethod);
        this.b = xBridgeMethod;
    }
}
