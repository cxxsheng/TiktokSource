package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0gYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174380gYb {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("page_white_list")
    public final List<String> LIZIZ;

    @SerializedName("start_time_ms")
    public final long LIZJ;

    @SerializedName("end_time_ms")
    public final long LIZLLL;

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }
}
