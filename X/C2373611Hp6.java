package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hp6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373611Hp6<T> {
    public final C2373571Hp2 LIZ;
    public final C2372751Hni<T> LIZIZ;
    public int LIZJ = -1;
    public C2372881Hnv LIZLLL;

    public final C2372881Hnv LIZ() {
        if (this.LIZLLL == null) {
            this.LIZ.LJ();
            if (this.LIZLLL == null) {
                throw new AssertionError();
            }
        }
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("v");
        sb.append(this.LIZJ);
        sb.append("(");
        sb.append(this.LIZIZ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public C2373611Hp6(C2373571Hp2 c2373571Hp2, C2372751Hni<T> c2372751Hni) {
        this.LIZ = c2373571Hp2;
        this.LIZIZ = c2372751Hni;
    }
}
