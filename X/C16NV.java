package X;

import android.app.Activity;
import android.content.Context;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16NV, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16NV extends C815770Vsa {
    public final IESJsBridge a;
    public JSONObject b;
    public Activity c;

    public final void LIZ() {
        LIZLLL(0, this.b);
        LIZIZ("downloadCardAD", this.b);
    }

    public C16NV(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        super(weakReference);
        this.a = iESJsBridge;
    }

    public final void LIZLLL(int i, JSONObject jSONObject) {
        try {
            jSONObject.put("code", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fre15", "seres18js", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZIZ(String str, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("type", "downloadCardAD");
            jSONObject2.put("args", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fre15", "senetjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        IESJsBridge iESJsBridge = this.a;
        if (iESJsBridge != null) {
            iESJsBridge.sendJsEvent("H5_nativeEvent", jSONObject2);
        }
    }

    @Override // X.C815770Vsa, com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) {
        Object obj;
        String string = JSONObjectProtectorUtils.getString(jsMsg.params, "inviteCode");
        if (jSONObject != null) {
            this.b = jSONObject;
        } else {
            this.b = new JSONObject();
        }
        WeakReference<Context> weakReference = this.mContextRef;
        Activity activity = null;
        if (weakReference != null) {
            obj = (Context) weakReference.get();
        } else {
            obj = null;
        }
        if (obj instanceof Activity) {
            activity = (Activity) obj;
        }
        this.c = activity;
        if (activity == null) {
            LIZ();
            return;
        }
        C16NY c16ny = new C16NY(this, string);
        if (ContextCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            c16ny.LIZ();
            return;
        }
        Activity activity2 = this.c;
        UGPermissionsCert.LIZ.getClass();
        UGFileUtilsKt.doWithStoragePermission(activity2, UGPermissionsCert.LJFF, new C16NW(this, c16ny));
    }
}
