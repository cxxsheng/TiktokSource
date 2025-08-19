package X;

import com.bytedance.android.livesdkapi.depend.model.live.CommentPinContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOR, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AOR {
    public static InterfaceC21248117ym LIZIZ() {
        return CommentPinContent__ProtoDecoder.META;
    }

    public static C0AOS LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AOS c0aos = new C0AOS();
        CommentPinContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CommentPinContent__ProtoDecoder.meta_countdown_style;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0aos.LJII = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CommentPinContent__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0aos.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CommentPinContent__ProtoDecoder.meta_commenter_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0aos.LJIIJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = CommentPinContent__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0aos.LIZ = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = CommentPinContent__ProtoDecoder.meta_commenter_nickname;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0aos.LIZLLL = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = CommentPinContent__ProtoDecoder.meta_commenter_open_id;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0aos.LJIIL = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = CommentPinContent__ProtoDecoder.meta_operator_openid;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c0aos.LJIILIIL = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = CommentPinContent__ProtoDecoder.meta_event_time;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c0aos.LJ = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = CommentPinContent__ProtoDecoder.meta_comment_msg_id;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c0aos.LIZJ = ((Long) dataNode.get(interfaceC21252217zR9)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = CommentPinContent__ProtoDecoder.meta_end_time;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c0aos.LJI = ((Long) dataNode.get(interfaceC21252217zR10)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR11 = CommentPinContent__ProtoDecoder.meta_operator_id;
        if (dataNode.contains(interfaceC21252217zR11)) {
            c0aos.LJIIJJI = ((Long) dataNode.get(interfaceC21252217zR11)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = CommentPinContent__ProtoDecoder.meta_msg_time;
        if (dataNode.contains(interfaceC21252217zR12)) {
            c0aos.LJFF = ((Long) dataNode.get(interfaceC21252217zR12)).longValue();
        }
        return c0aos;
    }
}
