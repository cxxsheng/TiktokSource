package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0i7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234610i7k {
    public JSONObject LIZ = new JSONObject();

    public C1234610i7k() {
        new ArrayList();
    }

    public final void LIZ(int i, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            this.LIZ.put(key, i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.rea4.tts", "appar", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(long j, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            this.LIZ.put(key, j);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.rea4.tts", "appar", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public final void LIZJ(String key, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            try {
                this.LIZ.put(key, str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.rea4.tts", "appar", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}
