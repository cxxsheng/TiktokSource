package X;

import com.bytedance.android.live.broadcastgame.channel.GameEffectResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475860oOr {
    public static C1475870oOs LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475870oOs c1475870oOs = new C1475870oOs();
        GameEffectResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameEffectResponse__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475870oOs.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GameEffectResponse__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1475870oOs.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        return c1475870oOs;
    }
}
