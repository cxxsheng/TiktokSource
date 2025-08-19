package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07ju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1988707ju {

    @SerializedName("mob_switch_open")
    public boolean LIZ;

    @SerializedName("toast_switch_open")
    public boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1988707ju) {
            return CheckNpe.checkEqual(((C1988707ju) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RedPointMobSettingsConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C1988707ju() {
        this(true, false);
    }

    public C1988707ju(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
