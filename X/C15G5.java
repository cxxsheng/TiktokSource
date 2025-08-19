package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.15G5, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15G5 {

    @SerializedName("enable")
    public boolean LIZ = true;

    @SerializedName("channel")
    public String LIZIZ;

    @SerializedName("channel_timing")
    public String LIZJ;

    @SerializedName("extra_params")
    public Map<String, ? extends Object> LIZLLL;

    @SerializedName("context_filter")
    public C15G7 LJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final C15G7 LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final JSONObject LJ() {
        Map<String, ? extends Object> map = this.LIZLLL;
        if (map != null) {
            return new JSONObject(map);
        }
        return new JSONObject();
    }
}
