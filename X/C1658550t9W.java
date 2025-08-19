package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t9W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1658550t9W {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;
    public final long LJIIIIZZ;
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1658550t9W)) {
            return false;
        }
        C1658550t9W c1658550t9W = (C1658550t9W) obj;
        return Intrinsics.areEqual(this.LIZ, c1658550t9W.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1658550t9W.LIZIZ) && this.LIZJ == c1658550t9W.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1658550t9W.LIZLLL) && this.LJ == c1658550t9W.LJ && this.LJFF == c1658550t9W.LJFF && this.LJI == c1658550t9W.LJI && Intrinsics.areEqual(this.LJII, c1658550t9W.LJII) && this.LJIIIIZZ == c1658550t9W.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1658550t9W.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        String str3 = this.LJII;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        long j = this.LJIIIIZZ;
        return ((iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJIIIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryPlayTimeParams(authorId=");
        sb.append(this.LIZ);
        sb.append(", folderId=");
        sb.append(this.LIZIZ);
        sb.append(", contentCount=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(", readCount=");
        sb.append(this.LJ);
        sb.append(", fromIndex=");
        sb.append(this.LJFF);
        sb.append(", currentIndex=");
        sb.append(this.LJI);
        sb.append(", groupId=");
        sb.append(this.LJII);
        sb.append(", duration=");
        sb.append(this.LJIIIIZZ);
        sb.append(", previousPage=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1658550t9W(int i, int i2, int i3, int i4, long j, String str, String str2, String enterFrom, String str3, String previousPage) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = enterFrom;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = str3;
        this.LJIIIIZZ = j;
        this.LJIIIZ = previousPage;
    }
}
