package X;

import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;

/* renamed from: X.0pB1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505720pB1 extends C1505690pAy implements StatefulMethod {
    public final /* synthetic */ IDLXBridgeMethod b;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        XCoreIDLBridgeMethod xCoreIDLBridgeMethod;
        XContextProviderFactory contextProviderFactory;
        if (IConditionCallKt.enableBridgeProviderRelease()) {
            IDLXBridgeMethod iDLXBridgeMethod = this.b;
            if ((iDLXBridgeMethod instanceof XCoreIDLBridgeMethod) && (xCoreIDLBridgeMethod = (XCoreIDLBridgeMethod) iDLXBridgeMethod) != null && (contextProviderFactory = xCoreIDLBridgeMethod.getContextProviderFactory()) != null) {
                contextProviderFactory.removeAll();
            }
            this.b.setProviderFactory(null);
        }
        this.b.release();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1505720pB1(IDLXBridgeMethod iDLXBridgeMethod) {
        super(iDLXBridgeMethod);
        this.b = iDLXBridgeMethod;
    }
}
