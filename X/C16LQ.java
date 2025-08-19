package X;

import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.annotation.XBridgeMethodName;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.16LQ, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C16LQ extends XCoreIDLBridgeMethod<C16LP, C16LR> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "25652"));

    @XBridgeMethodName(name = "shareAwemeIM", params = {"platform", "itemId", "chatType", "secUid", "cid", "chatName", "separateMsg", "enableVideoBtn", "hideQuickEmojiReply", "enableClearBtn", "defaultContent", "imExtra", "uid", "customToast"})
    public final String a = "shareAwemeIM";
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
