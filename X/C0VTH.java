package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VTH, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VTH implements IJavaMethod, ActivityResultListener {
    public final IESJsBridge a;
    public final WeakReference<Context> b;
    public JsMsg c;

    public C0VTH(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        this.a = iESJsBridge;
        this.b = weakReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) {
        this.c = jsMsg;
        jsMsg.needCallback = false;
        JSONObject jSONObject2 = jsMsg.params;
        if (jSONObject2 != null) {
            String strOptString = jSONObject2.optString("platform");
            Context contextLIZJ = C537890KwS.LIZJ(this.b);
            if (contextLIZJ instanceof IActivityResult) {
                ((IActivityResult) contextLIZJ).setActivityResultListener(this);
                Intent intentLJI = ((C0VMG) AccountProxyService.bindService()).LJI(contextLIZJ);
                intentLJI.putExtra("platform", strOptString);
                intentLJI.putExtra("is_login", false);
                intentLJI.putExtra("IS_AUTHORIZE_ONLY", true);
                if (contextLIZJ instanceof Activity) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) contextLIZJ, intentLJI, 1001);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) throws JSONException {
        if (i == 1001 && this.c != null && i2 == -1) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("platform", intent.getStringExtra("platform"));
                jSONObject2.put("code", intent.getStringExtra("AUTHORIZE_OK_CODE"));
                jSONObject2.put("state", intent.getStringExtra("AUTHORIZE_OK_STATE"));
                jSONObject2.put("openid", intent.getStringExtra("AUTHORIZE_OK_OPEN_ID"));
                jSONObject2.put("access_token", intent.getStringExtra("AUTHORIZE_OK_ACCESS_TOKEN"));
                jSONObject2.put("expires_in", intent.getStringExtra("AUTHORIZE_OK_EXPIRE_IN"));
                jSONObject.put("code", 0);
                jSONObject.put("response", jSONObject2);
                this.a.invokeJsCallback(this.c.callback_id, jSONObject);
                return false;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.thi12", "oacres", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
