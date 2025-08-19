package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.EnterVideoResult__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.MoreSpectacular;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABH, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ABH {
    public static C072G LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C072G c072g = new C072G();
        EnterVideoResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EnterVideoResult__ProtoDecoder.meta_episode;
        if (dataNode.contains(interfaceC21252217zR)) {
            c072g.LIZ = (Episode) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EnterVideoResult__ProtoDecoder.meta_vid_is_valid;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c072g.LIZJ = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = EnterVideoResult__ProtoDecoder.meta_not_report_pv;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c072g.LIZLLL = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = EnterVideoResult__ProtoDecoder.meta_more;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c072g.LIZIZ = (MoreSpectacular) dataNode.get(interfaceC21252217zR4);
        }
        return c072g;
    }
}
