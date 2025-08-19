package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b2F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962120b2F {

    @SerializedName("video_monitor_interval")
    public final float LIZ;

    @SerializedName("video_monitor_duration")
    public final long LIZIZ;

    @SerializedName("sc_launch_duration")
    public final long LIZJ;

    @SerializedName("sc_click_duration")
    public final long LIZLLL;

    @SerializedName("sc_boot_timeout_duration")
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962120b2F) {
            return CheckNpe.checkEqual(((C962120b2F) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SceneConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LJ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C962120b2F() {
        this(0.5f, 5000L, 5000L, 5000L, 30000L);
    }

    public C962120b2F(float f, long j, long j2, long j3, long j4) {
        this.LIZ = f;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = j4;
    }
}
