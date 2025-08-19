package X;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0f4l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117440f4l extends AbstractC1122990fDi {
    @Override // X.AbstractC1122990fDi
    public final void LIZIZ(Context context, JSONObject jSONObject, Function3<? super Integer, ? super String, ? super JSONObject, Unit> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (C19343610fH.LIZIZ.LIZIZ().LIZLLL() == 1) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("err_message", "");
            jSONObject2.put("err_code", 2);
            callback.invoke(1, "success", jSONObject2);
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("err_message", "");
        jSONObject3.put("err_code", 1);
        callback.invoke(1, "success", jSONObject3);
    }
}
