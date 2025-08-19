package X;

import Y.ACallableS414S0100000_27;
import Y.AContinuationS13S0100100_12;
import Y.AContinuationS675S0100000_27;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.feedback.FeedbackServiceProxy;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jHT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279080jHT extends BaseCommonJavaMethod {
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1279080jHT(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
    }

    public final JSONObject LJIIIIZZ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_from_h5", "true");
            List<String> listLIZIZ = FeedbackServiceProxy.INSTANCE.getFeedbackService().LIZIZ();
            if (!listLIZIZ.isEmpty()) {
                jSONObject.put("disable_upload_region", GsonUtil.toJson(listLIZIZ));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fee53", "pusomspek", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        FeedbackServiceProxy feedbackServiceProxy = FeedbackServiceProxy.INSTANCE;
        if (feedbackServiceProxy.getFeedbackRuntimeBehaviorService().LIZIZ()) {
            for (Map.Entry<String, String> entry : feedbackServiceProxy.getFeedbackRuntimeBehaviorService().LIZ().entrySet()) {
                try {
                    jSONObject.put(entry.getKey(), entry.getValue());
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.web.j.fee53", "purunbehd", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
        if (!TextUtils.isEmpty(str) && !"null".equals(str)) {
            try {
                jSONObject.put("abnor_abclone", str);
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.web.j.fee53", "gesub5i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
        String strLIZ = C01U8.LIZ();
        if (!TextUtils.isEmpty(strLIZ)) {
            try {
                jSONObject.put("logout_info", strLIZ);
                return jSONObject;
            } catch (JSONException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.web.j.fee53", "gesub5i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            }
        }
        return jSONObject;
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        Task.callInBackground(new ACallableS414S0100000_27(this, 34)).continueWith(new AContinuationS675S0100000_27(this, 4), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS13S0100100_12(System.currentTimeMillis(), iReturn, 2), Task.UI_THREAD_EXECUTOR);
        C664002bj.LIZIZ("upload_alog_scene");
    }
}
