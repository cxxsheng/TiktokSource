package Y;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class AObjectS25S1000000_18 implements Function1 {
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
            default:
                return null;
        }
    }

    public AObjectS25S1000000_18(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final Object invoke$1(AObjectS25S1000000_18 aObjectS25S1000000_18, Object obj) {
        ((EventMapBuilder) obj).appendParam("frame_check", aObjectS25S1000000_18.s0);
        return null;
    }

    public static final Object invoke$2(AObjectS25S1000000_18 aObjectS25S1000000_18, Object obj) throws JSONException {
        try {
            ((JSONObject) obj).put("log", aObjectS25S1000000_18.s0);
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Object invoke$0(AObjectS25S1000000_18 aObjectS25S1000000_18, Object obj) {
        String str = aObjectS25S1000000_18.s0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("invoke_type", "cancelSynthetise");
        eventMapBuilder.appendParam(Scene.SCENE_SERVICE, str);
        return null;
    }
}
