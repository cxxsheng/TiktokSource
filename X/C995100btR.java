package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0btR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995100btR extends C995320btn {

    @SerializedName("show")
    public final boolean LIZIZ;

    @SerializedName("style")
    public final String LIZJ;

    @SerializedName("exposure_type")
    public final Integer LIZLLL;

    @SerializedName("nearby_dialog_open_session_id")
    public final String LJ;

    @SerializedName("intercept_action")
    public final boolean LJFF;

    @SerializedName("is_from_modal_dismiss")
    public final boolean LJI;

    @SerializedName("inner_id_str")
    public final String LJII;

    @SerializedName("inner_resource_task_name")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C995100btR)) {
            return false;
        }
        C995100btR c995100btR = (C995100btR) obj;
        return this.LIZIZ == c995100btR.LIZIZ && Intrinsics.areEqual(this.LIZJ, c995100btR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c995100btR.LIZLLL) && Intrinsics.areEqual(this.LJ, c995100btR.LJ) && this.LJFF == c995100btR.LJFF && this.LJI == c995100btR.LJI && Intrinsics.areEqual(this.LJII, c995100btR.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c995100btR.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = (this.LIZIZ ? 1231 : 1237) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str3 = this.LJII;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowSuccessModel(show=");
        sb.append(this.LIZIZ);
        sb.append(", style=");
        sb.append(this.LIZJ);
        sb.append(", exposureType=");
        sb.append(this.LIZLLL);
        sb.append(", sessionId=");
        sb.append(this.LJ);
        sb.append(", interceptAction=");
        sb.append(this.LJFF);
        sb.append(", isFromModalDismiss=");
        sb.append(this.LJI);
        sb.append(", innerIdStr=");
        sb.append(this.LJII);
        sb.append(", innerResourceTaskName=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LJI;
    }

    public C995100btR() {
        this(false, null, null, null, false, false, null, null);
    }

    public C995100btR(boolean z, String str, Integer num, String str2, boolean z2, boolean z3, String str3, String str4) {
        super(str2);
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = num;
        this.LJ = str2;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
    }
}
