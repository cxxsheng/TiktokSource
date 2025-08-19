package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.interact.model.PkBarAction__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ASF {
    public static C0ASG LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ASG c0asg = new C0ASG();
        PkBarAction__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PkBarAction__ProtoDecoder.meta_action_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0asg.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PkBarAction__ProtoDecoder.meta_action_img;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0asg.LIZIZ = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        return c0asg;
    }
}
