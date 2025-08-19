package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0gYT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174300gYT {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("keyword_change_opt_enable")
    public boolean LIZIZ;

    @SerializedName("pre_init_switch_opt_enable")
    public boolean LIZJ;

    @SerializedName("monitor_event_opt_enable")
    public boolean LIZLLL;

    @SerializedName("has_live_monitor_enable")
    public boolean LJ = true;

    public final boolean LIZ() {
        if (this.LIZ && this.LJ) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.LIZ && this.LIZIZ) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.LIZ && this.LIZLLL) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        if (this.LIZ && this.LIZJ) {
            return true;
        }
        return false;
    }
}
