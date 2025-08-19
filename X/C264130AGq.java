package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.live.RankUser__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264130AGq {
    public static InterfaceC21248117ym LIZIZ() {
        return RankUser__ProtoDecoder.META;
    }

    public static C264140AGr LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C264140AGr c264140AGr = new C264140AGr();
        RankUser__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RankUser__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c264140AGr.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RankUser__ProtoDecoder.meta_rank;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c264140AGr.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RankUser__ProtoDecoder.meta_user_avatar;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c264140AGr.LIZJ = (ImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RankUser__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c264140AGr.LJ = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RankUser__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c264140AGr.LIZIZ = (String) dataNode.get(interfaceC21252217zR5);
        }
        return c264140AGr;
    }
}
