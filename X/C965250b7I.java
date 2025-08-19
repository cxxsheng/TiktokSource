package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.Objects;

/* renamed from: X.0b7I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965250b7I {

    @SerializedName("pad_fold_adapt_dux_push_enable")
    public final int LIZ;

    @SerializedName("dux_popover_adapt_break_point")
    public final int LIZIZ;

    @SerializedName("pad_fold_sys_bottom_sheet_dialog")
    public final int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C965250b7I) {
            return CheckNpe.checkEqual(((C965250b7I) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LargeScreenDuxConfig:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C965250b7I() {
        this(1, 1, 1);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
    }

    public C965250b7I(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
