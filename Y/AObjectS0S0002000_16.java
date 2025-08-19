package Y;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class AObjectS0S0002000_16 implements Function1 {
    public final int $t;
    public int i0;
    public int i1;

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

    public static final Object invoke$0(AObjectS0S0002000_16 aObjectS0S0002000_16, Object obj) throws JSONException {
        try {
            ((JSONObject) obj).put("camera_preview_size", "w = " + aObjectS0S0002000_16.i0 + "   h = " + aObjectS0S0002000_16.i1);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com3.awe9", "lambda$handleCameraPreviewSize$40", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$1(AObjectS0S0002000_16 aObjectS0S0002000_16, Object obj) throws JSONException {
        try {
            ((JSONObject) obj).put("camera_preview_size", "w = " + aObjectS0S0002000_16.i0 + "   h = " + aObjectS0S0002000_16.i1);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.sca.sca2", "lambda$handleCameraPreviewSize$28", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public AObjectS0S0002000_16(int i, int i2, int i3) {
        this.$t = i3;
        this.i0 = i;
        this.i1 = i2;
    }
}
