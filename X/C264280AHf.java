package X;

import com.bytedance.android.live.base.model.live.RoomStats;
import com.bytedance.android.live.base.model.live.RoomStats_UserComposition__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264280AHf {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomStats_UserComposition__ProtoDecoder.META;
    }

    public static RoomStats.UserComposition LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomStats.UserComposition userComposition = new RoomStats.UserComposition();
        ((ReflectiveFlexDataNode) userComposition.getDataNode()).setupFieldValueMapFrom(dataNode);
        RoomStats_UserComposition__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomStats_UserComposition__ProtoDecoder.meta_city;
        if (dataNode.contains(interfaceC21252217zR)) {
            userComposition.city = ((Double) dataNode.get(interfaceC21252217zR)).doubleValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomStats_UserComposition__ProtoDecoder.meta_my_follow;
        if (dataNode.contains(interfaceC21252217zR2)) {
            userComposition.follow = ((Double) dataNode.get(interfaceC21252217zR2)).doubleValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomStats_UserComposition__ProtoDecoder.meta_video_detail;
        if (dataNode.contains(interfaceC21252217zR3)) {
            userComposition.video = ((Double) dataNode.get(interfaceC21252217zR3)).doubleValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomStats_UserComposition__ProtoDecoder.meta_other;
        if (dataNode.contains(interfaceC21252217zR4)) {
            userComposition.other = ((Double) dataNode.get(interfaceC21252217zR4)).doubleValue();
        }
        return userComposition;
    }
}
