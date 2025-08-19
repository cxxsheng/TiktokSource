package Y;

import X.C536780Kuf;
import X.C536810Kui;
import X.C536930Kuu;
import X.C537020Kv3;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECommerceLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ARunnableS15S2100000_12 implements Runnable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS15S2100000_12 aRunnableS15S2100000_12) throws JSONException {
        C537020Kv3 c537020Kv3 = (C537020Kv3) aRunnableS15S2100000_12.l2;
        String str = aRunnableS15S2100000_12.s0;
        String str2 = aRunnableS15S2100000_12.s1;
        JSONObject jSONObjectLIZ = c537020Kv3.LIZ.LIZ(1, "", "");
        try {
            jSONObjectLIZ.put("file_id", str);
            jSONObjectLIZ.put("url", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.HostUploadMultiFileAbility$6", "lambda$onUploadSuccess$0", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            ECommerceLogUtil.INSTANCE.getClass();
            ECommerceLogUtil.LIZ("HostUploadMultiFileAbility", "postSensitiveData", e);
        }
        c537020Kv3.LIZ.LJIIIIZZ("image", jSONObjectLIZ);
    }

    public static final void run$1(ARunnableS15S2100000_12 aRunnableS15S2100000_12) throws JSONException {
        C536780Kuf c536780Kuf = (C536780Kuf) aRunnableS15S2100000_12.l2;
        String str = aRunnableS15S2100000_12.s0;
        String str2 = aRunnableS15S2100000_12.s1;
        JSONObject jSONObjectLIZIZ = c536780Kuf.LIZ.LIZIZ("", "");
        try {
            jSONObjectLIZIZ.put("file_id", str);
            jSONObjectLIZIZ.put("url", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.LynxUploadFileMethod$3", "lambda$onUploadSuccess$0", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        c536780Kuf.LIZ.b.onSuccess(jSONObjectLIZIZ);
    }

    public static final void run$2(ARunnableS15S2100000_12 aRunnableS15S2100000_12) throws JSONException {
        C536930Kuu c536930Kuu = (C536930Kuu) aRunnableS15S2100000_12.l2;
        String str = aRunnableS15S2100000_12.s0;
        String str2 = aRunnableS15S2100000_12.s1;
        JSONObject jSONObjectLIZ = c536930Kuu.LIZ.LIZ(1, "", "");
        try {
            jSONObjectLIZ.put("file_id", str);
            jSONObjectLIZ.put("url", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.H5UploadFileMethodForBullet$3", "lambda$onUploadSuccess$0", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        c536930Kuu.LIZ.LJFF("image", jSONObjectLIZ);
    }

    public static final void run$3(ARunnableS15S2100000_12 aRunnableS15S2100000_12) throws JSONException {
        C536810Kui c536810Kui = (C536810Kui) aRunnableS15S2100000_12.l2;
        String str = aRunnableS15S2100000_12.s0;
        String str2 = aRunnableS15S2100000_12.s1;
        JSONObject jSONObjectBuildObject = c536810Kui.LIZ.buildObject(1, "", "");
        try {
            jSONObjectBuildObject.put("file_id", str);
            jSONObjectBuildObject.put("url", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.H5UploadFileMethod$3", "lambda$onUploadSuccess$0", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        c536810Kui.LIZ.sendEventToJsBridge("image", jSONObjectBuildObject);
    }

    public ARunnableS15S2100000_12(Object obj, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
    }
}
