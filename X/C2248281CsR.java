package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1CsR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248281CsR {

    @SerializedName("cold_launch_unread")
    public final Boolean LIZ;

    @SerializedName("unread_time_mob")
    public final Boolean LIZIZ;

    @SerializedName("unread_time_mob_2")
    public final Boolean LIZJ;

    @SerializedName("classify_im_unread_reporter")
    public final Boolean LIZLLL;

    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZIZ;
    }

    public final Boolean LIZLLL() {
        return this.LIZJ;
    }

    public C2248281CsR() {
        this(Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);
    }

    public C2248281CsR(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
        this.LIZLLL = bool4;
    }
}
