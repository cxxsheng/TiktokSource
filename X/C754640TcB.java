package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TcB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754640TcB {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C754640TcB)) {
            return false;
        }
        C754640TcB c754640TcB = (C754640TcB) obj;
        return Intrinsics.areEqual(this.LIZ, c754640TcB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c754640TcB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c754640TcB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c754640TcB.LIZLLL);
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
        sb.append("VideoQualityWYSWYGSize(renderInitCalculateSize=");
        sb.append(this.LIZ);
        sb.append(", renderCanvasExportSize=");
        sb.append(this.LIZIZ);
        sb.append(", renderUpSampleSize=");
        sb.append(this.LIZJ);
        sb.append(", renderDownloadSampleSize=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C754640TcB(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
