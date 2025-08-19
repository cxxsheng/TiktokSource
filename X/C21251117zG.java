package X;

import Y.AObjectS345S0200000_43;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17zG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21251117zG<K, V> {
    public static final Object LIZLLL = new Object();
    public final Function0<Pair<K, V>> LIZ;
    public final Map<K, Object> LIZIZ;
    public volatile boolean LIZJ;

    public C21251117zG(AObjectS345S0200000_43 nextEntry) {
        Intrinsics.checkNotNullParameter(nextEntry, "nextEntry");
        this.LIZ = nextEntry;
        this.LIZIZ = new ConcurrentHashMap();
    }
}
