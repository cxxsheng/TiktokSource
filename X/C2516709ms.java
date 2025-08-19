package X;

import com.bytedance.android.livesdk.gameguess.model.IsGameRoomByMergeTagResult__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2516709ms {
    public static C2516809mt LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2516809mt c2516809mt = new C2516809mt();
        IsGameRoomByMergeTagResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = IsGameRoomByMergeTagResult__ProtoDecoder.meta_has_processing_quiz;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2516809mt.LIZIZ = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = IsGameRoomByMergeTagResult__ProtoDecoder.meta_is_game_room;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2516809mt.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        return c2516809mt;
    }
}
