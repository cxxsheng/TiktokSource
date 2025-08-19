package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339410DCe {

    @SerializedName("button_type")
    public final Integer LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("order_url")
    public final String LIZJ;

    @SerializedName("icon")
    public final ECUrlModel LIZLLL;

    @SerializedName("text_ui")
    public final C338980DAn LJ;

    @SerializedName("button_status")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C339410DCe)) {
            return false;
        }
        C339410DCe c339410DCe = (C339410DCe) obj;
        return Intrinsics.areEqual(this.LIZ, c339410DCe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c339410DCe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c339410DCe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c339410DCe.LIZLLL) && Intrinsics.areEqual(this.LJ, c339410DCe.LJ) && Intrinsics.areEqual(this.LJFF, c339410DCe.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        C338980DAn c338980DAn = this.LJ;
        int iHashCode5 = (iHashCode4 + (c338980DAn == null ? 0 : c338980DAn.hashCode())) * 31;
        Integer num2 = this.LJFF;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuyButton(buttonType=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", orderURL=");
        sb.append(this.LIZJ);
        sb.append(", icon=");
        sb.append(this.LIZLLL);
        sb.append(", textUI=");
        sb.append(this.LJ);
        sb.append(", buttonStatus=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJFF;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final ECUrlModel LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final C338980DAn LJ() {
        return this.LJ;
    }

    public C339410DCe() {
        this(null, null, null, null, null, null);
    }

    public C339410DCe(Integer num, String str, String str2, ECUrlModel eCUrlModel, C338980DAn c338980DAn, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = eCUrlModel;
        this.LJ = c338980DAn;
        this.LJFF = num2;
    }
}
