package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0zVj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902960zVj {

    @SerializedName("page_exit_preload_delay_time")
    public final long LIZIZ;

    @SerializedName("preload_infos")
    public final List<C1902950zVi> LJ;

    @SerializedName("app_start_preload_delay_time")
    public final long LIZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("enable_app_start_preload")
    public final int LIZJ = 1;

    @SerializedName("enable_page_exit_preload")
    public final int LIZLLL = 1;

    public final long LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final List<C1902950zVi> LIZLLL() {
        return this.LJ;
    }

    public final long LJ() {
        return this.LIZIZ;
    }
}
