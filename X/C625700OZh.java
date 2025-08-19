package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OZh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C625700OZh {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("with")
    public int LIZIZ = -1;

    @SerializedName("height")
    public int LIZJ = -1;

    @SerializedName("defaultbBitRate")
    public int LIZLLL = -1;

    @SerializedName("minBitRate")
    public int LJ = -1;

    @SerializedName("maxBitRate")
    public int LJFF = -1;

    @SerializedName("fps")
    public int LJI = -1;

    @SerializedName("vCode")
    public String LJII = "";

    @SerializedName("useHardware")
    public boolean LJIIIIZZ = true;

    @SerializedName("captureFps")
    public int LJIIIZ = -1;

    public final String LIZ() throws JSONException {
        if (!this.LIZ) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            int i = this.LIZIZ;
            if (i > 0) {
                jSONObject2.put("width", i);
            }
            int i2 = this.LIZJ;
            if (i2 > 0) {
                jSONObject2.put("height", i2);
            }
            int i3 = this.LIZLLL;
            if (i3 > 0) {
                jSONObject2.put("defaultBitrate", i3);
            }
            int i4 = this.LJ;
            if (i4 > 0) {
                jSONObject2.put("minBitrate", i4);
            }
            int i5 = this.LJFF;
            if (i5 > 0) {
                jSONObject2.put("maxBitrate", i5);
            }
            int i6 = this.LJI;
            if (i6 > 0) {
                jSONObject2.put("fps", i6);
            }
            if (!TextUtils.isEmpty(this.LJII)) {
                jSONObject2.put("vCodec", this.LJII);
            }
            jSONObject2.put("useHardware", this.LJIIIIZZ);
            jSONObject.put("PushBase", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            int i7 = this.LJIIIZ;
            if (i7 > 0) {
                jSONObject4.put("videoCaptureFps", i7);
            }
            jSONObject3.put("videoCapture", jSONObject4);
            jSONObject.put("CaptureBase", jSONObject3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.con1.liv378", "gjstr2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
