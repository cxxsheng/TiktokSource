package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BDD, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BDD implements InterfaceC534800KrT {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final AbstractC1298010jm0 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BDD)) {
            return false;
        }
        C1BDD c1bdd = (C1BDD) obj;
        return Intrinsics.areEqual(this.LIZ, c1bdd.LIZ) && this.LIZIZ == c1bdd.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1bdd.LIZJ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ) * 31;
        AbstractC1298010jm0 abstractC1298010jm0 = this.LIZJ;
        return iHashCode + (abstractC1298010jm0 != null ? abstractC1298010jm0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardShowEvent(aweme=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", reason=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1BDD(Aweme aweme, int i, AbstractC1298010jm0 abstractC1298010jm0) {
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = abstractC1298010jm0;
    }
}
