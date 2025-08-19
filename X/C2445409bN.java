package X;

import com.bytedance.android.livesdk.message.model.QuizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09bN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2445409bN {
    public static InterfaceC21248117ym LIZIZ() {
        return QuizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder.META;
    }

    public static C2445509bO LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2445509bO c2445509bO = new C2445509bO();
        QuizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = QuizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder.meta_quiz_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2445509bO.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = QuizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder.meta_quiz_title;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2445509bO.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = QuizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder.meta_options;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2445509bO.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = QuizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder.meta_quiz_status;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2445509bO.LIZLLL = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = QuizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder.meta_countdown_time;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2445509bO.LJ = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = QuizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder.meta_win_option;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2445509bO.LJFF = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = QuizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder.meta_template_id;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2445509bO.LJI = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = QuizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder.meta_fail_reason;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2445509bO.LJII = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = QuizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder.meta_create_time;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c2445509bO.LJIIIIZZ = ((Long) dataNode.get(interfaceC21252217zR9)).toString();
        }
        return c2445509bO;
    }
}
