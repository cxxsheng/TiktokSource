package X;

import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeMethodName;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.15uS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20711715uS extends XCoreIDLBridgeMethod<InterfaceC20712315uY, InterfaceC20712515ua> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "32134"));

    @XBridgeMethodName(name = "poiGoodsShare", params = {"trace_session_id", MiPushMessage.KEY_TITLE, "image", "desc", "url", "innerUrl", "report_url", "im_extra", "awe_type", "qrcode_share_info", "command_share_params", "extra_data"}, results = {"code", "button", "data"})
    public final String a = "poiGoodsShare";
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
