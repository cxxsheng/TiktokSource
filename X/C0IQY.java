package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IQY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IQY {

    @SerializedName("first_show_delay")
    public long LIZ;

    @SerializedName("message_show_rate")
    public float LIZIZ;

    @SerializedName("danmaku_show_rate")
    public float LIZJ;

    @SerializedName("privilege_danmaku_show_rate")
    public float LIZLLL;

    @SerializedName("message_show_rate_slice")
    public float LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Long.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IQY) {
            return CheckNpe.checkEqual(((C0IQY) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LivePSMonitorAlarmThreshold:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LIZIZ;
    }

    public final float LIZJ() {
        return this.LJ;
    }

    public C0IQY() {
        this(PageSessionHandleDelay.DEFAULT, 0.4f, 0.5f, 0.9f, 0.1f);
    }

    public C0IQY(long j, float f, float f2, float f3, float f4) {
        this.LIZ = j;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
    }
}
