package X;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Pair;

/* renamed from: X.17H2, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17H2 {
    public boolean LIZIZ;
    public C17H7 LIZJ;
    public long LIZLLL;
    public String LIZ = "";
    public final ConcurrentHashMap<String, String> LJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, Pair<Double, Long>> LJFF = new ConcurrentHashMap<>();
    public final ConcurrentLinkedQueue<Double> LJI = new ConcurrentLinkedQueue<>();

    public final Pair<Double, Long> LIZ(int i) {
        return this.LJFF.get(Integer.valueOf(i));
    }
}
