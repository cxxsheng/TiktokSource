package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12sb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19935812sb extends C19939112t8 {
    public static final C19935812sb LJIIL = new C19935812sb();

    public C19935812sb() {
        super(30000, "f_play", "");
    }

    @Override // X.C19939112t8
    public final void LJI(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (!this.LJI) {
            return;
        }
        C19935612sZ c19935612sZ = this.LJIIIIZZ;
        c19935612sZ.LIZLLL.writeLock().lock();
        try {
            if (!c19935612sZ.LIZ.contains(aid)) {
                c19935612sZ.LIZ.add(aid);
            }
        } finally {
            c19935612sZ.LIZLLL.writeLock().unlock();
        }
    }
}
