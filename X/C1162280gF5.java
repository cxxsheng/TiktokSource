package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gF5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162280gF5 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1162280gF5)) {
            return false;
        }
        C1162280gF5 c1162280gF5 = (C1162280gF5) obj;
        return Intrinsics.areEqual(this.LIZ, c1162280gF5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1162280gF5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1162280gF5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1162280gF5.LIZLLL) && Intrinsics.areEqual(this.LJ, c1162280gF5.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeTabRequestParams(keyword=");
        sb.append(this.LIZ);
        sb.append(", searchSource=");
        sb.append(this.LIZIZ);
        sb.append(", searchChannel=");
        sb.append(this.LIZJ);
        sb.append(", searchScene=");
        sb.append(this.LIZLLL);
        sb.append(", landingStrategy=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1162280gF5(String keyword, String searchSource, String searchChannel, String str) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(searchChannel, "searchChannel");
        this.LIZ = keyword;
        this.LIZIZ = searchSource;
        this.LIZJ = searchChannel;
        this.LIZLLL = "douyin_search";
        this.LJ = str;
    }
}
