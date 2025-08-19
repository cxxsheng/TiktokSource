package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0AtI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281130AtI {
    public JSONObject LIZ;

    @SerializedName("download_trigger_type")
    public int LIZIZ = 2;

    public final JSONObject LIZ() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = this.LIZ;
        if (jSONObject2 != null) {
            Intrinsics.checkNotNull(jSONObject2);
            return jSONObject2;
        }
        try {
            jSONObject = new JSONObject();
            jSONObject.putOpt("download_trigger_type", Integer.valueOf(this.LIZIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.set.con1.ord22", "tj", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        this.LIZ = jSONObject;
        Intrinsics.checkNotNull(jSONObject);
        return jSONObject;
    }
}
