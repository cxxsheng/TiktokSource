package X;

import com.bytedance.android.live.profit.fansclub.transfer.UserFansClubInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17XW, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17XW {
    public static C17XK LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C17XK c17xk = new C17XK();
        UserFansClubInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UserFansClubInfo__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            c17xk.LIZJ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UserFansClubInfo__ProtoDecoder.meta_club_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c17xk.LIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = UserFansClubInfo__ProtoDecoder.meta_level;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c17xk.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return c17xk;
    }
}
