package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gb7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175940gb7 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1175940gb7)) {
            return false;
        }
        C1175940gb7 c1175940gb7 = (C1175940gb7) obj;
        return Intrinsics.areEqual(this.LIZ, c1175940gb7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1175940gb7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1175940gb7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1175940gb7.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagLocalMobParams(tagName=");
        sb.append(this.LIZ);
        sb.append(", searchId=");
        sb.append(this.LIZIZ);
        sb.append(", searchType=");
        sb.append(this.LIZJ);
        sb.append(", tagTabName=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1175940gb7(String str, String str2, String tagTabName) {
        Intrinsics.checkNotNullParameter(tagTabName, "tagTabName");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = "general_search";
        this.LIZLLL = tagTabName;
    }
}
