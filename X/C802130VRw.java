package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802130VRw implements IJavaMethod {
    public final IESJsBridge a;
    public final WeakReference<Context> b;
    public C802120VRv c;

    public C802130VRw(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.web.j.sen47", "inv1cal1", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
        }
        this.a.invokeJsCallback(jsMsg.callback_id, jSONObject);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0VRv] */
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(final JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        if (this.b.get() == null) {
            return;
        }
        if (TextUtils.isEmpty(C800460VLl.LIZ().getCurUser().getBindPhone())) {
            DmtToast.makeNegativeToast(this.b.get(), R.string.__res_0x7f1138b2).show();
            LIZ(jsMsg, false);
        } else {
            jsMsg.needCallback = false;
            this.c = new C802110VRu() { // from class: X.0VRv
                @Override // X.AbstractC795540V2n
                public final /* bridge */ /* synthetic */ void LJ(BaseApiResponse baseApiResponse) {
                }

                @Override // X.C802110VRu, X.AbstractC794050Uye
                /* renamed from: LJII */
                public final void LJFF(C0V19<C0VFW> c0v19) throws JSONException {
                    super.LJFF(c0v19);
                    this.d.LIZ(jsMsg, true);
                }

                @Override // X.C802110VRu, X.AbstractC794050Uye
                /* renamed from: LJI */
                public final void LIZLLL(C0V19<C0VFW> c0v19, int i) throws JSONException {
                    super.LIZLLL(c0v19, i);
                    WeakReference<Context> weakReference = this.d.b;
                    if (weakReference != null) {
                        DmtToast.makeNegativeToast(weakReference.get(), C793570Uxs.LIZ(c0v19)).show();
                    }
                    this.d.LIZ(jsMsg, false);
                }
            };
            BDAccountDelegate.createBDAccountApi(this.b.get()).LIZLLL(this.c);
        }
    }
}
