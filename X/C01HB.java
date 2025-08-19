package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01HB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01HB {

    @SerializedName("video_duration_from")
    public final long LIZ;

    @SerializedName("video_duration_to")
    public final long LIZIZ;

    @SerializedName("remain_to_stop")
    public final long LIZJ;

    @SerializedName("remain_to_start")
    public final long LIZLLL;

    @SerializedName("preload_safe_pos_offset")
    public final long LJ;

    @SerializedName("cache_duration")
    public final int LJFF;

    @SerializedName("net_speed_factor")
    public final float LJI;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Integer.valueOf(this.LJFF), Float.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01HB) {
            return CheckNpe.checkEqual(((C01HB) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BufferThreshold:%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LJFF;
    }

    public final float LIZIZ() {
        return this.LJI;
    }

    public final long LIZLLL() {
        return this.LJ;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public final long LJFF() {
        return this.LIZJ;
    }

    public C01HB() {
        this(0L, 0L, ImSdkSlowDbOpCostLimitSettings.DEFAULT, 15000L, 0L, 15, 3.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(long r12) {
        /*
            r11 = this;
            long r1 = r11.LIZ
            r9 = 0
            int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            r8 = 0
            if (r0 > 0) goto L39
            long r5 = r11.LIZIZ
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 >= 0) goto L39
            long r3 = r11.LIZLLL
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 >= 0) goto L39
            r7 = 1
        L16:
            long r5 = r11.LIZJ
            int r0 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r0 <= 0) goto L37
            long r3 = r11.LIZLLL
            int r0 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r0 <= 0) goto L37
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 > 0) goto L37
            r0 = 1
        L27:
            if (r7 == 0) goto L36
            if (r0 == 0) goto L36
            int r0 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r0 > 0) goto L36
            long r1 = r11.LIZIZ
            int r0 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r0 >= 0) goto L36
            r8 = 1
        L36:
            return r8
        L37:
            r0 = 0
            goto L27
        L39:
            r7 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C01HB.LJI(long):boolean");
    }

    public C01HB(long j, long j2, long j3, long j4, long j5, int i, float f) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = j5;
        this.LJFF = i;
        this.LJI = f;
    }
}
