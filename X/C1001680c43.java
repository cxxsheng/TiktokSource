package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c43, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001680c43 {
    public static void LIZ(InterfaceC1001690c44 interfaceC1001690c44) {
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("draw_total_duration", String.valueOf(interfaceC1001690c44.LJFF())), TuplesKt.to("sdk_total_duration", String.valueOf(interfaceC1001690c44.LIZJ())), TuplesKt.to("proto_duration", String.valueOf(interfaceC1001690c44.LJ())), TuplesKt.to("stretch_duration", String.valueOf(interfaceC1001690c44.LIZLLL())), TuplesKt.to("view_duration", String.valueOf(interfaceC1001690c44.LIZIZ())), TuplesKt.to("other_duration", String.valueOf(interfaceC1001690c44.LIZ())));
        mapMutableMapOf.putAll(interfaceC1001690c44.getExtraParams());
        C1002310c54.LIZJ("life_mall_feeds_card_load_cost", mapMutableMapOf);
    }

    public static void LIZIZ(InterfaceC1001690c44 interfaceC1001690c44, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        interfaceC1001690c44.getExtraParams().putAll(params);
    }
}
