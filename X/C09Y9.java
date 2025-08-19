package X;

import com.bytedance.android.livesdk.rank.RankEntrancePage;
import com.bytedance.android.livesdk.rank.RankEntrancePage__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Y9, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09Y9 {
    public static InterfaceC21248117ym LIZIZ() {
        return RankEntrancePage__ProtoDecoder.META;
    }

    public static RankEntrancePage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RankEntrancePage rankEntrancePage = new RankEntrancePage();
        RankEntrancePage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RankEntrancePage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            rankEntrancePage.content = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RankEntrancePage__ProtoDecoder.meta_content_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            rankEntrancePage.contentType = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RankEntrancePage__ProtoDecoder.meta_jump_rank_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            rankEntrancePage.rankType = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return rankEntrancePage;
    }
}
