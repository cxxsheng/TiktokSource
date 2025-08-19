package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FQ7, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FQ7 {
    public String LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public int LJ;
    public Map<String, String> LJFF;

    public C0FQ7() {
        this(null, null, 0, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FQ7)) {
            return false;
        }
        C0FQ7 c0fq7 = (C0FQ7) obj;
        return Intrinsics.areEqual(this.LIZ, c0fq7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0fq7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0fq7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0fq7.LIZLLL) && this.LJ == c0fq7.LJ && Intrinsics.areEqual(this.LJFF, c0fq7.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31;
        Map<String, String> map = this.LJFF;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseSettingUIData(leftTitleStr=");
        sb.append(this.LIZ);
        sb.append(", leftHintStr=");
        sb.append(this.LIZIZ);
        sb.append(", rightTitleStr=");
        sb.append(this.LIZJ);
        sb.append(", featureID=");
        sb.append(this.LIZLLL);
        sb.append(", paddingCount=");
        sb.append(this.LJ);
        sb.append(", ext=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FQ7(String str, String str2, int i, int i2) {
        String featureID;
        str = (i2 & 1) != 0 ? null : str;
        str2 = (i2 & 4) != 0 ? null : str2;
        if ((i2 & 8) != 0) {
            featureID = "";
        } else {
            featureID = null;
        }
        i = (i2 & 16) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(featureID, "featureID");
        this.LIZ = str;
        this.LIZIZ = null;
        this.LIZJ = str2;
        this.LIZLLL = featureID;
        this.LJ = i;
        this.LJFF = null;
    }
}
