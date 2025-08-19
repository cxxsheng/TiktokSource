package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* renamed from: X.1AA4, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AA4 {
    public final AbstractC20624915gS LIZ;
    public final String[] LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI = -1;

    public final int hashCode() {
        return (Arrays.hashCode(this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionRequest{mHelper=");
        sb.append(this.LIZ);
        sb.append(", mPerms=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", mRequestCode=");
        sb.append(this.LIZJ);
        sb.append(", mRationale='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", mPositiveButtonText='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", mNegativeButtonText='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", mTheme=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1AA4.class != obj.getClass()) {
            return false;
        }
        C1AA4 c1aa4 = (C1AA4) obj;
        if (Arrays.equals(this.LIZIZ, c1aa4.LIZIZ) && this.LIZJ == c1aa4.LIZJ) {
            return true;
        }
        return false;
    }

    public C1AA4(AbstractC20624915gS abstractC20624915gS, String[] strArr, int i, String str, String str2, String str3) {
        this.LIZ = abstractC20624915gS;
        this.LIZIZ = (String[]) strArr.clone();
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
    }
}
