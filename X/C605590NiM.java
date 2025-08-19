package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605590NiM {

    @SerializedName("cart_disable")
    public final Boolean LIZ;

    @SerializedName("click_toast")
    public final String LIZIZ;

    @SerializedName("extra_param")
    public final String LIZJ;

    @SerializedName("is_show")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C605590NiM)) {
            return false;
        }
        C605590NiM c605590NiM = (C605590NiM) obj;
        return Intrinsics.areEqual(this.LIZ, c605590NiM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c605590NiM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c605590NiM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c605590NiM.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CartCtrlDTO(cartDisable=");
        sb.append(this.LIZ);
        sb.append(", clickToast=");
        sb.append(this.LIZIZ);
        sb.append(", extraParam=");
        sb.append(this.LIZJ);
        sb.append(", isShow=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    public C605590NiM() {
        this(null, null, null, null);
    }

    public C605590NiM(Boolean bool, String str, String str2, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = bool2;
    }
}
