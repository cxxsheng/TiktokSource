package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919530zwS {

    @SerializedName("confirm_dialog_per_month")
    public final int LIZ;

    @SerializedName("confirm_tips_per_day")
    public final int LIZIZ;

    @SerializedName("convert_page_stay_time")
    public final long LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919530zwS) {
            return CheckNpe.checkEqual(((C1919530zwS) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedConvertOrderCenterSettings$Mode:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C1919530zwS() {
        this(1, 2, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public C1919530zwS(int i, int i2, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
    }
}
