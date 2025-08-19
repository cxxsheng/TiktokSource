package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0YfB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883900YfB {

    @SerializedName("pull_refresh_preload")
    public final boolean LIZ;

    @SerializedName("forecast_preload")
    public final int LIZIZ;

    @SerializedName("load_more_preload")
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C883900YfB) {
            return CheckNpe.checkEqual(((C883900YfB) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DynamicComponentPreloadConfig:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C883900YfB() {
        this(false, 0, false);
    }

    public final boolean LJ() {
        if (this.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        if (this.LIZIZ == 2) {
            return true;
        }
        return false;
    }

    public C883900YfB(boolean z, int i, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
    }
}
