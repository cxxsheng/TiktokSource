package X;

import com.bytedance.android.livesdk.interactivity.api.like.model.DoubleLikeSyncData__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rD5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583880rD5 {
    public static C1583890rD6 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1583890rD6 c1583890rD6 = new C1583890rD6();
        DoubleLikeSyncData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DoubleLikeSyncData__ProtoDecoder.meta_normal_display_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1583890rD6.LIZJ = (Text) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DoubleLikeSyncData__ProtoDecoder.meta_self_display_text;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1583890rD6.LIZIZ = (Text) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = DoubleLikeSyncData__ProtoDecoder.meta_doubleLikeStatus;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1583890rD6.LIZ = (C1597420rYv) dataNode.get(interfaceC21252217zR3);
        }
        return c1583890rD6;
    }
}
