package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0EQU, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EQU {

    @SerializedName("panel_alert_timeout")
    public int LIZ;

    @SerializedName("panel_task_timeout")
    public int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0EQU) {
            return CheckNpe.checkEqual(((C0EQU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonSubscribeDemotionConfig$Config:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C0EQU() {
        this(300, -1);
    }

    public C0EQU(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
