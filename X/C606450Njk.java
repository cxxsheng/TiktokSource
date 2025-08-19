package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Njk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606450Njk {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C606450Njk)) {
            return false;
        }
        C606450Njk c606450Njk = (C606450Njk) obj;
        return Intrinsics.areEqual(this.LIZ, c606450Njk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c606450Njk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c606450Njk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c606450Njk.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZLLL;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorParams(secAuthorId=");
        sb.append(this.LIZ);
        sb.append(", categoryId=");
        sb.append(this.LIZIZ);
        sb.append(", subCategoryId=");
        sb.append(this.LIZJ);
        sb.append(", sortType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C606450Njk(String secAuthorId, String str, String str2, Long l) {
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        this.LIZ = secAuthorId;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = l;
    }
}
