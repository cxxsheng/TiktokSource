package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617870O5e {

    @SerializedName("problem")
    public final String LIZ;

    @SerializedName("show_case_image")
    public final C617880O5f LIZIZ;

    @SerializedName("problem_model")
    public final String LIZJ;

    @SerializedName("suggest")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C617870O5e)) {
            return false;
        }
        C617870O5e c617870O5e = (C617870O5e) obj;
        return Intrinsics.areEqual(this.LIZ, c617870O5e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c617870O5e.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c617870O5e.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c617870O5e.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C617880O5f c617880O5f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c617880O5f == null ? 0 : c617880O5f.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EvaluateProblem(problem=");
        sb.append(this.LIZ);
        sb.append(", showCaseImage=");
        sb.append(this.LIZIZ);
        sb.append(", problemModel=");
        sb.append(this.LIZJ);
        sb.append(", suggest=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final C617880O5f LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C617870O5e() {
        this(null, null, null, null);
    }

    public C617870O5e(String str, C617880O5f c617880O5f, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = c617880O5f;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
