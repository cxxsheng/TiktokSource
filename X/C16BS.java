package X;

import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.annotation.XBridgeMethodName;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.16BS, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C16BS extends XCoreIDLBridgeMethod<C16BR, InterfaceC20775416Bh> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "27398"));

    @XBridgeMethodName(name = "open_poi_feed", params = {"aweme_id", "initial_time", "video_style", "poi_info", "extra_params", "poi_id", "initial_cursor", "scene_type", "initial_count", "page_count", "tracker_data", "aweme_list", "video_count", "disable_like_item", "disable_slider_poi_detail", "react_id", "index", "session_id", "poi_feed_track_params_config"})
    public final String a = "open_poi_feed";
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
