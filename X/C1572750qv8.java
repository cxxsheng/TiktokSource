package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qv8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1572750qv8 implements IJavaMethod {
    public final WeakReference<Context> a;
    public final IESJsBridge b;
    public String c = "";
    public Boolean d = Boolean.FALSE;

    public int LIZIZ() {
        return R.string.__res_0x7f11681e;
    }

    public String LIZLLL() {
        return "zmCert";
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qv7] */
    @Subscribe
    public void onVerifyEvent(C1271350j50 c1271350j50) {
        Worker.postWorker(new RunnableC1572780qvB(new C1572770qvA(new C1572760qv9(this), new C0U1Y<String>() { // from class: X.0qv7
            @Override // X.C0U1Y
            public final void LIZ(Exception exc) throws JSONException {
                C1572750qv8 c1572750qv8 = this.LIZ;
                c1572750qv8.getClass();
                c1572750qv8.LJ(C1572750qv8.LIZ(0, ""));
            }

            @Override // X.C0U1Y
            public final void LIZIZ(String str) throws JSONException {
                C1572750qv8 c1572750qv8 = this.LIZ;
                c1572750qv8.getClass();
                c1572750qv8.LJ(C1572750qv8.LIZ(1, str));
            }
        })));
        EventBusWrapper.unregister(this);
    }

    public final void LJ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("type", LIZLLL());
            jSONObject2.put("args", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.ZhimaMethod", "senetjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        IESJsBridge iESJsBridge = this.b;
        if (iESJsBridge != null) {
            iESJsBridge.sendJsEvent("H5_nativeEvent", jSONObject2);
        }
    }

    public C1572750qv8(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        this.a = weakReference;
        this.b = iESJsBridge;
    }

    public static JSONObject LIZ(int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", i);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("_raw", str);
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.ZhimaMethod", "buarg", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        Context contextLIZJ = C537890KwS.LIZJ(this.a);
        if (contextLIZJ != null) {
            JSONObject jSONObject2 = jsMsg.params;
            String strOptString = jSONObject2.optString("url");
            this.c = jSONObject2.optString("biz_no");
            this.d = Boolean.valueOf(jSONObject2.optBoolean("skip_query"));
            if (TextUtils.isEmpty(strOptString)) {
                LJ(LIZ(0, ""));
            } else {
                Worker.postWorker(new RunnableC1302530jtI(this, contextLIZJ, strOptString));
            }
        }
    }
}
