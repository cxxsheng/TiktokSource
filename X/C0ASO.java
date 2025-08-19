package X;

import com.bytedance.android.livesdk.gift.model.GameGiftData_MonkeyGameData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASO, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ASO {
    public static C0ASP LIZ(FlexDataNode dataNode) {
        List<C0ASR> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ASP c0asp = new C0ASP();
        GameGiftData_MonkeyGameData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameGiftData_MonkeyGameData__ProtoDecoder.meta_anchor_rank_best_score;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0asp.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GameGiftData_MonkeyGameData__ProtoDecoder.meta_addend;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0asp.LIZ = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GameGiftData_MonkeyGameData__ProtoDecoder.meta_best_score_self;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0asp.LIZLLL = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GameGiftData_MonkeyGameData__ProtoDecoder.meta_multiplier;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0asp.LJ = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = GameGiftData_MonkeyGameData__ProtoDecoder.meta_token;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0asp.LJI = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = GameGiftData_MonkeyGameData__ProtoDecoder.meta_anchor_rank_best_user_name;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0asp.LIZJ = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = GameGiftData_MonkeyGameData__ProtoDecoder.meta_seed;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c0asp.LJFF = ((Integer) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = GameGiftData_MonkeyGameData__ProtoDecoder.meta_rangeMap;
        if (dataNode.contains(interfaceC21252217zR8)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR8);
        } else {
            if (c0asp.LJII == null) {
                arrayList = new ArrayList<>();
            }
            return c0asp;
        }
        c0asp.LJII = arrayList;
        return c0asp;
    }
}
