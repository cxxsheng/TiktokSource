package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FHP, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FHP {
    public final C391850FHw LIZ;
    public C391850FHw LIZIZ;
    public boolean LIZJ = false;
    public C0FHL LIZLLL = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FHP)) {
            return false;
        }
        C0FHP c0fhp = (C0FHP) obj;
        return Intrinsics.areEqual(this.LIZ, c0fhp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0fhp.LIZIZ) && this.LIZJ == c0fhp.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0fhp.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        C0FHL c0fhl = this.LIZLLL;
        return iHashCode + (c0fhl == null ? 0 : c0fhl.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextSubstitutionValue(original=");
        sb.append((Object) this.LIZ);
        sb.append(", substitution=");
        sb.append((Object) this.LIZIZ);
        sb.append(", isShowingSubstitution=");
        sb.append(this.LIZJ);
        sb.append(", layoutCache=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FHP(C391850FHw c391850FHw, C391850FHw c391850FHw2) {
        this.LIZ = c391850FHw;
        this.LIZIZ = c391850FHw2;
    }
}
