package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ZoN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915080ZoN {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("preload_click_enter_enable")
    public boolean LIZIZ;

    @SerializedName("draw_enter_delay_time")
    public int LIZJ;

    @SerializedName("preload_draw_enter_enable")
    public boolean LIZLLL;

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LIZ() {
        if (this.LIZ && this.LIZIZ) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.LIZ && this.LIZLLL) {
            return true;
        }
        return false;
    }
}
