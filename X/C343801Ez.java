package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C343801Ez {

    @SerializedName("enable_new_logic")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C343801Ez) {
            return CheckNpe.checkEqual(((C343801Ez) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiSendLogSettings$SettingsEntity:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C343801Ez() {
        this(1);
    }

    public C343801Ez(int i) {
        this.LIZ = i;
    }
}
