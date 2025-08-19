package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04C6, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04C6 {

    @SerializedName("snack_bar_name")
    public final String LIZ;

    @SerializedName("snack_bar_text")
    public final String LIZIZ;

    @SerializedName("snack_bar_btn_text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C04C6)) {
            return false;
        }
        C04C6 c04c6 = (C04C6) obj;
        return Intrinsics.areEqual(this.LIZ, c04c6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c04c6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c04c6.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClosePendantSnackBarConfig(snackBarName=");
        sb.append(this.LIZ);
        sb.append(", snackBarText=");
        sb.append(this.LIZIZ);
        sb.append(", snackBarBtnText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C04C6() {
        this(null, null, null);
    }

    public C04C6(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
