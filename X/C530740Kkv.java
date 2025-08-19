package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Kkv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C530740Kkv extends BaseCommonJavaMethod implements IAwemeCert.FaceLiveProxyCallback {
    public BaseCommonJavaMethod.IReturn a;
    public final TransmitHandler b;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C530740Kkv(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AwemeFaceLivenessMethod_<init>_mMainHandler");
        this.b = transmitHandler;
    }

    public final String LJIIIIZZ(String str, JSONObject jSONObject) {
        String string = "";
        try {
            if (!jSONObject.has(str)) {
                return "";
            }
            string = JSONObjectProtectorUtils.getString(jSONObject, str);
            return string;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.awe59", "trgpar", "org/json/JSONException", ProfileManager.VERSION);
            return string;
        }
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        this.a = iReturn;
        Context actContext = getActContext();
        if (actContext != null) {
            String strLJIIIIZZ = LJIIIIZZ("identityCode", jSONObject);
            String strLJIIIIZZ2 = LJIIIIZZ("identityName", jSONObject);
            HashMap map = new HashMap();
            String strLJIIIIZZ3 = LJIIIIZZ("mode", jSONObject);
            String strLJIIIIZZ4 = LJIIIIZZ(Scene.SCENE_SERVICE, jSONObject);
            String strLJIIIIZZ5 = LJIIIIZZ("ticket", jSONObject);
            if (jSONObject.has("cert_app_id")) {
                map.put("cert_app_id", JSONObjectProtectorUtils.getString(jSONObject, "cert_app_id"));
            }
            map.put("mode", strLJIIIIZZ3);
            map.put(Scene.SCENE_SERVICE, strLJIIIIZZ4);
            map.put("ticket", strLJIIIIZZ5);
            map.put("use_new_api", String.valueOf(jSONObject.optBoolean("use_new_api", true)));
            map.put("use_ali_cloud", String.valueOf(jSONObject.optBoolean("use_ali_cloud", true)));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (objOpt != null) {
                    map.put(next, String.valueOf(objOpt));
                }
            }
            C2219181Bmb.LIZJ(actContext, strLJIIIIZZ2, strLJIIIIZZ, map, this);
            return;
        }
        iReturn.onFailed(-1000, "");
    }

    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.FaceLiveProxyCallback
    public final void onDetectFaceLiveFinish(final boolean z, final int i, final int i2, final String str, final String str2, final JSONObject jSONObject) {
        this.b.post(new Runnable() { // from class: X.0Kku
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C530740Kkv c530740Kkv = this.a;
                boolean z2 = z;
                int i3 = i;
                int i4 = i2;
                String str3 = str;
                String str4 = str2;
                JSONObject jSONObject2 = jSONObject;
                if (c530740Kkv.a != null) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("success", z2);
                        jSONObject3.put("errCode", i3);
                        jSONObject3.put("httpCode", i4);
                        if (TextUtils.isEmpty(str3)) {
                            str3 = "";
                        }
                        jSONObject3.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str3);
                        if (TextUtils.isEmpty(str4)) {
                            str4 = "";
                        }
                        jSONObject3.put("ticket", str4);
                        jSONObject3.put("data", jSONObject2);
                        c530740Kkv.a.onRawSuccess(jSONObject3);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.awe59", "lamdet1faclivfin9", "java/lang/Exception", ProfileManager.VERSION);
                        c530740Kkv.a.onFailed(-1000, "");
                    }
                }
            }
        });
    }
}
