package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JkP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504940JkP {

    @SerializedName("status")
    public boolean LIZ;

    @SerializedName("trigger_time")
    public long LIZIZ;

    @SerializedName("terminate_time")
    public long LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C504940JkP) {
            return CheckNpe.checkEqual(((C504940JkP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelationProgress$IndicatorStatusConfig:%s,%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public C504940JkP() {
        this(false, 0L, 0L, "");
    }

    public C504940JkP(boolean z, long j, long j2, String extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = extra;
    }
}
