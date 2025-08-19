package X;

import com.google.common.cache.Striped64;
import sun.misc.Unsafe;

/* renamed from: X.1A3p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177461A3p {
    public static final Unsafe LIZIZ;
    public static final long LIZJ;
    public volatile long LIZ;

    static {
        try {
            Unsafe unsafe = Striped64.getUnsafe();
            LIZIZ = unsafe;
            LIZJ = unsafe.objectFieldOffset(C2177461A3p.class.getDeclaredField("LIZ"));
        } catch (Exception e) {
            throw new Error(e);
        }
    }

    public C2177461A3p(long j) {
        this.LIZ = j;
    }

    public final boolean LIZ(long j, long j2) {
        return LIZIZ.compareAndSwapLong(this, LIZJ, j, j2);
    }
}
