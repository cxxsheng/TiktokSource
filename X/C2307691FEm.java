package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FEm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307691FEm {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2307691FEm)) {
            return false;
        }
        C2307691FEm c2307691FEm = (C2307691FEm) obj;
        return Intrinsics.areEqual(this.LIZ, c2307691FEm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2307691FEm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2307691FEm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2307691FEm.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieParams(selectedDarkUrl=");
        sb.append(this.LIZ);
        sb.append(", unSelectDarkUrl=");
        sb.append(this.LIZIZ);
        sb.append(", selectedLightUrl=");
        sb.append(this.LIZJ);
        sb.append(", unSelectLightUrl=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2307691FEm(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
