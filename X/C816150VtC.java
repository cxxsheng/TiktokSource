package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0VtC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816150VtC {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("flow_feed_common_entrance")
    public final C816160VtD LIZIZ;

    @SerializedName("ai_search_feed_common_entrance")
    public final C816160VtD LIZJ;

    public final C816160VtD LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final C816160VtD LIZJ() {
        return this.LIZIZ;
    }

    public C816150VtC() {
        this(false, null, null);
    }

    public C816150VtC(boolean z, C816160VtD c816160VtD, C816160VtD c816160VtD2) {
        this.LIZ = z;
        this.LIZIZ = c816160VtD;
        this.LIZJ = c816160VtD2;
    }
}
