package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0yTL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863040yTL {

    @SerializedName("hint_type")
    public final Integer LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZIZ;

    @SerializedName("highlight_content")
    public final String LIZJ;

    @SerializedName("end_time")
    public final Long LIZLLL;

    @SerializedName("invisible_users")
    public final List<String> LJ;

    @SerializedName("invisible_roles")
    public final List<Integer> LJFF;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public final List<Integer> LJ() {
        return this.LJFF;
    }

    public final List<String> LJFF() {
        return this.LJ;
    }
}
