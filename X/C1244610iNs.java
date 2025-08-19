package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iNs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244610iNs {

    @SerializedName("silent_scene_enable")
    public final boolean LIZ;

    @SerializedName("silent_scene_threshold")
    public final long LIZIZ;

    @SerializedName("back2fore_time")
    public final Long LIZJ;

    @SerializedName("multi_process_enable")
    public final boolean LIZLLL;

    @SerializedName("foreground_use_broadcast")
    public final boolean LJ;

    @SerializedName("use_running_app_processes")
    public final boolean LJFF;

    @SerializedName("background_tolerable_duration")
    public final long LJI;

    @SerializedName("strict_background_scene")
    public final C1992307kU LJII;

    @SerializedName("cold_launch_scene")
    public final C1992207kT LJIIIIZZ;

    @SerializedName("hot_launch_scene")
    public final C437801gL LJIIIZ;

    public final Object[] LJIIIIZZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Long.valueOf(this.LJI), this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1244610iNs) {
            return CheckNpe.checkEqual(((C1244610iNs) obj).LJIIIIZZ(), LJIIIIZZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIIZZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SenseConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIIZZ());
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LJI;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final C1992207kT LJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final C437801gL LJI() {
        return this.LJIIIZ;
    }

    public final boolean LJII() {
        return this.LIZLLL;
    }

    public final boolean LJIIIZ() {
        return this.LIZ;
    }

    public final long LJIIJ() {
        return this.LIZIZ;
    }

    public final C1992307kU LJIIJJI() {
        return this.LJII;
    }

    public C1244610iNs() {
        this(false, 600000L, null, false, false, true, 0L, null, null, null);
    }

    public static C1244610iNs LIZ(C1244610iNs c1244610iNs, boolean z) {
        return new C1244610iNs(z, c1244610iNs.LIZIZ, c1244610iNs.LIZJ, c1244610iNs.LIZLLL, c1244610iNs.LJ, c1244610iNs.LJFF, c1244610iNs.LJI, c1244610iNs.LJII, c1244610iNs.LJIIIIZZ, c1244610iNs.LJIIIZ);
    }

    public C1244610iNs(boolean z, long j, Long l, boolean z2, boolean z3, boolean z4, long j2, C1992307kU c1992307kU, C1992207kT c1992207kT, C437801gL c437801gL) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = l;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = j2;
        this.LJII = c1992307kU;
        this.LJIIIIZZ = c1992207kT;
        this.LJIIIZ = c437801gL;
    }
}
