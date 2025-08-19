package X;

import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.annotation.XBridgeMethodName;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.16BW, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C16BW extends XCoreIDLBridgeMethod<InterfaceC20775016Bd, C16BZ> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "30299"));

    @XBridgeMethodName(name = "getCurrentGCJLocation", params = {"silent", "forceLocate", "isLegitimate", "forceLocateAuth"}, results = {"code", "desc", "latitude", "longitude", "city_code", "city_name", "is_pop_select", "real_city_name", "data"})
    public final String a = "getCurrentGCJLocation";
    public final IDLXBridgeMethod.Access b = IDLXBridgeMethod.Access.SECURE;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
    public final String getName() {
        return this.a;
    }
}
