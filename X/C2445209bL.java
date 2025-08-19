package X;

import com.bytedance.android.livesdk.message.model.QuizAudienceStatusMessage_Quiz__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09bL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2445209bL {
    public static InterfaceC21248117ym LIZIZ() {
        return QuizAudienceStatusMessage_Quiz__ProtoDecoder.META;
    }

    public static C2445309bM LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2445309bM c2445309bM = new C2445309bM();
        QuizAudienceStatusMessage_Quiz__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = QuizAudienceStatusMessage_Quiz__ProtoDecoder.meta_quiz_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2445309bM.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = QuizAudienceStatusMessage_Quiz__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2445309bM.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = QuizAudienceStatusMessage_Quiz__ProtoDecoder.meta_options;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2445309bM.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = QuizAudienceStatusMessage_Quiz__ProtoDecoder.meta_quiz_status;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2445309bM.LIZLLL = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = QuizAudienceStatusMessage_Quiz__ProtoDecoder.meta_countdown_time;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2445309bM.LJ = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = QuizAudienceStatusMessage_Quiz__ProtoDecoder.meta_win_option;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2445309bM.LJFF = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = QuizAudienceStatusMessage_Quiz__ProtoDecoder.meta_bet_option;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2445309bM.LJI = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = QuizAudienceStatusMessage_Quiz__ProtoDecoder.meta_gain;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2445309bM.LJII = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = QuizAudienceStatusMessage_Quiz__ProtoDecoder.meta_template_id;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c2445309bM.LJIIIIZZ = (String) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = QuizAudienceStatusMessage_Quiz__ProtoDecoder.meta_absolute_end_time;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c2445309bM.LJIIIZ = ((Long) dataNode.get(interfaceC21252217zR10)).longValue();
        }
        return c2445309bM;
    }
}
