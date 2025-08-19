package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0vF0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738830vF0 {
    public static final /* synthetic */ int LJ = 0;

    @SerializedName("name")
    public String LIZ;

    @SerializedName("action")
    public Integer LIZIZ = 0;

    @SerializedName("role")
    public Integer LIZJ = 0;

    @SerializedName("ref_msg_id")
    public Long LIZLLL = 0L;

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        Integer num = this.LIZJ;
        if (num != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        Integer num = this.LIZIZ;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final void LJ(Integer num) {
        this.LIZIZ = num;
    }

    public final void LJFF(String str) {
        this.LIZ = str;
    }

    public final void LJI(Long l) {
        this.LIZLLL = l;
    }

    public final void LJII(Integer num) {
        this.LIZJ = num;
    }
}
