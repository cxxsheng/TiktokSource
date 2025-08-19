package X;

import com.bytedance.android.livesdk.gift.model.GiftStructFansClubInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266050AOa {
    public static InterfaceC21248117ym LIZIZ() {
        return GiftStructFansClubInfo__ProtoDecoder.META;
    }

    public static C266060AOb LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C266060AOb c266060AOb = new C266060AOb();
        GiftStructFansClubInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GiftStructFansClubInfo__ProtoDecoder.meta_insert_pos;
        if (dataNode.contains(interfaceC21252217zR)) {
            c266060AOb.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GiftStructFansClubInfo__ProtoDecoder.meta_min_level;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c266060AOb.LIZ = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return c266060AOb;
    }
}
