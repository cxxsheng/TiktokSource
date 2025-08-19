package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalsTipBarAction__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASH, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ASH {
    public static C0ASI LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ASI c0asi = new C0ASI();
        RivalsTipBarAction__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RivalsTipBarAction__ProtoDecoder.meta_action_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0asi.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RivalsTipBarAction__ProtoDecoder.meta_action_img;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0asi.LIZIZ = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        return c0asi;
    }
}
