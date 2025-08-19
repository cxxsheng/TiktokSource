package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0iEF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238640iEF {

    @SerializedName("enable_ad_trace_logger")
    public final boolean LIZ;

    @SerializedName("enable_pick_cache_topview")
    public final boolean LIZIZ;

    @SerializedName("splash_task_priority")
    public final int LIZJ;

    @SerializedName("enable_client_extra_opt")
    public final boolean LIZLLL;

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public C1238640iEF() {
        this(true, true, 0, false);
    }

    public C1238640iEF(boolean z, boolean z2, int i, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = z3;
    }
}
