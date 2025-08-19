package Y;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AObjectS22S1000000_11 implements Function1 {
    public final int $t;
    public String s0;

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
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public AObjectS22S1000000_11(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final Object invoke$0(AObjectS22S1000000_11 aObjectS22S1000000_11, Object obj) throws JSONException {
        String str = aObjectS22S1000000_11.s0;
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("useVERecoder", true);
            jSONObject.put("errorDesc", str);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com3.awe9", "lambda$handleCameraOpenFailed$39", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$1(AObjectS22S1000000_11 aObjectS22S1000000_11, Object obj) throws JSONException {
        String str = aObjectS22S1000000_11.s0;
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("useVERecoder", true);
            jSONObject.put("errorDesc", str);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com3.awe9", "lambda$handleCameraChangeFailed$42", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$2(AObjectS22S1000000_11 aObjectS22S1000000_11, Object obj) throws JSONException {
        String str = aObjectS22S1000000_11.s0;
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("useVERecoder", true);
            jSONObject.put("errorDesc", str);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.sca.sca2", "lambda$handleCameraChangeFailed$30", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$3(AObjectS22S1000000_11 aObjectS22S1000000_11, Object obj) throws JSONException {
        String str = aObjectS22S1000000_11.s0;
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("useVERecoder", true);
            jSONObject.put("errorDesc", str);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.sca.sca2", "lambda$handleCameraOpenFailed$27", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$4(AObjectS22S1000000_11 aObjectS22S1000000_11, Object obj) {
        String str = aObjectS22S1000000_11.s0;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("type", "finish");
        it.put("data", str);
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS22S1000000_11 aObjectS22S1000000_11, Object obj) {
        String str = aObjectS22S1000000_11.s0;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("type", "finish");
        it.put("data", str);
        return Unit.INSTANCE;
    }
}
