package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GPg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419250GPg extends C0GOX {
    public final String LIZ;
    public final boolean LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C419250GPg)) {
            return false;
        }
        C419250GPg c419250GPg = (C419250GPg) obj;
        return Intrinsics.areEqual(this.LIZ, c419250GPg.LIZ) && this.LIZIZ == c419250GPg.LIZIZ && Intrinsics.areEqual(this.LIZJ, c419250GPg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c419250GPg.LIZLLL) && Intrinsics.areEqual(this.LJ, c419250GPg.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Long l = this.LIZJ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetectStandardResultModel(path=");
        sb.append(this.LIZ);
        sb.append(", valid=");
        sb.append(this.LIZIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZJ);
        sb.append(", errorMsg=");
        sb.append(this.LIZLLL);
        sb.append(", message=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C419250GPg(Long l, String path, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = z;
        this.LIZJ = l;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
