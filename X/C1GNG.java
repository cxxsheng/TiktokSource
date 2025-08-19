package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;

/* renamed from: X.1GNG, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GNG {

    @SerializedName(PushMessageHelper.ERROR_MESSAGE)
    public String LIZ = "";

    @SerializedName("initial_preset_data")
    public Map<String, ? extends Object> LIZIZ;

    @SerializedName("globalprops")
    public Map<String, ? extends Object> LIZJ;

    public final void LIZ(String str) {
        this.LIZ = str;
    }

    public final void LIZIZ(Map<String, ? extends Object> map) {
        this.LIZJ = map;
    }

    public final void LIZJ(Map<String, ? extends Object> map) {
        this.LIZIZ = map;
    }

    public C1GNG(C1GSR c1gsr) {
    }
}
