package X;

import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.annotation.XBridgeMethodName;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.0xwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1842850xwm extends XCoreIDLBridgeMethod<InterfaceC1842840xwl, InterfaceC1842860xwn> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "36041"));

    @XBridgeMethodName(name = "imPanelShare", params = {MiPushMessage.KEY_CONTENT, "msgType", "enterFrom", "enterMethod", "filterGroup", "disabledSecUids", "ext", "forceLight", "onlyShowSecUids", "mobExt", "forbidSingleFollow", "forbidToastAfterShare", "disableCreateGroup", "filterBlockedRelation"}, results = {"uidList", MiPushCommandMessage.KEY_RESULT_CODE, "cidList", "secUidList"})
    public final String a = "imPanelShare";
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
