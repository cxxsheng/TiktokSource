package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSRoomIDData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ABI {
    public static C0ABJ LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ABJ c0abj = new C0ABJ();
        VSRoomIDData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VSRoomIDData__ProtoDecoder.meta_episode_stage;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0abj.LIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VSRoomIDData__ProtoDecoder.meta_episode;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0abj.LIZJ = (Episode) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = VSRoomIDData__ProtoDecoder.meta_room;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0abj.LIZIZ = (IRoom) dataNode.get(interfaceC21252217zR3);
        }
        return c0abj;
    }
}
