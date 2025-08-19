package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bF1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970040bF1 {

    @SerializedName("color_text")
    public final String LIZ;

    @SerializedName("is_clickable")
    public final boolean LIZIZ;

    @SerializedName("text")
    public final String LIZJ;

    @SerializedName("jump_schema")
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970040bF1)) {
            return false;
        }
        C970040bF1 c970040bF1 = (C970040bF1) obj;
        return Intrinsics.areEqual(this.LIZ, c970040bF1.LIZ) && this.LIZIZ == c970040bF1.LIZIZ && Intrinsics.areEqual(this.LIZJ, c970040bF1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c970040bF1.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HighLightTitleInfo(colorText=");
        sb.append(this.LIZ);
        sb.append(", clickAble=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", jumpSchema=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C970040bF1() {
        this(null, false, "", "");
    }

    public C970040bF1(String str, boolean z, String str2, String jumpSchema) {
        Intrinsics.checkNotNullParameter(jumpSchema, "jumpSchema");
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = str2;
        this.LIZLLL = jumpSchema;
    }
}
