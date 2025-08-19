package X;

import com.ss.android.ug.bus.IUgBusService;
import org.json.JSONObject;

/* renamed from: X.0HRI, reason: invalid class name */
/* loaded from: classes3.dex */
public interface C0HRI extends IUgBusService {
    void ensureNotReachHere();

    void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2);

    void onUserActive();
}
