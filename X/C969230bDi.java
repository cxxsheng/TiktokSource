package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0bDi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969230bDi {
    public static final void LIZ(JSONObject jSONObject, String str, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        try {
            jSONObject.put(str, obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.pla.bul.imb12", "safpu", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
