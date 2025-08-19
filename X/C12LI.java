package X;

import androidx.core.util.Pools;

/* renamed from: X.12LI, reason: invalid class name */
/* loaded from: classes35.dex */
public class C12LI extends Pools.SynchronizedPool<C12LH> {
    public C12LI() {
        super(20);
    }

    @Override // androidx.core.util.Pools.SynchronizedPool, androidx.core.util.Pools.SimplePool, androidx.core.util.Pools.Pool
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C12LH acquire() {
        C12LH c12lh = (C12LH) super.acquire();
        if (c12lh == null) {
            return new C12LH();
        }
        return c12lh;
    }

    @Override // androidx.core.util.Pools.SynchronizedPool, androidx.core.util.Pools.SimplePool, androidx.core.util.Pools.Pool
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final boolean release(C12LH c12lh) {
        c12lh.LIZLLL = "";
        c12lh.LIZ = "";
        c12lh.LIZIZ = "";
        c12lh.LJ = 0L;
        c12lh.LJFF = 0L;
        c12lh.LIZJ = "";
        return super.release(c12lh);
    }
}
