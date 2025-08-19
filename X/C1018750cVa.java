package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018750cVa {

    @SerializedName("defaultAction")
    public final C2009607nH LIZ;

    @SerializedName("foodBigImage")
    public final C1HO0 LIZIZ;

    @SerializedName("previewImageDetailPage")
    public final C1HO1 LIZJ;

    @SerializedName("videoAction")
    public final C449201iB LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1018750cVa)) {
            return false;
        }
        C1018750cVa c1018750cVa = (C1018750cVa) obj;
        return Intrinsics.areEqual(this.LIZ, c1018750cVa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1018750cVa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1018750cVa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1018750cVa.LIZLLL);
    }

    public final int hashCode() {
        C2009607nH c2009607nH = this.LIZ;
        int iHashCode = (c2009607nH == null ? 0 : c2009607nH.hashCode()) * 31;
        C1HO0 c1ho0 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1ho0 == null ? 0 : c1ho0.hashCode())) * 31;
        C1HO1 c1ho1 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1ho1 == null ? 0 : c1ho1.hashCode())) * 31;
        C449201iB c449201iB = this.LIZLLL;
        return iHashCode3 + (c449201iB != null ? c449201iB.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionCommonParams(defaultAction=");
        sb.append(this.LIZ);
        sb.append(", foodBigImageAction=");
        sb.append(this.LIZIZ);
        sb.append(", previewImageDetailPageAction=");
        sb.append(this.LIZJ);
        sb.append(", videoAction=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2009607nH LIZ() {
        return this.LIZ;
    }

    public final C1HO0 LIZIZ() {
        return this.LIZIZ;
    }

    public final C1HO1 LIZJ() {
        return this.LIZJ;
    }

    public final C449201iB LIZLLL() {
        return this.LIZLLL;
    }

    public C1018750cVa() {
        this(null, null, null, null);
    }

    public C1018750cVa(C2009607nH c2009607nH, C1HO0 c1ho0, C1HO1 c1ho1, C449201iB c449201iB) {
        this.LIZ = c2009607nH;
        this.LIZIZ = c1ho0;
        this.LIZJ = c1ho1;
        this.LIZLLL = c449201iB;
    }
}
