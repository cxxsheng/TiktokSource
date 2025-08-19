package X;

import com.ss.android.ugc.aweme.music.model.MobClick;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.1DQS, reason: invalid class name */
/* loaded from: classes44.dex */
public interface C1DQS {
    void LIZ(String str);

    void LIZIZ(String str);

    void LIZJ(Function1 function1);

    void LIZLLL(String str);

    void d(String str);

    void e(String str);

    void ensureNotReachHere(String str);

    void i(String str);

    void monitorCommonLog(String str, String str2, JSONObject jSONObject);

    void monitorStatusRate(String str, int i, JSONObject jSONObject);

    void onEvent(MobClick mobClick);

    void onEventV3(String str, Map<String, String> map);

    void onEventV3(String str, JSONObject jSONObject);
}
