package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ERO, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0ERO {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("subscribe_success_panel_limit_count")
    public int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ERO) {
            return CheckNpe.checkEqual(((C0ERO) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonSubscribeOptimizeConfig$Config:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C0ERO() {
        this(false, 0);
    }

    public C0ERO(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
