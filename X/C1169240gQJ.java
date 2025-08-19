package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import org.json.JSONObject;

/* renamed from: X.0gQJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169240gQJ {

    @SerializedName("performance")
    public C1169230gQI LIZ = new C1169230gQI();

    @SerializedName("baseExtraInfo")
    public C1169280gQN LIZIZ = new C1169280gQN();

    public final C1169230gQI LIZIZ() {
        return this.LIZ;
    }

    public final JSONObject LIZ() {
        Long lLIZ;
        int i;
        C1169280gQN c1169280gQN = this.LIZIZ;
        Long lLIZIZ = this.LIZ.LIZIZ();
        if ((lLIZIZ != null && lLIZIZ.longValue() > 0) || ((lLIZ = this.LIZ.LIZ()) != null && lLIZ.longValue() > 0)) {
            i = 1;
        } else {
            i = 0;
        }
        c1169280gQN.LIZ(i);
        return FormatExtensionKtKt.toJSONObject(this);
    }
}
