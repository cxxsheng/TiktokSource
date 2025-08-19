package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0sf5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1639680sf5 {
    public static final /* synthetic */ int LJ = 0;
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;

    static {
        new C1639850sfM();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasTriggerPlay:");
        sb.append(this.LIZ);
        sb.append(", isEffectPaused:");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1639680sf5(boolean z) {
        this(z, false, true, -1);
    }

    public C1639680sf5(boolean z, boolean z2, boolean z3, int i) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = i;
    }
}
