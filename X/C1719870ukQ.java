package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ukQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719870ukQ {

    @SerializedName("fixed")
    public final C1E2I LIZ;

    @SerializedName("smooth_fixed")
    public final C1719890ukS LIZIZ;

    @SerializedName("dynamic")
    public final C2279151E2s LIZJ;

    @SerializedName("smooth_dynamic")
    public final C1719880ukR LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1719870ukQ)) {
            return false;
        }
        C1719870ukQ c1719870ukQ = (C1719870ukQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1719870ukQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1719870ukQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1719870ukQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1719870ukQ.LIZLLL);
    }

    public final int hashCode() {
        C1E2I c1e2i = this.LIZ;
        int iHashCode = (c1e2i == null ? 0 : c1e2i.hashCode()) * 31;
        C1719890ukS c1719890ukS = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1719890ukS == null ? 0 : c1719890ukS.hashCode())) * 31;
        C2279151E2s c2279151E2s = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c2279151E2s == null ? 0 : c2279151E2s.hashCode())) * 31;
        C1719880ukR c1719880ukR = this.LIZLLL;
        return iHashCode3 + (c1719880ukR != null ? c1719880ukR.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMFormatStreamTyperConfig(fixedStrategy=");
        sb.append(this.LIZ);
        sb.append(", smoothFixedStrategy=");
        sb.append(this.LIZIZ);
        sb.append(", dynamicStrategy=");
        sb.append(this.LIZJ);
        sb.append(", smoothDynamicStrategy=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2279151E2s LIZ() {
        return this.LIZJ;
    }

    public final C1E2I LIZIZ() {
        return this.LIZ;
    }

    public final C1719880ukR LIZJ() {
        return this.LIZLLL;
    }

    public final C1719890ukS LIZLLL() {
        return this.LIZIZ;
    }

    public C1719870ukQ() {
        this(null, null, null, null);
    }

    public C1719870ukQ(C1E2I c1e2i, C1719890ukS c1719890ukS, C2279151E2s c2279151E2s, C1719880ukR c1719880ukR) {
        this.LIZ = c1e2i;
        this.LIZIZ = c1719890ukS;
        this.LIZJ = c2279151E2s;
        this.LIZLLL = c1719880ukR;
    }
}
