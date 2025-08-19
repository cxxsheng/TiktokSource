package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ujt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784900Ujt {

    @SerializedName("switch")
    public final boolean LIZ;

    @SerializedName("icon_animation_duration")
    public final int LIZIZ;

    @SerializedName("pre_wait_cp_callback_duration")
    public final int LIZJ;

    @SerializedName("remain_time_with_no_operation")
    public final int LIZLLL;

    @SerializedName("icon_types")
    public final C784890Ujs LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C784900Ujt) {
            return CheckNpe.checkEqual(((C784900Ujt) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatBallConfig:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final C784890Ujs LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public C784900Ujt() {
        this(false, 3, 3, 900, new C784890Ujs(new C784880Ujr(1, 20, 900), new C784880Ujr(1, 20, 900)));
    }

    public C784900Ujt(boolean z, int i, int i2, int i3, C784890Ujs iconType) {
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = iconType;
    }
}
