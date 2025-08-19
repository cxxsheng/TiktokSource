package X;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.Configuration;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14ZG, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14ZG {
    public static C14ZG LIZJ;
    public Context LIZ;
    public Configuration LIZIZ;

    public static void LIZ(JSONObject jSONObject) throws JSONException {
        jSONObject.put("aid", Integer.parseInt(((C14TW) C0HKM.LIZ(C14TW.class)).config().LIZ));
        C14ZM c14zm = (C14ZM) C0HKM.LIZ(C14ZM.class);
        jSONObject.put("did", Long.parseLong(c14zm.getDeviceInfo().LIZ));
        jSONObject.put("encode_uid", c14zm.getDeviceInfo().LIZIZ);
        jSONObject.put("platform", "android");
        jSONObject.put("platform_version", String.valueOf(Build.VERSION.SDK_INT));
        jSONObject.put("sdk_version", String.valueOf(-1));
        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, "");
        jSONObject.put("params_for_special", "bytesync_sdk");
    }

    public static void onEvent(String str, JSONObject jSONObject) {
        try {
            LIZ(jSONObject);
            if (LIZJ == null) {
                synchronized (C14ZG.class) {
                    if (LIZJ == null) {
                        LIZJ = new C14ZG();
                    }
                }
            }
            C14ZG c14zg = LIZJ;
            if (c14zg.LIZIZ.LJIIL && !C0H7W.LJII(c14zg.LIZ)) {
                ((C14ZC) C0HKM.LIZ(C14ZC.class)).onNonMainEvent(str, jSONObject);
            } else {
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.bytedance.sync.SyncEventCompat", "com.bytedance.sync.SyncEventCompat", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            }
            C20332614aP.LIZJ("onEventV3: eventName = " + str + " " + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.SyncEventCompat", "oe", "java/lang/Throwable", ProfileManager.VERSION);
            C20332614aP.LIZIZ("onEventV3 err: " + th);
        }
    }
}
