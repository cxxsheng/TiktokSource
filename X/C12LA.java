package X;

import androidx.core.util.Pools;

/* renamed from: X.12LA, reason: invalid class name */
/* loaded from: classes35.dex */
public class C12LA extends Pools.SynchronizedPool<C12L7> {
    public C12LA() {
        super(20);
    }

    @Override // androidx.core.util.Pools.SynchronizedPool, androidx.core.util.Pools.SimplePool, androidx.core.util.Pools.Pool
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C12L7 acquire() {
        C12L7 c12l7 = (C12L7) super.acquire();
        if (c12l7 == null) {
            return new C12L7();
        }
        return c12l7;
    }

    @Override // androidx.core.util.Pools.SynchronizedPool, androidx.core.util.Pools.SimplePool, androidx.core.util.Pools.Pool
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final boolean release(C12L7 c12l7) {
        c12l7.LIZLLL = "";
        c12l7.LIZ = "";
        c12l7.LIZIZ = "";
        c12l7.LJ = 0L;
        c12l7.LJFF = 0L;
        c12l7.LIZJ = "";
        return super.release(c12l7);
    }
}
