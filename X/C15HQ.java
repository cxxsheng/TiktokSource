package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15HQ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15HQ {

    @SerializedName("exit_count")
    public final Integer LIZ;

    @SerializedName("exit_days")
    public final Integer LIZIZ;

    @SerializedName("popup_title")
    public final String LIZJ;

    @SerializedName("popup_subtitle")
    public final String LIZLLL;

    @SerializedName("popup_cancel_btn_text")
    public final String LJ;

    @SerializedName("popup_confirm_btn_text")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15HQ)) {
            return false;
        }
        C15HQ c15hq = (C15HQ) obj;
        return Intrinsics.areEqual(this.LIZ, c15hq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c15hq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c15hq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c15hq.LIZLLL) && Intrinsics.areEqual(this.LJ, c15hq.LJ) && Intrinsics.areEqual(this.LJFF, c15hq.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushDialogExitConfig(continuesShowTimes=");
        sb.append(this.LIZ);
        sb.append(", exitDays=");
        sb.append(this.LIZIZ);
        sb.append(", popupTitle=");
        sb.append(this.LIZJ);
        sb.append(", popupSubtitle=");
        sb.append(this.LIZLLL);
        sb.append(", popupCancelText=");
        sb.append(this.LJ);
        sb.append(", popupConfirmTxt=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public C15HQ() {
        this(3, 30, C1740710vI2.LIZJ().getString(R.string.__res_0x7f11487a), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114876), C1740710vI2.LIZJ().getString(R.string.__res_0x7f1146ff), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114701));
    }

    public C15HQ(Integer num, Integer num2, String str, String str2, String str3, String str4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
