package X;

import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.annotation.XBridgeMethodName;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.16BT, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C16BT extends XCoreIDLBridgeMethod<C16BV, InterfaceC20775616Bj> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "20776"));

    @XBridgeMethodName(name = "shareWebToChat", params = {"type", "uid", "cid", MiPushMessage.KEY_TITLE, "desc", "pic_url", "web_url", "awe_type", "ui_extra", "msg_track", "hint", "bg_url", "web_url_v2", "web_url_v2_version", "hide_bottom_tips", "hide_toast", "once_close", "half_screen", "exclude_group_type", "big_pic_url", "small_icon_url", "activity_slogan", "share_id", "scene_type", "disable_forward"})
    public final String a = "shareWebToChat";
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
