package X;

import com.bytedance.android.live.profit.fansclub.transfer.FansClubInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Xb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21086817Xb {
    public static C21087017Xd LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C21087017Xd c21087017Xd = new C21087017Xd();
        FansClubInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FansClubInfo__ProtoDecoder.meta_total_fans_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            c21087017Xd.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FansClubInfo__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c21087017Xd.LIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        return c21087017Xd;
    }
}
