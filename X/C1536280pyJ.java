package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0pyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1536280pyJ {

    @SerializedName("enable_bullet_pre_render_govern")
    public boolean LIZ;

    @SerializedName("enable_jsb_release_cache")
    public boolean LIZIZ;

    @SerializedName("pre_render_min_free_memory")
    public long LIZJ = 200;

    @SerializedName("pre_render_max_cache_time")
    public long LIZLLL = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }
}
