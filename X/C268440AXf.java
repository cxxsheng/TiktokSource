package X;

import com.bytedance.android.livesdk.message.model.AudioInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268440AXf {
    public static InterfaceC21248117ym LIZIZ() {
        return AudioInfo__ProtoDecoder.META;
    }

    public static C268450AXg LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C268450AXg c268450AXg = new C268450AXg();
        AudioInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AudioInfo__ProtoDecoder.meta_song_patten;
        if (dataNode.contains(interfaceC21252217zR)) {
            c268450AXg.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AudioInfo__ProtoDecoder.meta_volume_lufs;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c268450AXg.LIZLLL = ((Double) dataNode.get(interfaceC21252217zR2)).doubleValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AudioInfo__ProtoDecoder.meta_audio_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c268450AXg.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AudioInfo__ProtoDecoder.meta_volume_peak;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c268450AXg.LJ = ((Double) dataNode.get(interfaceC21252217zR4)).doubleValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = AudioInfo__ProtoDecoder.meta_url;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c268450AXg.LIZ = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = AudioInfo__ProtoDecoder.meta_file_hash;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c268450AXg.LJFF = (String) dataNode.get(interfaceC21252217zR6);
        }
        return c268450AXg;
    }
}
