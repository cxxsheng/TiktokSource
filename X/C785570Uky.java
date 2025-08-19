package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Uky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785570Uky {

    @SerializedName("max")
    public final long LIZ;

    @SerializedName("min")
    public final long LIZIZ;

    @SerializedName("default")
    public final long LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C785570Uky) {
            return CheckNpe.checkEqual(((C785570Uky) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveGameImDelayConfig:%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C785570Uky() {
        this(ImSdkSlowDbOpCostLimitSettings.DEFAULT, 1000L, 7000L);
    }

    public C785570Uky(long j, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
    }
}
