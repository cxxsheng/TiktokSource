package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337980D6r {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public C337980D6r() {
        this(null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C337980D6r)) {
            return false;
        }
        C337980D6r c337980D6r = (C337980D6r) obj;
        return Intrinsics.areEqual(this.LIZ, c337980D6r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c337980D6r.LIZIZ) && this.LIZJ == c337980D6r.LIZJ;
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

    public C337980D6r(String str, String str2, int i) {
        int i2;
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        if ((i & 4) != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i2;
    }
}
