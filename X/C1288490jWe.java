package X;

import android.os.Looper;
import androidx.core.util.Pools;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/* renamed from: X.0jWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288490jWe {
    public static int LIZ;
    public static Looper LIZIZ;
    public static boolean LJ;
    public static final Set<C1288520jWh> LIZJ = new HashSet();
    public static final Pools.SimplePool<C1288520jWh> LIZLLL = new Pools.SimplePool<>(100);
    public static final Random LJFF = new Random(System.currentTimeMillis());
}
