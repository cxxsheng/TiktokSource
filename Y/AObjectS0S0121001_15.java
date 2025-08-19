package Y;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class AObjectS0S0121001_15 implements Function1 {
    public final int $t;
    public float f4;
    public int i3;
    public Object l0;
    public boolean z1;
    public boolean z2;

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

    public static final Object invoke$0(AObjectS0S0121001_15 aObjectS0S0121001_15, Object obj) throws JSONException {
        String strRelease;
        int i = aObjectS0S0121001_15.i3;
        boolean z = aObjectS0S0121001_15.z1;
        boolean z2 = aObjectS0S0121001_15.z2;
        float f = aObjectS0S0121001_15.f4;
        List list = (List) aObjectS0S0121001_15.l0;
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("cameraType", i);
            jSONObject.put("supportZoom", z);
            jSONObject.put("supportSmooth", z2);
            jSONObject.put("maxZoom", f);
            if (Lists.notEmpty(list)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(list.get(0));
                sb.append("");
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = " ";
            }
            jSONObject.put("ratios", strRelease);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com3.awe9", "lambda$handleCameraZoomSupport$43", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$1(AObjectS0S0121001_15 aObjectS0S0121001_15, Object obj) throws JSONException {
        String strRelease;
        int i = aObjectS0S0121001_15.i3;
        boolean z = aObjectS0S0121001_15.z1;
        boolean z2 = aObjectS0S0121001_15.z2;
        float f = aObjectS0S0121001_15.f4;
        List list = (List) aObjectS0S0121001_15.l0;
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("cameraType", i);
            jSONObject.put("supportZoom", z);
            jSONObject.put("supportSmooth", z2);
            jSONObject.put("maxZoom", f);
            if (Lists.notEmpty(list)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(list.get(0));
                sb.append("");
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = " ";
            }
            jSONObject.put("ratios", strRelease);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.sca.sca2", "lambda$handleCameraZoomSupport$31", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public AObjectS0S0121001_15(int i, boolean z, boolean z2, float f, List list, int i2) {
        this.$t = i2;
        this.i3 = i;
        this.z1 = z;
        this.z2 = z2;
        this.f4 = f;
        this.l0 = list;
    }
}
