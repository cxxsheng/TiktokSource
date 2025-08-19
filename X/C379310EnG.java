package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0EnG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379310EnG {

    @SerializedName("disable_report")
    public final int LIZ;

    @SerializedName("sync_loop_delay")
    public final long LIZIZ;

    @SerializedName("check_resp_uid")
    public final boolean LIZJ = true;

    @SerializedName("fix_full_sync_empty")
    public final boolean LIZLLL = true;

    @SerializedName("fix_friend_recreate_sql")
    public final boolean LJ = true;

    @SerializedName("load_memory_at_read")
    public final boolean LJFF = true;

    @SerializedName("memory_load_interval")
    public final long LJI = 60000;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public final long LJFF() {
        return this.LJI;
    }

    public final long LJI() {
        return this.LIZIZ;
    }
}
