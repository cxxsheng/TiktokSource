package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ZhT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910800ZhT {

    @SerializedName("predict_enable")
    public boolean LIZ;

    @SerializedName("report_enable")
    public boolean LIZJ;

    @SerializedName("applog_run_event_enable")
    public boolean LJFF;

    @SerializedName("show_toast_enable")
    public boolean LJI;

    @SerializedName("predict_mode")
    public int LIZIZ = 1;

    @SerializedName("report_threshold")
    public float LIZLLL = 0.01f;

    @SerializedName("predict_interval")
    public float LJ = 5.0f;

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LJI;
    }
}
