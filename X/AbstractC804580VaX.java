package X;

import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeMethodName;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.huawei.hms.kit.awareness.internal.hmscore.AwarenessInBean;
import com.tt.miniapp.change.DdlTimeType;

/* renamed from: X.0VaX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC804580VaX extends XCoreIDLBridgeMethod<InterfaceC804590VaY, InterfaceC804570VaW> {

    @XBridgeMethodName(name = "account.getSdkVersion", params = {}, results = {AwarenessInBean.VERSION_NAME, DdlTimeType.versionCode})
    public final String a = "account.getSdkVersion";
    public final IDLXBridgeMethod.Access b = IDLXBridgeMethod.Access.PRIVATE;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.a;
    }
}
