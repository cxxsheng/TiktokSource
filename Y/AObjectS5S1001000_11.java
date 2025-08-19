package Y;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AObjectS5S1001000_11 implements Function1 {
    public final int $t;
    public int i1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS5S1001000_11 aObjectS5S1001000_11, Object obj) throws JSONException {
        int i = aObjectS5S1001000_11.i1;
        String str = aObjectS5S1001000_11.s0;
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("status", i + 10000);
            jSONObject.put("errorDesc", str);
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Object invoke$0(AObjectS5S1001000_11 aObjectS5S1001000_11, Object obj) throws JSONException {
        int i = aObjectS5S1001000_11.i1;
        String str = aObjectS5S1001000_11.s0;
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("errorCode", i);
            jSONObject.put("errorDesc", "");
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, str);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.sca.sca2", "lamnatinfai6", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public AObjectS5S1001000_11(int i, String str, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.s0 = str;
    }
}
