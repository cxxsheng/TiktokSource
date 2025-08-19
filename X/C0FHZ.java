package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FHZ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FHZ {
    public final String LIZ;
    public String LIZIZ;
    public boolean LIZJ = false;
    public C0FHY LIZLLL = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FHZ)) {
            return false;
        }
        C0FHZ c0fhz = (C0FHZ) obj;
        return Intrinsics.areEqual(this.LIZ, c0fhz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0fhz.LIZIZ) && this.LIZJ == c0fhz.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0fhz.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        C0FHY c0fhy = this.LIZLLL;
        return iHashCode + (c0fhy == null ? 0 : c0fhy.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextSubstitutionValue(original=");
        sb.append(this.LIZ);
        sb.append(", substitution=");
        sb.append(this.LIZIZ);
        sb.append(", isShowingSubstitution=");
        sb.append(this.LIZJ);
        sb.append(", layoutCache=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FHZ(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
