package X;

import com.bytedance.android.live.base.model.user.SubscribeInfo;
import com.bytedance.android.live.base.model.user.SubscribeInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFP, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFP {
    public static SubscribeInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        SubscribeInfo subscribeInfo = new SubscribeInfo();
        SubscribeInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SubscribeInfo__ProtoDecoder.meta_is_member;
        if (dataNode.contains(interfaceC21252217zR)) {
            subscribeInfo.isMember = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = SubscribeInfo__ProtoDecoder.meta_member_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            subscribeInfo.memberCount = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = SubscribeInfo__ProtoDecoder.meta_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            subscribeInfo.routeUrl = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = SubscribeInfo__ProtoDecoder.meta_member_count_str;
        if (dataNode.contains(interfaceC21252217zR4)) {
            subscribeInfo.memberCountStr = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = SubscribeInfo__ProtoDecoder.meta_member_count_substr;
        if (dataNode.contains(interfaceC21252217zR5)) {
            subscribeInfo.memberCountSubStr = (String) dataNode.get(interfaceC21252217zR5);
        }
        return subscribeInfo;
    }
}
