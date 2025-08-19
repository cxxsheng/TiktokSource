package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.dynamic.VideoItem__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384471IFu {
    public static InterfaceC21248117ym LIZIZ() {
        return VideoItem__ProtoDecoder.META;
    }

    public static C2384481IFv LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2384481IFv c2384481IFv = new C2384481IFv();
        VideoItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VideoItem__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2384481IFv.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VideoItem__ProtoDecoder.meta_cover;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2384481IFv.LIZJ = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = VideoItem__ProtoDecoder.meta_fragment_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2384481IFv.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = VideoItem__ProtoDecoder.meta_item_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2384481IFv.LJFF = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = VideoItem__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2384481IFv.LJI = ((Long) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = VideoItem__ProtoDecoder.meta_play_number;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2384481IFv.LJII = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = VideoItem__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2384481IFv.LJIIIIZZ = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = VideoItem__ProtoDecoder.meta_paid_live_type;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2384481IFv.LJIIIZ = ((Integer) dataNode.get(interfaceC21252217zR8)).intValue();
        }
        return c2384481IFv;
    }
}
