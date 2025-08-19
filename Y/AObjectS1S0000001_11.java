package Y;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AObjectS1S0000001_11 implements Function1 {
    public final int $t;
    public float f0;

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

    public AObjectS1S0000001_11(float f, int i) {
        this.$t = i;
        this.f0 = f;
    }

    public static final Object invoke$0(AObjectS1S0000001_11 aObjectS1S0000001_11, Object obj) throws JSONException {
        try {
            ((JSONObject) obj).put("camera_zoom_size", " size = " + aObjectS1S0000001_11.f0);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com3.awe9", "lambda$handleCameraZoomChange$46", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$1(AObjectS1S0000001_11 aObjectS1S0000001_11, Object obj) throws JSONException {
        try {
            ((JSONObject) obj).put("camera_zoom_size", " size = " + aObjectS1S0000001_11.f0);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.sca.sca2", "lambda$handleCameraZoomChange$34", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
