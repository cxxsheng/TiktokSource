package X;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0NL1, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NL1 {
    public static final ConcurrentHashMap<Integer, ConcurrentHashMap<Integer, Integer>> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, Pair<Integer, Integer>> LIZIZ = new ConcurrentHashMap<>();
    public static final Pair<Integer, Integer> LIZJ = TuplesKt.to(0, 0);
    public static final IntRange LIZLLL = RangesKt___RangesKt.until(200001, 300000);
    public static final AtomicInteger LJ = new AtomicInteger(200001);
}
