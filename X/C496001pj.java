package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01pj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C496001pj {
    public static final void LIZ(JSONObject jSONObject, JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        try {
            Iterator<String> itKeys = jsonObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.putOpt(next, jsonObject.opt(next));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.sma.fea4.poo.bas237", "pual", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
