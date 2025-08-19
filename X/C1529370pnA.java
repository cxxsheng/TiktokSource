package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pnA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529370pnA {
    public static final ConcurrentHashMap<String, C1529380pnB> LIZ = new ConcurrentHashMap<>();

    public static C1529380pnB LIZ(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        ConcurrentHashMap<String, C1529380pnB> concurrentHashMap = LIZ;
        C1529380pnB c1529380pnB = concurrentHashMap.get(bid);
        C1501000p3P.LJFF("interactive_predefine", "getService", MapsKt__MapsKt.mapOf(TuplesKt.to("map", concurrentHashMap.toString()), TuplesKt.to("bid", bid), TuplesKt.to("bidService", String.valueOf(c1529380pnB))));
        return c1529380pnB;
    }
}
