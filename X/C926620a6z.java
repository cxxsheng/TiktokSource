package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0a6z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926620a6z {

    @SerializedName("enable_freq_visitor_feed_emptycell_countdown")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C926620a6z) {
            return CheckNpe.checkEqual(((C926620a6z) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeSideBarEnableConfigSetting$EnableConfig:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C926620a6z() {
        this(true);
    }

    public C926620a6z(boolean z) {
        this.LIZ = z;
    }
}
