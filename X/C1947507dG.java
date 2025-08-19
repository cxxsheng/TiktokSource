package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.07dG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1947507dG {

    @SerializedName("enable_close")
    public final boolean LIZ;

    @SerializedName("enable_save_resolution")
    public final boolean LIZIZ;

    @SerializedName("enable_tips")
    public final boolean LIZJ;

    @SerializedName("show_time")
    public final long LIZLLL;

    @SerializedName("show_time_min")
    public final long LJ;

    @SerializedName("stall_time")
    public final long LJFF;

    @SerializedName("safe_interval")
    public final long LJI;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LJI;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public final long LJFF() {
        return this.LJ;
    }

    public final long LJI() {
        return this.LJFF;
    }

    public C1947507dG() {
        this(false, false, false, 0L, 0L, 0L, 0L);
    }

    public final boolean LJII() {
        if (this.LIZLLL > 0 && this.LJFF > 0 && this.LJI > 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StallTipsConfig(enableClose=");
        sb.append(this.LIZ);
        sb.append(", enableSaveResolution=");
        sb.append(this.LIZIZ);
        sb.append(", enableTips=");
        sb.append(this.LIZJ);
        sb.append(", showTime=");
        sb.append(this.LIZLLL);
        sb.append(", showTimeMin=");
        sb.append(this.LJ);
        sb.append(", stallTime=");
        sb.append(this.LJFF);
        sb.append(", safe_interval=");
        sb.append(this.LJI);
        sb.append(", )");
        return StringBuilderCache.release(sb);
    }

    public C1947507dG(boolean z, boolean z2, boolean z3, long j, long j2, long j3, long j4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = j3;
        this.LJI = j4;
    }
}
