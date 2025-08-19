package X;

import com.bytedance.android.livesdk.message.model.BetOption__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09aB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2438009aB {
    public static InterfaceC21248117ym LIZIZ() {
        return BetOption__ProtoDecoder.META;
    }

    public static C2438109aC LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2438109aC c2438109aC = new C2438109aC();
        BetOption__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BetOption__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2438109aC.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BetOption__ProtoDecoder.meta_option_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2438109aC.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BetOption__ProtoDecoder.meta_money;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2438109aC.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BetOption__ProtoDecoder.meta_rate;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2438109aC.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = BetOption__ProtoDecoder.meta_win;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2438109aC.LJ = ((Boolean) dataNode.get(interfaceC21252217zR5)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = BetOption__ProtoDecoder.meta_can_bet;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2438109aC.LJFF = ((Boolean) dataNode.get(interfaceC21252217zR6)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = BetOption__ProtoDecoder.meta_can_bet_money;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2438109aC.LJI = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        return c2438109aC;
    }
}
