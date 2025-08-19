package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Kkw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C530750Kkw extends AbstractC1506330pC0 implements IAwemeCert.FaceLiveProxyCallback {
    public InterfaceC537170KvI a;
    public final TransmitHandler b;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "faceVerification";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C530750Kkw(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AwemeBulletFaceLivenessMethod_<init>_mMainHandler");
        this.b = transmitHandler;
    }

    public final String LIZIZ(String str, JSONObject jSONObject) {
        String string;
        try {
            if (!jSONObject.has(str)) {
                string = "";
            } else {
                string = JSONObjectProtectorUtils.getString(jSONObject, str);
            }
            Intrinsics.checkNotNull(string);
            return string;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.fra1.awe83", "trgpar", "org/json/JSONException", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Object objOpt;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        if ((context instanceof Activity) && context != null) {
            this.a = iReturn;
            String strLIZIZ = LIZIZ("identityName", params);
            String strLIZIZ2 = LIZIZ("identityCode", params);
            String strLIZIZ3 = LIZIZ("mode", params);
            String strLIZIZ4 = LIZIZ(Scene.SCENE_SERVICE, params);
            String strLIZIZ5 = LIZIZ("ticket", params);
            HashMap map = new HashMap();
            if (params.has("cert_app_id")) {
                map.put("cert_app_id", JSONObjectProtectorUtils.getString(params, "cert_app_id"));
            }
            map.put("mode", strLIZIZ3);
            map.put(Scene.SCENE_SERVICE, strLIZIZ4);
            map.put("ticket", strLIZIZ5);
            map.put("use_new_api", String.valueOf(params.optBoolean("use_new_api", true)));
            map.put("use_ali_cloud", String.valueOf(params.optBoolean("use_ali_cloud", true)));
            Iterator<String> itKeys = params.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!map.containsKey(next) && (objOpt = params.opt(next)) != null) {
                    map.put(next, objOpt.toString());
                }
            }
            C2219181Bmb.LIZJ(context, strLIZIZ, strLIZIZ2, map, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.FaceLiveProxyCallback
    public final void onDetectFaceLiveFinish(final boolean z, final int i, final int i2, final String str, final String str2, final JSONObject jSONObject) {
        this.b.post(new Runnable() { // from class: X.0Kkt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                InterfaceC537170KvI interfaceC537170KvI = this.a.a;
                if (interfaceC537170KvI == null) {
                    return;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    boolean z2 = z;
                    int i3 = i;
                    int i4 = i2;
                    String str3 = str;
                    String str4 = str2;
                    JSONObject jSONObject3 = jSONObject;
                    jSONObject2.put("success", z2);
                    jSONObject2.put("errCode", i3);
                    jSONObject2.put("httpCode", i4);
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "";
                    }
                    jSONObject2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str3);
                    if (TextUtils.isEmpty(str4)) {
                        str4 = "";
                    }
                    jSONObject2.put("ticket", str4);
                    jSONObject2.put("data", jSONObject3);
                    interfaceC537170KvI.onRawSuccess(jSONObject2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.fra1.AwemeBulletFaceLivenessMethod$onDetectFaceLiveFinish$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    InterfaceC537170KvI interfaceC537170KvI2 = this.a.a;
                    Intrinsics.checkNotNull(interfaceC537170KvI2);
                    interfaceC537170KvI2.onFailed(-1000, "");
                }
            }
        });
    }
}
