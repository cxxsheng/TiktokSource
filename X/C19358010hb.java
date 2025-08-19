package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10hb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19358010hb implements InterfaceC19374810kJ<C19358110hc> {
    public final C19358110hc LIZ;
    public final boolean LIZIZ;

    public C19358010hb() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19358010hb)) {
            return false;
        }
        C19358010hb c19358010hb = (C19358010hb) obj;
        return Intrinsics.areEqual(this.LIZ, c19358010hb.LIZ) && this.LIZIZ == c19358010hb.LIZIZ;
    }

    public final int hashCode() {
        C19358110hc c19358110hc = this.LIZ;
        return ((c19358110hc == null ? 0 : c19358110hc.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendMateNegativeState(data=");
        sb.append(this.LIZ);
        sb.append(", visible=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC19374810kJ
    public final InterfaceC1406270mac getData() {
        return this.LIZ;
    }

    public /* synthetic */ C19358010hb(int i) {
        this(null, true);
    }

    public C19358010hb(C19358110hc c19358110hc, boolean z) {
        this.LIZ = c19358110hc;
        this.LIZIZ = z;
    }
}
