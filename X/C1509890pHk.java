package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0pHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509890pHk {

    @SerializedName("require_params_key")
    public List<String> LIZ;

    @SerializedName("default_params_key_map")
    public Map<String, String> LIZIZ;

    @SerializedName("default_params_extra")
    public Map<String, String> LIZJ;

    public final Map<String, String> LIZ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZIZ;
    }

    public final void LIZJ(Map<String, String> map) {
        this.LIZJ = map;
    }

    public final void LIZLLL(Map<String, String> map) {
        this.LIZIZ = map;
    }

    public final void LJ(List<String> list) {
        this.LIZ = list;
    }
}
