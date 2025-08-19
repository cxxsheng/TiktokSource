package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213670hZy {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final Bitmap LJ;
    public final SearchVTagInfo LJFF;
    public final Integer LJI;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1213670hZy() {
        String str = null;
        this(false, str, str, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1213670hZy)) {
            return false;
        }
        C1213670hZy c1213670hZy = (C1213670hZy) obj;
        return this.LIZ == c1213670hZy.LIZ && Intrinsics.areEqual(this.LIZIZ, c1213670hZy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1213670hZy.LIZJ) && this.LIZLLL == c1213670hZy.LIZLLL && Intrinsics.areEqual(this.LJ, c1213670hZy.LJ) && Intrinsics.areEqual(this.LJFF, c1213670hZy.LJFF) && Intrinsics.areEqual(this.LJI, c1213670hZy.LJI);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Bitmap bitmap = this.LJ;
        int iHashCode3 = (iHashCode2 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        SearchVTagInfo searchVTagInfo = this.LJFF;
        int iHashCode4 = (iHashCode3 + (searchVTagInfo == null ? 0 : searchVTagInfo.hashCode())) * 31;
        Integer num = this.LJI;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickInfo(isClickPic=");
        sb.append(this.LIZ);
        sb.append(", wordsContent=");
        sb.append(this.LIZIZ);
        sb.append(", wordsIntent=");
        sb.append(this.LIZJ);
        sb.append(", clickFromVideoFrame=");
        sb.append(this.LIZLLL);
        sb.append(", videoFrameBitmap=");
        sb.append(this.LJ);
        sb.append(", searchVTag=");
        sb.append(this.LJFF);
        sb.append(", itemPlayTime=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1213670hZy(boolean z, String str, String str2, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) == 0 ? str2 : null, false, null, null, null);
    }

    public C1213670hZy(boolean z, String str, String str2, boolean z2, Bitmap bitmap, SearchVTagInfo searchVTagInfo, Integer num) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z2;
        this.LJ = bitmap;
        this.LJFF = searchVTagInfo;
        this.LJI = num;
    }
}
