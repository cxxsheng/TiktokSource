package X;

import com.bytedance.android.live.liveinteract.plantform.model.LinkedListUserInfo;
import com.bytedance.android.live.liveinteract.plantform.model.LinkedListUserInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266630AQg {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkedListUserInfo__ProtoDecoder.META;
    }

    public static LinkedListUserInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkedListUserInfo linkedListUserInfo = new LinkedListUserInfo();
        ((ReflectiveFlexDataNode) linkedListUserInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkedListUserInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkedListUserInfo__ProtoDecoder.meta_expected_leave_time;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkedListUserInfo.expectLeaveTime = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkedListUserInfo__ProtoDecoder.meta_current_time;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkedListUserInfo.currentTime = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkedListUserInfo__ProtoDecoder.meta_join_channel_time;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkedListUserInfo.joinChannelTime = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        return linkedListUserInfo;
    }
}
