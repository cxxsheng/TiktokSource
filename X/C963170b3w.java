package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.streak.fake.config.ConsecutiveChatFakeControl;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.0b3w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963170b3w {

    @SerializedName("fake_consistency_report_ratio")
    public final float LIZ;

    @SerializedName("fake_server_control_request_interval_s")
    public final long LIZIZ;

    @SerializedName("fake_delay_ms_min")
    public final long LIZJ;

    @SerializedName("fake_delay_ms_max")
    public final long LIZLLL;

    @SerializedName("fake_enable_compensate")
    public final boolean LJ;

    @SerializedName("fake_compensate_delay_ms")
    public final long LJFF;

    @SerializedName("fake_coverage_report_delay_ms")
    public final long LJI;

    @SerializedName("fake_data_usable_expire_s")
    public final long LJII;

    public C963170b3w() {
        this(0.0f, 0L, 0L, 0L, false, 0L, 0L, 0L, 255, null);
    }

    public final Object[] LJIIIIZZ() {
        return new Object[]{Float.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI), Long.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C963170b3w) {
            return CheckNpe.checkEqual(((C963170b3w) obj).LJIIIIZZ(), LJIIIIZZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIIZZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConsecutiveChatFakeParams$FakeParams:%s,%s,%s,%s,%s,%s,%s,%s", LJIIIIZZ());
    }

    public final long LIZ() {
        return this.LJFF;
    }

    public final float LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LJI;
    }

    public final long LIZLLL() {
        return this.LJII;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public final long LJFF() {
        return this.LIZJ;
    }

    public final boolean LJI() {
        return this.LJ;
    }

    public final long LJII() {
        return this.LIZIZ;
    }

    public C963170b3w(float f, long j, long j2, long j3, boolean z, long j4, long j5, long j6) {
        this.LIZ = f;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = z;
        this.LJFF = j4;
        this.LJI = j5;
        this.LJII = j6;
    }

    public C963170b3w(float f, long j, long j2, long j3, boolean z, long j4, long j5, long j6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.1f : f, (i & 2) != 0 ? 600L : j, (i & 4) != 0 ? 20000L : j2, (i & 8) != 0 ? 30000L : j3, (i & 16) != 0 ? true : z, (i & 32) != 0 ? ImSdkSlowDbOpCostLimitSettings.DEFAULT : j4, (i & 64) != 0 ? 33000L : j5, (i & 128) != 0 ? (((C792960Uwt) ConsecutiveChatFakeControl.LIZIZ.getValue()).LIZ() + 3) * 86400 : j6);
    }
}
