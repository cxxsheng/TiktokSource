package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ye8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869730ye8 {

    @SerializedName("enable_tempo2_preload_reuse_logic_opt")
    public int LIZ = 1;

    @SerializedName("enable_tempo2_preload_async_opt")
    public int LIZIZ = 1;

    @SerializedName("enable_queue_load_opt")
    public int LIZJ = 1;

    public final boolean LIZ() {
        if (this.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.LIZJ == 1) {
            return true;
        }
        return false;
    }
}
