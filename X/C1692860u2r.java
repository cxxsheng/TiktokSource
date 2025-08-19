package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692860u2r {
    public int LIZ;
    public int LIZIZ;
    public String LIZJ;
    public List<String> LIZLLL;

    public C1692860u2r() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1692860u2r)) {
            return false;
        }
        C1692860u2r c1692860u2r = (C1692860u2r) obj;
        return this.LIZ == c1692860u2r.LIZ && this.LIZIZ == c1692860u2r.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1692860u2r.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1692860u2r.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaymentDataRefreshParam(videoType=");
        sb.append(this.LIZ);
        sb.append(", refreshType=");
        sb.append(this.LIZIZ);
        sb.append(", albumId=");
        sb.append(this.LIZJ);
        sb.append(", aidList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1692860u2r(Object obj) {
        ArrayList arrayList = new ArrayList();
        this.LIZ = -1;
        this.LIZIZ = 0;
        this.LIZJ = "";
        this.LIZLLL = arrayList;
    }
}
