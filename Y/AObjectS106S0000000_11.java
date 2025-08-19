package Y;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AObjectS106S0000000_11 implements Function1 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public AObjectS106S0000000_11(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS106S0000000_11 aObjectS106S0000000_11, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS20S0000000_11(2));
        return callScope.onDefault(new AObjectS28S0000000_19(10));
    }

    public static final Object invoke$1(AObjectS106S0000000_11 aObjectS106S0000000_11, Object obj) throws JSONException {
        try {
            ((JSONObject) obj).put("useVERecoder", true);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com3.awe9", "lambda$handleCameraOpen$37", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$2(AObjectS106S0000000_11 aObjectS106S0000000_11, Object obj) throws JSONException {
        try {
            ((JSONObject) obj).put("useVERecoder", true);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com3.awe9", "lambda$handleCameraChanged$41", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$3(AObjectS106S0000000_11 aObjectS106S0000000_11, Object obj) throws JSONException {
        try {
            ((JSONObject) obj).put("useVERecoder", true);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.sca.sca2", "lambda$handleCameraChanged$29", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$4(AObjectS106S0000000_11 aObjectS106S0000000_11, Object obj) throws JSONException {
        try {
            ((JSONObject) obj).put("useVERecoder", true);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.sca.sca2", "lambda$handleCameraOpen$25", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
