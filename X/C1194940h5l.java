package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.visualsearch.vm.ResponseCode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h5l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194940h5l {
    public final ResponseCode LIZ;
    public final C1194880h5f LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1194940h5l)) {
            return false;
        }
        C1194940h5l c1194940h5l = (C1194940h5l) obj;
        return this.LIZ == c1194940h5l.LIZ && Intrinsics.areEqual(this.LIZIZ, c1194940h5l.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1194940h5l.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C1194880h5f c1194880h5f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1194880h5f == null ? 0 : c1194880h5f.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisualSearchResponse(code=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", requestId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1194940h5l(ResponseCode code, C1194880h5f c1194880h5f, Integer num) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.LIZ = code;
        this.LIZIZ = c1194880h5f;
        this.LIZJ = num;
    }
}
