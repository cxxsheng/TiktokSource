package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Emq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379050Emq {

    @SerializedName("max_row_count_configs")
    public final JsonObject LJI;

    @SerializedName("report_interval")
    public final long LIZ = 600;

    @SerializedName("report_row_count")
    public final int LIZIZ = 50;

    @SerializedName("network_retry_times")
    public final int LIZJ = 2;

    @SerializedName("row_op_retry_times")
    public final int LIZLLL = 1;

    @SerializedName("overwrite_op_retry_times")
    public final int LJ = 3;

    @SerializedName("local_modification_cold_interval")
    public final long LJFF = 60;

    @SerializedName("table_check_after_sync_time_interval")
    public final long LJII = 60;

    @SerializedName("table_check_task_interval_seconds")
    public final int LJIIIIZZ = 86400;

    @SerializedName("table_check_max_row_count")
    public final int LJIIIZ = 15000;

    @SerializedName("table_check_expire_time_interval")
    public final int LJIIJ = 259200;

    public final long LIZ() {
        return this.LJFF;
    }

    public final JsonObject LIZIZ() {
        return this.LJI;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final long LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final long LJII() {
        return this.LJII;
    }

    public final int LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final int LJIIIZ() {
        return this.LJIIIZ;
    }

    public final int LJIIJ() {
        return this.LJIIIIZZ;
    }
}
