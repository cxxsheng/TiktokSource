package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.IShakeListener;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.window.WindowData;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import com.bytedance.ug.sdk.luckydog.base.window.LuckyDogWindowManager;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0g1O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1153790g1O extends EmptyLifecycleCallback implements IShakeListener {
    public volatile boolean a;
    public long b;
    public long c = 60000;
    public volatile boolean d;

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ab  */
    @Override // com.bytedance.ug.sdk.luckydog.api.callback.IShakeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void hearShake() {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1153790g1O.hearShake():void");
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        super.onEnterBackground(activity);
        LuckyDogLogger.i("GlobalShakeDetectorManager", "onEnterBackground() on call");
        LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
        Runnable runnable = new Runnable() { // from class: X.0g1M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1153370g0i.LIZ.LIZJ("global");
            }
        };
        luckyDogSDKConfigManager.getClass();
        LuckyDogSDKConfigManager.LIZ(runnable);
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterForeground(Activity activity) {
        super.onEnterForeground(activity);
        LuckyDogLogger.i("GlobalShakeDetectorManager", "onEnterForeground() on call");
        LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
        Runnable runnable = new Runnable() { // from class: X.0g1K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1153370g0i.LIZ.LIZ("global", 0, this.a);
            }
        };
        luckyDogSDKConfigManager.getClass();
        LuckyDogSDKConfigManager.LIZ(runnable);
    }

    public static void LJIJ(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("letter_data")) != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("data", jSONObjectOptJSONObject);
                jSONObject2.put("msg_id", 1);
                jSONObject2.put("msg_type", 1);
                WindowData windowData = new WindowData();
                windowData.data = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2).getBytes();
                LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
                windowData.did = luckyDogApiConfigManager.getDeviceId();
                windowData.uid = luckyDogApiConfigManager.getUserId();
                LuckyDogLogger.i("GlobalShakeDetectorManager", "extractData() 尝试展示伪站内信");
                LuckyDogWindowManager.onShowData(windowData);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.bu.sha16.GlobalShakeDetectorManager", "extractData", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("GlobalShakeDetectorManager", th.getLocalizedMessage());
        }
    }
}
