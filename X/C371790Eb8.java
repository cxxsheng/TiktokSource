package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Eb8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C371790Eb8 {

    @SerializedName("status_code")
    public Integer LIZ = -1;

    @SerializedName("status_msg")
    public String LIZIZ = "";

    @SerializedName("has_more")
    public boolean LIZJ;

    @SerializedName("max_cursor")
    public long LIZLLL;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        Integer num = this.LIZ;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }
}
