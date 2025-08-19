package X;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.12Mi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19784912Mi {

    @SerializedName("byte_link_enable")
    public boolean LIZ;

    @SerializedName("api_timeout_ms")
    public long LIZIZ = 5000;

    @SerializedName("path_config_map")
    public Map<String, C19785012Mj> LIZJ = new LinkedHashMap();

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, C19785012Mj> LIZIZ() {
        return this.LIZJ;
    }
}
