package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.12Sg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19800312Sg {

    @SerializedName("hint_style")
    public int LIZ;

    @SerializedName("day_max_count")
    public int LIZIZ = 3;

    @SerializedName("totalMaxCount")
    public int LIZJ = 12;

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final boolean LIZ() {
        if ((this.LIZ & 2) == 2) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if ((this.LIZ & 1) == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if ((this.LIZ & 4) == 4) {
            return true;
        }
        return false;
    }
}
