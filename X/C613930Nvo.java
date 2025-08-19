package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Nvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613930Nvo extends ECBaseBridgeMethod {
    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return "ec.triggerPreProcessor";
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        String strOptString;
        String strOptString2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        int iOptInt = params.optInt("optimization");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("data");
        JSONObject jSONObjectPutOpt = null;
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("template_url");
            strOptString2 = jSONObjectOptJSONObject.optString("na_prefetch_cert");
        } else {
            strOptString = null;
            strOptString2 = null;
        }
        C613920Nvn c613920Nvn = new C613920Nvn(iOptInt);
        c613920Nvn.LIZIZ = strOptString;
        c613920Nvn.LIZJ = strOptString2;
        Integer numLIZIZ = c613920Nvn.LIZIZ();
        if (numLIZIZ != null && numLIZIZ.intValue() == -100) {
            iReturn.onFailed(0, "url is empty");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (numLIZIZ != null) {
            try {
                if (numLIZIZ.intValue() > 0) {
                    jSONObjectPutOpt = jSONObject.putOpt("sub_code", Integer.valueOf(numLIZIZ.intValue()));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.bri.ECTriggerPreProcessorMethod", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(jSONObjectPutOpt);
        iReturn.onRawSuccess(jSONObject);
    }
}
