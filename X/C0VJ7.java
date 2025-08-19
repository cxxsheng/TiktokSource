package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VJ7, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VJ7 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VJ7)) {
            return false;
        }
        C0VJ7 c0vj7 = (C0VJ7) obj;
        return Intrinsics.areEqual(this.LIZ, c0vj7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vj7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vj7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vj7.LIZLLL) && Intrinsics.areEqual(this.LJ, c0vj7.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonThemeUiConfig(titleExtraInfo=");
        sb.append(this.LIZ);
        sb.append(", btnExtraInfo=");
        sb.append(this.LIZIZ);
        sb.append(", tagText=");
        sb.append(this.LIZJ);
        sb.append(", tagTextColor=");
        sb.append(this.LIZLLL);
        sb.append(", tagBgColor=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0VJ7(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
