package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aMX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936260aMX {

    @SerializedName("time")
    public final String LIZ;

    @SerializedName("stall_ui_serious_rate")
    public final float LIZIZ;

    @SerializedName("stall_ui_moderate_rate")
    public final float LIZJ;

    @SerializedName("stall_ui_slight_rate")
    public final float LIZLLL;

    @SerializedName("fps")
    public final float LJ;

    @SerializedName("stall_video_rate")
    public final float LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C936260aMX) {
            return CheckNpe.checkEqual(((C936260aMX) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PerformanceLog:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final float LIZ() {
        return this.LJ;
    }

    public final float LIZJ() {
        return this.LIZJ;
    }

    public final float LIZLLL() {
        return this.LIZIZ;
    }

    public final float LJ() {
        return this.LIZLLL;
    }

    public final float LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public C936260aMX(String time, float f, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(time, "time");
        this.LIZ = time;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
        this.LJFF = f5;
    }
}
