package X;

import com.bytedance.android.live.profit.lottery.model.LotteryCandidateState__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Yh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21090017Yh {
    public static C21080817Ut LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C21080817Ut c21080817Ut = new C21080817Ut();
        LotteryCandidateState__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LotteryCandidateState__ProtoDecoder.meta_candidate_state;
        if (dataNode.contains(interfaceC21252217zR)) {
            c21080817Ut.LIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LotteryCandidateState__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c21080817Ut.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        return c21080817Ut;
    }
}
