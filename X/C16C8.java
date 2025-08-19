package X;

import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.annotation.XBridgeMethodName;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.16C8, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C16C8 extends XCoreIDLBridgeMethod<C16CD, C16CB> {
    public static final Map<String, Object> c = MapsKt__MapsKt.mapOf(TuplesKt.to("IDLVersion", "1013"), TuplesKt.to("UID", "611e2cbfa4f30200549869dd"), TuplesKt.to("TicketID", "29125"));

    @XBridgeMethodName(name = "openCityPanel", params = {"custom_style"}, results = {"code", "select_name", "select_code", "data"})
    public final String a = "openCityPanel";
    public final IDLXBridgeMethod.Access b = IDLXBridgeMethod.Access.PRIVATE;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
    public final String getName() {
        return this.a;
    }
}
