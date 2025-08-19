package X;

import android.os.Vibrator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.07NF, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07NF extends BaseStatefulMethod<Object, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) throws JSONException {
        Vibrator vibrator;
        Object objCreateFailure;
        long jOptLong;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getContext().getSystemService("vibrator");
        if (systemService instanceof Vibrator) {
            vibrator = (Vibrator) systemService;
        } else {
            vibrator = null;
        }
        try {
            if ((params instanceof JSONObject) && (jSONObject = (JSONObject) params) != null) {
                jOptLong = jSONObject.optLong("duration");
            } else {
                jOptLong = 0;
            }
            objCreateFailure = Long.valueOf(jOptLong);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.vib4", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        long j = 50;
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            long jLongValue = ((Number) objCreateFailure).longValue();
            if (jLongValue > 0) {
                j = jLongValue;
            }
        }
        if (vibrator != null) {
            vibrator.vibrate(j);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 1);
        jSONObject2.put("msg", "SUCCESS");
        finishWithResult(jSONObject2);
    }
}
