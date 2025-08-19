package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

/* renamed from: X.0bqp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993480bqp {

    @SerializedName("schema")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZIZ;

    @SerializedName("eventName")
    public String LIZJ;

    @SerializedName("eventParams")
    public Map<String, String> LIZLLL;

    @SerializedName("arguments")
    public Map<String, String> LJ;

    @SerializedName("targetScene")
    public List<String> LJFF;

    @SerializedName("delay")
    public Long LJI;

    public final Map<String, String> LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Long LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final Map<String, String> LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final List<String> LJI() {
        return this.LJFF;
    }

    public final void LJII(String str) {
        this.LIZJ = str;
    }
}
