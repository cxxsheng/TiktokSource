package X;

import com.bytedance.android.live.base.model.user.Author__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266580AQb {
    public static InterfaceC21248117ym LIZIZ() {
        return Author__ProtoDecoder.META;
    }

    public static C266590AQc LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C266590AQc c266590AQc = new C266590AQc();
        Author__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = Author__ProtoDecoder.meta_video_total_play_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            c266590AQc.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = Author__ProtoDecoder.meta_video_total_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c266590AQc.LIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = Author__ProtoDecoder.meta_video_total_share_count;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c266590AQc.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = Author__ProtoDecoder.meta_variety_show_play_count;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c266590AQc.LJ = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = Author__ProtoDecoder.meta_video_total_favorite_count;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c266590AQc.LJFF = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = Author__ProtoDecoder.meta_video_total_series_count;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c266590AQc.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        return c266590AQc;
    }
}
