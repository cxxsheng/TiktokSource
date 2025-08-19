package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0MDA, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MDA {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("lazy_request_params")
    public final boolean LIZIZ;

    @SerializedName("enable_async_mob")
    public final boolean LIZJ;

    @SerializedName("enable_prerender_text")
    public final boolean LIZLLL;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C0MDA() {
        this(false, false, false, false);
    }

    public C0MDA(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
