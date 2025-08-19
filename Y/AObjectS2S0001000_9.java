package Y;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class AObjectS2S0001000_9 implements Function1 {
    public final int $t;
    public int i0;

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

    public AObjectS2S0001000_9(int i, int i2) {
        this.$t = i2;
        this.i0 = i;
    }

    public static final Object invoke$0(AObjectS2S0001000_9 aObjectS2S0001000_9, Object obj) throws JSONException {
        try {
            ((JSONObject) obj).put("position", aObjectS2S0001000_9.i0);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.car4.adh1", "lam26adhalwepag6", "org/json/JSONException", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS2S0001000_9 aObjectS2S0001000_9, Object obj) throws JSONException {
        try {
            ((JSONObject) obj).put("position", aObjectS2S0001000_9.i0);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.car4.adh1", "lam26adhalwepag5", "org/json/JSONException", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }
}
