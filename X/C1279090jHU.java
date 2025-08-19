package X;

import Y.ACallableS414S0100000_27;
import Y.AContinuationS13S0100100_12;
import Y.AContinuationS661S0100000_9;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feedback.FeedbackServiceProxy;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jHU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279090jHU extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1279090jHU(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "uploadALog";
    }

    public final JSONObject LIZIZ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_from_h5", "true");
            List<String> listLIZIZ = FeedbackServiceProxy.INSTANCE.getFeedbackService().LIZIZ();
            if (!listLIZIZ.isEmpty()) {
                jSONObject.put("disable_upload_region", GsonUtil.toJson(listLIZIZ));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com.upl10", "pusomspek", "java/lang/Exception", ProfileManager.VERSION);
        }
        FeedbackServiceProxy feedbackServiceProxy = FeedbackServiceProxy.INSTANCE;
        if (feedbackServiceProxy.getFeedbackRuntimeBehaviorService().LIZIZ()) {
            for (Map.Entry<String, String> entry : feedbackServiceProxy.getFeedbackRuntimeBehaviorService().LIZ().entrySet()) {
                try {
                    jSONObject.put(entry.getKey(), entry.getValue());
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.br.com.upl10", "purunbehd", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        }
        if (!TextUtils.isEmpty(str) && !"null".equals(str)) {
            try {
                jSONObject.put("abnor_abclone", str);
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bul.br.com.upl10", "gesub5i", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        String strLIZ = C01U8.LIZ();
        if (!TextUtils.isEmpty(strLIZ)) {
            try {
                jSONObject.put("logout_info", strLIZ);
                return jSONObject;
            } catch (JSONException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.bul.br.com.upl10", "gesub5i", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Task.callInBackground(new ACallableS414S0100000_27(this, 7)).continueWith(new AContinuationS661S0100000_9(this, 2), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS13S0100100_12(System.currentTimeMillis(), iReturn, 0), Task.UI_THREAD_EXECUTOR);
        C664002bj.LIZIZ("upload_alog_jsb_scene");
    }
}
