package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0AjB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274860AjB {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("drag_in")
    public boolean LIZIZ;

    @SerializedName("first_frame")
    public boolean LIZJ;

    @SerializedName("no_detach")
    public boolean LIZLLL;

    @SerializedName("pull_stream_threshold")
    public float LJ = 0.05f;

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZ() {
        if (this.LIZ && this.LIZIZ) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.LIZ && this.LIZIZ && this.LIZJ) {
            return true;
        }
        return false;
    }

    public final float LIZLLL() {
        if (this.LIZ) {
            return this.LJ;
        }
        return -1.0f;
    }
}
