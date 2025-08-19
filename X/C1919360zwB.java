package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919360zwB {

    @SerializedName("resolution_tips_every_time_limit_count")
    public final int LIZ;

    @SerializedName("resolution_tips_all_app_time_limit_count")
    public final int LIZIZ;

    @SerializedName("enable_auto_resolution")
    public final boolean LIZJ;

    @SerializedName("performance_event_time_trigger")
    public final int LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919360zwB) {
            return CheckNpe.checkEqual(((C1919360zwB) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResolutionSwitchConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C1919360zwB() {
        this(1, 3, true, 15);
    }

    public C1919360zwB(int i, int i2, boolean z, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = i3;
    }
}
