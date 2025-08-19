package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0MPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572080MPb {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("hotspot_comment_resp_info")
    public final List<C572090MPc> LIZJ;

    public final List<C572090MPc> LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C572080MPb() {
        this(null, null, null);
    }

    public C572080MPb(Integer num, String str, List<C572090MPc> list) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = list;
    }
}
