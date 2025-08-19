package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14E0, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14E0 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final C14E4 LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14E0)) {
            return false;
        }
        C14E0 c14e0 = (C14E0) obj;
        return Intrinsics.areEqual(this.LIZ, c14e0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14e0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14e0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c14e0.LIZLLL) && Intrinsics.areEqual(this.LJ, c14e0.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C14E4 c14e4 = this.LJ;
        return iHashCode3 + (c14e4 != null ? c14e4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabLandBackInfo(targetTabId=");
        sb.append(this.LIZ);
        sb.append(", displayTabId=");
        sb.append(this.LIZIZ);
        sb.append(", sourceSchema=");
        sb.append(this.LIZJ);
        sb.append(", targetPage=");
        sb.append(this.LIZLLL);
        sb.append(", styleConfig=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C14E0(String str, String displayTabId, String str2, String str3, C14E4 c14e4) {
        Intrinsics.checkNotNullParameter(displayTabId, "displayTabId");
        this.LIZ = str;
        this.LIZIZ = displayTabId;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = c14e4;
    }
}
