package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zrg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916570zrg {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final C1914690zoe LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1916570zrg)) {
            return false;
        }
        C1916570zrg c1916570zrg = (C1916570zrg) obj;
        return Intrinsics.areEqual(this.LIZ, c1916570zrg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1916570zrg.LIZIZ) && this.LIZJ == c1916570zrg.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1916570zrg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1916570zrg.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str3 = this.LIZLLL;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoApiBizResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", isDowngrade=");
        sb.append(this.LIZJ);
        sb.append(", logId=");
        sb.append(this.LIZLLL);
        sb.append(", ditoResponse=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1916570zrg(String str, String str2, String str3, C1914690zoe c1914690zoe) {
        this(str, str2, false, str3, c1914690zoe);
    }

    public C1916570zrg(String str, String str2, boolean z, String str3, C1914690zoe ditoResponse) {
        Intrinsics.checkNotNullParameter(ditoResponse, "ditoResponse");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = str3;
        this.LJ = ditoResponse;
    }
}
