package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.services.apm.api.EnsureManager;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VSC, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VSC implements IJavaMethod {
    public final IESJsBridge a;
    public final WeakReference<Context> b;
    public C0VSD c;
    public String d;
    public boolean e;

    public C0VSC(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        this.b = weakReference;
        this.a = iESJsBridge;
    }

    public final void LIZ(JsMsg jsMsg, boolean z) throws JSONException {
        int i;
        if (jsMsg == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        try {
            jSONObject.put("code", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.web.j.val1", "inv1cal1", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
        }
        this.a.invokeJsCallback(jsMsg.callback_id, jSONObject);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0VSD] */
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(final JsMsg jsMsg, JSONObject jSONObject) {
        if (this.b.get() == null) {
            return;
        }
        jsMsg.needCallback = false;
        this.d = JSONObjectProtectorUtils.getString(jsMsg.params, "code");
        try {
            this.e = JSONObjectProtectorUtils.getBoolean(jsMsg.params, "ignoreErrorToast");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.web.j.val1", "cal", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
        }
        this.c = new AbstractC794490UzM() { // from class: X.0VSD
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) throws JSONException {
                this.d.LIZ(jsMsg, true);
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) throws JSONException {
                C0VSC c0vsc = this.d;
                WeakReference<Context> weakReference = c0vsc.b;
                if (weakReference != null && !c0vsc.e) {
                    DmtToast.makeNegativeToast(weakReference.get(), C793570Uxs.LIZ(baseApiResponse)).show();
                }
                this.d.LIZ(jsMsg, false);
            }
        };
        BDAccountDelegate.createBDAccountApi(this.b.get()).LJJJ(this.d, 23, this.c);
    }
}
