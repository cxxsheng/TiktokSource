package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.constant.SuggestWordStateEnum;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0htA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225570htA {
    public final SuggestWordStateEnum LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1225570htA)) {
            return false;
        }
        C1225570htA c1225570htA = (C1225570htA) obj;
        return this.LIZ == c1225570htA.LIZ && Intrinsics.areEqual(this.LIZIZ, c1225570htA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1225570htA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1225570htA.LIZLLL) && Intrinsics.areEqual(this.LJ, c1225570htA.LJ) && Intrinsics.areEqual(this.LJFF, c1225570htA.LJFF) && Intrinsics.areEqual(this.LJI, c1225570htA.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuggestWordModel(state=");
        sb.append(this.LIZ);
        sb.append(", awemeId=");
        sb.append(this.LIZIZ);
        sb.append(", wordsContent=");
        sb.append(this.LIZJ);
        sb.append(", wordsId=");
        sb.append(this.LIZLLL);
        sb.append(", imprId=");
        sb.append(this.LJ);
        sb.append(", reason=");
        sb.append(this.LJFF);
        sb.append(", errorInfo=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1225570htA(SuggestWordStateEnum state, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
    }
}
