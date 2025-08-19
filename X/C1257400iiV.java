package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0iiV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1257400iiV {

    @SerializedName("enable_report")
    public final boolean LIZ;

    @SerializedName("use_custom_applog_events")
    public final boolean LJ;

    @SerializedName("cover_static_enable")
    public final boolean LIZIZ = true;

    @SerializedName("cover_static_exe_interval")
    public final long LIZJ = 2000;

    @SerializedName("cover_static_report_interval")
    public final long LIZLLL = 30;

    @SerializedName("custom_applog_events")
    public final String LJFF = "";

    @SerializedName("max_applog_event_cache_num")
    public final int LJI = 100;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJI;
    }
}
