package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.19gV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21644419gV {

    @SerializedName("profile_info_preload_enable")
    public Boolean LIZ;

    @SerializedName("profile_info_preload_delay")
    public Long LIZIZ;

    @SerializedName("verify_info_preload_enable")
    public Boolean LIZJ;

    @SerializedName("verify_info_preload_delay")
    public Long LIZLLL;

    @SerializedName("render_wait_threshold")
    public Long LJ;

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LIZLLL;
    }

    public final Boolean LIZLLL() {
        return this.LIZJ;
    }

    public C21644419gV() {
        Boolean bool = Boolean.TRUE;
        this.LIZ = bool;
        this.LIZIZ = 1000L;
        this.LIZJ = bool;
        this.LIZLLL = 1000L;
        this.LJ = 500L;
    }
}
