package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775830UOs {

    @SerializedName("combine_visit_times")
    public final int LIZ;

    @SerializedName("card_exposures_count")
    public final int LIZIZ;

    @SerializedName("card_no_click_count")
    public final int LIZJ;

    @SerializedName("card_no_display_days")
    public final int LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775830UOs) {
            return CheckNpe.checkEqual(((C775830UOs) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HotspotWidgetCombineGuideFrequencyConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C775830UOs() {
        this(3, 3, 2, 7);
    }

    public C775830UOs(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
