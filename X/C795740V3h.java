package X;

import android.text.TextUtils;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795740V3h {
    public long LIZ;
    public JSONObject LIZIZ = new JSONObject();
    public String LIZJ = "";

    public final void LIZIZ() {
        this.LIZIZ.put("network_duration", System.currentTimeMillis() - this.LIZ);
        if (!TextUtils.isEmpty(this.LIZJ)) {
            this.LIZIZ.put("platform", this.LIZJ);
        }
        C795680V3b.LIZ("account_network_monitor", this.LIZIZ);
    }

    public final void LIZ(String pathName) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        this.LIZ = 0L;
        JSONObject jSONObject = new JSONObject();
        this.LIZIZ = jSONObject;
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, pathName);
        this.LIZ = System.currentTimeMillis();
    }
}
