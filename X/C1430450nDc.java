package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nDc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430450nDc {
    public String LIZ;
    public Bitmap LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public C1430450nDc() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1430450nDc)) {
            return false;
        }
        C1430450nDc c1430450nDc = (C1430450nDc) obj;
        return Intrinsics.areEqual(this.LIZ, c1430450nDc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1430450nDc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1430450nDc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1430450nDc.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Bitmap bitmap = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchData(searchText=");
        sb.append(this.LIZ);
        sb.append(", searchBitmap=");
        sb.append(this.LIZIZ);
        sb.append(", containerEnterFrom=");
        sb.append(this.LIZJ);
        sb.append(", containerEnterMethod=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1430450nDc(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
