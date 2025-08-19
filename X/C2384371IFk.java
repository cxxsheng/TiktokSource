package X;

import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.FollowInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384371IFk {
    public static InterfaceC21248117ym LIZIZ() {
        return FollowInfo__ProtoDecoder.META;
    }

    public static FollowInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        FollowInfo followInfo = new FollowInfo();
        ((ReflectiveFlexDataNode) followInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        FollowInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FollowInfo__ProtoDecoder.meta_follower_count_str;
        if (dataNode.contains(interfaceC21252217zR)) {
            followInfo.followerCountStr = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FollowInfo__ProtoDecoder.meta_follower_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            followInfo.followerCount = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FollowInfo__ProtoDecoder.meta_invalid_follow_status;
        if (dataNode.contains(interfaceC21252217zR3)) {
            followInfo.invalidFollowStatus = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = FollowInfo__ProtoDecoder.meta_remark_name;
        if (dataNode.contains(interfaceC21252217zR4)) {
            followInfo.remarkName = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = FollowInfo__ProtoDecoder.meta_following_count_str;
        if (dataNode.contains(interfaceC21252217zR5)) {
            followInfo.followingCountStr = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = FollowInfo__ProtoDecoder.meta_push_status;
        if (dataNode.contains(interfaceC21252217zR6)) {
            followInfo.pushStatus = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = FollowInfo__ProtoDecoder.meta_follow_status;
        if (dataNode.contains(interfaceC21252217zR7)) {
            followInfo.followStatus = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = FollowInfo__ProtoDecoder.meta_following_count;
        if (dataNode.contains(interfaceC21252217zR8)) {
            followInfo.followingCount = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        return followInfo;
    }
}
