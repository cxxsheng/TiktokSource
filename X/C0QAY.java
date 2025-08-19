package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0QAY, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QAY {

    @SerializedName("enable")
    public Boolean LIZ;

    @SerializedName("public_screen_priority_adjust")
    public Boolean LIZIZ;

    @SerializedName("link_mic_initV2_enable")
    public Boolean LIZJ;

    @SerializedName("p0_load_delay_time")
    public Long LIZLLL;

    @SerializedName("pOther_load_delay_time")
    public Long LJ;

    @SerializedName("api_to_pb")
    public Boolean LJFF;

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final Long LIZIZ() {
        return this.LJ;
    }

    public C0QAY() {
        Boolean bool = Boolean.FALSE;
        this.LIZ = bool;
        this.LIZIZ = bool;
        this.LIZJ = bool;
        this.LIZLLL = 300L;
        this.LJ = 500L;
        this.LJFF = bool;
    }
}
