package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Np5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609760Np5 {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("color")
    public final String LIZIZ;

    @SerializedName("margin_left")
    public final int LIZJ;

    @SerializedName("margin_right")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C609760Np5)) {
            return false;
        }
        C609760Np5 c609760Np5 = (C609760Np5) obj;
        return Intrinsics.areEqual(this.LIZ, c609760Np5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c609760Np5.LIZIZ) && this.LIZJ == c609760Np5.LIZJ && this.LIZLLL == c609760Np5.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowCustomLabelDTO(text=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(", marginLeft=");
        sb.append(this.LIZJ);
        sb.append(", marginRight=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C609760Np5() {
        this(null, null, 0, 0);
    }

    public C609760Np5(String str, String str2, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
