package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0muN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1418520muN {

    @SerializedName("verify_type")
    public Integer LIZ;

    @SerializedName("scene_code")
    public String LIZIZ;

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZ() {
        Integer num = this.LIZ;
        if (num != null && num.intValue() == 3) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        Integer num = this.LIZ;
        if (num != null && num.intValue() == 5) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        Integer num = this.LIZ;
        if (num != null && num.intValue() == 4) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        Integer num = this.LIZ;
        if (num == null || num.intValue() != 2) {
            Integer num2 = this.LIZ;
            if (num2 != null && num2.intValue() == 3) {
                return true;
            }
            return false;
        }
        return true;
    }
}
