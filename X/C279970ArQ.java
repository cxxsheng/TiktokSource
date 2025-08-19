package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ArQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279970ArQ {

    @SerializedName("max_retry_count")
    public final int LIZ = 3;

    @SerializedName("max_cache_count")
    public final int LIZIZ = 10;
    public JSONObject LIZJ;

    public final JSONObject LIZ() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = this.LIZJ;
        if (jSONObject2 != null) {
            Intrinsics.checkNotNull(jSONObject2);
            return jSONObject2;
        }
        try {
            jSONObject = new JSONObject();
            jSONObject.putOpt("max_retry_count", Integer.valueOf(this.LIZ));
            jSONObject.putOpt("max_cache_count", Integer.valueOf(this.LIZIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.set.con1.WsMessageInterceptConfig", "tj", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        this.LIZJ = jSONObject;
        Intrinsics.checkNotNull(jSONObject);
        return jSONObject;
    }
}
