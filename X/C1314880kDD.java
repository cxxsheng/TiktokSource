package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kDD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314880kDD {

    @SerializedName("record_interval")
    public final int LIZ;

    @SerializedName("server_time")
    public final boolean LIZIZ;

    @SerializedName("debug_mode")
    public final boolean LIZJ;

    @SerializedName("force_GMT8")
    public final boolean LIZLLL;

    @SerializedName("monitor_enable")
    public final boolean LJ;

    @SerializedName("max_record_interval")
    public final int LJFF;

    @SerializedName("white_activity_list")
    public final List<String> LJI;

    @SerializedName("restart_lock")
    public final boolean LJII;

    @SerializedName("sync_close")
    public final boolean LJIIIIZZ;

    @SerializedName("recheck_close")
    public final boolean LJIIIZ;

    @SerializedName("upload_immediate")
    public final boolean LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1314880kDD)) {
            return false;
        }
        C1314880kDD c1314880kDD = (C1314880kDD) obj;
        return this.LIZ == c1314880kDD.LIZ && this.LIZIZ == c1314880kDD.LIZIZ && this.LIZJ == c1314880kDD.LIZJ && this.LIZLLL == c1314880kDD.LIZLLL && this.LJ == c1314880kDD.LJ && this.LJFF == c1314880kDD.LJFF && Intrinsics.areEqual(this.LJI, c1314880kDD.LJI) && this.LJII == c1314880kDD.LJII && this.LJIIIIZZ == c1314880kDD.LJIIIIZZ && this.LJIIIZ == c1314880kDD.LJIIIZ && this.LJIIJ == c1314880kDD.LJIIJ;
    }

    public final int hashCode() {
        int i = ((((((((((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31;
        List<String> list = this.LJI;
        return ((((((((i + (list == null ? 0 : list.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "TeenOnlyTimeLockConfig(interval=" + this.LIZ + ", useServerTime=" + this.LIZIZ + ", debugMode=" + this.LIZJ + ", forceGMT8=" + this.LIZLLL + ", monitorEnable=" + this.LJ + ", maxRecordInterval=" + this.LJFF + ", activityList=" + this.LJI + ", restartLock=" + this.LJII + ", syncClose=" + this.LJIIIIZZ + ", reCheckClose=" + this.LJIIIZ + ", uploadImmediate=" + this.LJIIJ + ')';
    }

    public final List<String> LIZ() {
        return this.LJI;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final boolean LJI() {
        return this.LJIIIZ;
    }

    public final boolean LJII() {
        return this.LJII;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIIZ() {
        return this.LJIIJ;
    }

    public final boolean LJIIJ() {
        return this.LIZIZ;
    }

    public C1314880kDD() {
        this(30, true, false, false, true, 120, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"TeenTimeLockActivity", "PermissionActivity", "PluginDialogBlankActivity", "SDKWebActivity", "FaceLiveSDKActivity"}), true, true, false, true);
    }

    public C1314880kDD(int i, boolean z, boolean z2, boolean z3, boolean z4, int i2, List<String> list, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = i2;
        this.LJI = list;
        this.LJII = z5;
        this.LJIIIIZZ = z6;
        this.LJIIIZ = z7;
        this.LJIIJ = z8;
    }
}
