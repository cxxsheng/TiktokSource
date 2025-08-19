package X;

import com.bytedance.android.live.broadcast.model.WaitingReviewRule__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09sX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2551809sX {
    public static C2551909sY LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2551909sY c2551909sY = new C2551909sY();
        WaitingReviewRule__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = WaitingReviewRule__ProtoDecoder.meta_link_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2551909sY.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = WaitingReviewRule__ProtoDecoder.meta_pic_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2551909sY.LIZJ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = WaitingReviewRule__ProtoDecoder.meta_paper_text;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2551909sY.LIZIZ = (String) dataNode.get(interfaceC21252217zR3);
        }
        return c2551909sY;
    }
}
