package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210460hUn {
    public String LIZ;
    public Bitmap LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;

    public C1210460hUn() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1210460hUn)) {
            return false;
        }
        C1210460hUn c1210460hUn = (C1210460hUn) obj;
        return Intrinsics.areEqual(this.LIZ, c1210460hUn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1210460hUn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1210460hUn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1210460hUn.LIZLLL) && Intrinsics.areEqual(this.LJ, c1210460hUn.LJ) && Intrinsics.areEqual(this.LJFF, c1210460hUn.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Bitmap bitmap = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAiOriginalQueryButtonData(queryText=");
        sb.append(this.LIZ);
        sb.append(", iconBitmap=");
        sb.append(this.LIZIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZJ);
        sb.append(", aiScheme=");
        sb.append(this.LIZLLL);
        sb.append(", queryTitle=");
        sb.append(this.LJ);
        sb.append(", searchId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1210460hUn(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }
}
