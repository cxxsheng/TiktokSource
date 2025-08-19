package X;

import android.view.View;
import java.util.Map;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* renamed from: X.1GKo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public interface InterfaceC2334751GKo {
    View LIZ();

    Object LIZIZ(Continuation<? super Boolean> continuation);

    void LIZJ(C2334721GKl c2334721GKl);

    String getSessionId();

    void release();

    void sendEvent(String str, JSONObject jSONObject);

    void updateGlobalProps(Map<String, ? extends Object> map);

    void updateScreenMetrics(int i, int i2);
}
