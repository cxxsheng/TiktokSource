package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cna, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328550Cna {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C328550Cna)) {
            return false;
        }
        C328550Cna c328550Cna = (C328550Cna) obj;
        return Intrinsics.areEqual(this.LIZ, c328550Cna.LIZ) && Intrinsics.areEqual(this.LIZIZ, c328550Cna.LIZIZ) && this.LIZJ == c328550Cna.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportCpsTrackRequest(productId=");
        sb.append(this.LIZ);
        sb.append(", cpsTrack=");
        sb.append(this.LIZIZ);
        sb.append(", reportType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C328550Cna() {
        this(null, null, 1);
    }

    public C328550Cna(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
