package X;

import com.bytedance.android.livesdkapi.depend.model.live.MatchInfo_FollowBtnSkin__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262860ABt {
    public static C262870ABu LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C262870ABu c262870ABu = new C262870ABu();
        MatchInfo_FollowBtnSkin__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MatchInfo_FollowBtnSkin__ProtoDecoder.meta_right_color;
        if (dataNode.contains(interfaceC21252217zR)) {
            c262870ABu.LIZIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MatchInfo_FollowBtnSkin__ProtoDecoder.meta_font_color;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c262870ABu.LIZJ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = MatchInfo_FollowBtnSkin__ProtoDecoder.meta_left_color;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c262870ABu.LIZ = (String) dataNode.get(interfaceC21252217zR3);
        }
        return c262870ABu;
    }
}
