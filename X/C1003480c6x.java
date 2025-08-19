package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0c6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003480c6x {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("enable_preload_res")
    public final Boolean LIZIZ;

    @SerializedName("enable_cache_top_banner")
    public final Boolean LIZJ;

    @SerializedName("enable_cache_top_background")
    public final Boolean LIZLLL;

    @SerializedName("enable_reuse_same_uri_image")
    public final Boolean LJ;

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public final Boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final Boolean LJ() {
        return this.LJ;
    }

    public C1003480c6x() {
        this(Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
    }

    public C1003480c6x(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
        this.LIZLLL = bool4;
        this.LJ = bool5;
    }
}
