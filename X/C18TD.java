package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18TD, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18TD {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18TD)) {
            return false;
        }
        C18TD c18td = (C18TD) obj;
        return Intrinsics.areEqual(this.LIZ, c18td.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18td.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18td.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c18td.LIZLLL) && Intrinsics.areEqual(this.LJ, c18td.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdProductLogModel(tag=");
        sb.append(this.LIZ);
        sb.append(", label=");
        sb.append(this.LIZIZ);
        sb.append(", creativeId=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append(this.LIZLLL);
        sb.append(", groupId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18TD() {
        this("", "", null, null, null);
    }

    public C18TD(String tag, String label, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        this.LIZ = tag;
        this.LIZIZ = label;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
