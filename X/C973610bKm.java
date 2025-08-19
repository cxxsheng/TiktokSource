package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0bKm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973610bKm {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("feed_render_priority_boost")
    public final Boolean LIZIZ;

    @SerializedName("diamond_render_priority_boost")
    public final Boolean LIZJ;

    @SerializedName("enable_force_do_frame")
    public final Boolean LIZLLL;

    @SerializedName("enable_in_state")
    public final Boolean LJ;

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZLLL;
    }

    public final Boolean LIZLLL() {
        return this.LJ;
    }

    public final Boolean LJ() {
        return this.LIZIZ;
    }

    public C973610bKm() {
        this(Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
    }

    public C973610bKm(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
        this.LIZLLL = bool4;
        this.LJ = bool5;
    }
}
