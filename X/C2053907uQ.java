package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07uQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2053907uQ {
    public static final C2053907uQ LIZJ = new C2053907uQ(false, ImSdkSlowDbOpCostLimitSettings.DEFAULT);

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("max_wait_time_mills")
    public long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2053907uQ) {
            return CheckNpe.checkEqual(((C2053907uQ) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DeeplinkFinishOptimizeConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C2053907uQ() {
        this(false, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public C2053907uQ(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
