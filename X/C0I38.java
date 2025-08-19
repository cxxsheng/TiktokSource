package X;

import android.app.Application;
import android.content.Context;
import com.ss.android.message.log.PushLog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I38, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I38 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0I28.LIZ();
    }

    public static void LIZIZ(Object params, String eventName) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Context applicationContext = null;
        if (params instanceof JSONObject) {
            if (C0I28.LIZ()) {
                JSONObject jSONObject = (JSONObject) params;
                Application application = C0I37.LIZ;
                if (application != null) {
                    applicationContext = application.getApplicationContext();
                }
                PushLog.onEventV3(applicationContext, eventName, jSONObject);
                return;
            }
            return;
        }
        if (!(params instanceof Map) || !C0I28.LIZ()) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject((Map) params);
        Application application2 = C0I37.LIZ;
        if (application2 != null) {
            applicationContext = application2.getApplicationContext();
        }
        PushLog.onEventV3(applicationContext, eventName, jSONObject2);
    }
}
