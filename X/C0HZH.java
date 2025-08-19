package X;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.settings.ISettingsUpdateListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.AliveOnlineSettings;
import com.bytedance.push.settings.ISettings;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.push.settings.StatisticsSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HZH, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HZH implements Runnable {
    public CallbackRunnable _d_p;
    public final JSONObject a;
    public final Context b;
    public final boolean c;
    public final String d;

    @Override // java.lang.Runnable
    public final void run() {
        Object[] array;
        if (this.a == null) {
            return;
        }
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[updatePushSettings]updateSource:");
        sb.append(str);
        C0HZA.LIZIZ("UpdateSettingsTask", StringBuilderCache.release(sb));
        final JSONObject jSONObjectOptJSONObject = this.a;
        if (jSONObjectOptJSONObject.has("sdk_key_PushSDK") && (jSONObjectOptJSONObject = this.a.optJSONObject("sdk_key_PushSDK")) == null) {
            C0HZA.LJ("UpdateSettingsTask", "can't find settings");
            if (C0HZA.LIZ) {
                throw new IllegalArgumentException("settings missing sdk_key_PushSDK");
            }
        } else {
            if (!TextUtils.equals(str, "settings_source_sdk")) {
                for (String str2 : PushOnlineSettings.LIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("cur settings source is not UPDATE_SOURCE_SDK,remove ");
                    sb2.append(str2);
                    C0HZA.LIZIZ("UpdateSettingsTask", StringBuilderCache.release(sb2));
                    jSONObjectOptJSONObject.remove(str2);
                }
            }
            if (this.c) {
                final Context context = this.b;
                try {
                    final JSONObject jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
                    jSONObject.remove("ttpush_is_notify_service_stick");
                    jSONObject.remove("ttpush_allow_push_daemon_monitor");
                    jSONObject.remove("ttpush_is_close_alarm_wakeup");
                    jSONObject.remove("ttpush_allow_push_job_service");
                    Runnable runnable = new Runnable() { // from class: X.0HZG
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((ISettings) C0HTK.LIZ(context, AliveOnlineSettings.class)).updateSettings(context, jSONObject);
                            ISettings iSettings = (ISettings) C0HTK.LIZ(context, PushOnlineSettings.class);
                            if (jSONObject.has("pull_api_strategy")) {
                                ((LocalSettings) C0HTK.LIZ(context, LocalSettings.class)).LLJJ(jSONObject.optInt("pull_api_strategy"));
                                jSONObject.remove("pull_api_strategy");
                            }
                            iSettings.updateSettings(context, jSONObject);
                            ((ISettings) C0HTK.LIZ(context, StatisticsSettings.class)).updateSettings(context, jSONObject);
                            C0HZH c0hzh = this.c;
                            Context context2 = context;
                            JSONObject jSONObject2 = jSONObject;
                            c0hzh.getClass();
                            C0HKW.LJ().LJI(context2, jSONObject2);
                        }
                    };
                    if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                        ThreadPlus.submitRunnable(runnable);
                    } else {
                        runnable.run();
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.pus.ta.UpdateSettingsTask", "parseSettingsWhenPreInstall", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                final Context context2 = this.b;
                Runnable runnable2 = new Runnable() { // from class: X.0HZG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((ISettings) C0HTK.LIZ(context2, AliveOnlineSettings.class)).updateSettings(context2, jSONObjectOptJSONObject);
                        ISettings iSettings = (ISettings) C0HTK.LIZ(context2, PushOnlineSettings.class);
                        if (jSONObjectOptJSONObject.has("pull_api_strategy")) {
                            ((LocalSettings) C0HTK.LIZ(context2, LocalSettings.class)).LLJJ(jSONObjectOptJSONObject.optInt("pull_api_strategy"));
                            jSONObjectOptJSONObject.remove("pull_api_strategy");
                        }
                        iSettings.updateSettings(context2, jSONObjectOptJSONObject);
                        ((ISettings) C0HTK.LIZ(context2, StatisticsSettings.class)).updateSettings(context2, jSONObjectOptJSONObject);
                        C0HZH c0hzh = this.c;
                        Context context22 = context2;
                        JSONObject jSONObject2 = jSONObjectOptJSONObject;
                        c0hzh.getClass();
                        C0HKW.LJ().LJI(context22, jSONObject2);
                    }
                };
                if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                    ThreadPlus.submitRunnable(runnable2);
                } else {
                    runnable2.run();
                }
            }
        }
        JSONObject jSONObjectOptJSONObject2 = this.a;
        if (jSONObjectOptJSONObject2.has("sdk_key_alliance_sdk")) {
            jSONObjectOptJSONObject2 = this.a.optJSONObject("sdk_key_alliance_sdk");
        }
        if (jSONObjectOptJSONObject2 == null) {
            C0HZA.LJ("UpdateSettingsTask", "can't find settings");
            if (C0HZA.LIZ) {
                throw new IllegalArgumentException("settings missing sdk_key_alliance_sdk");
            }
        } else if (this.c) {
            Context context3 = this.b;
            try {
                jSONObjectOptJSONObject2.put("alliance_sdk_enable_wakeup", false);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.pus.ta.UpdateSettingsTask", "parseSettingsWhenPreInstallForAlliance", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            PushServiceManager.get().getIAllianceService().updateSettings(context3, jSONObjectOptJSONObject2);
        } else {
            PushServiceManager.get().getIAllianceService().updateSettings(this.b, jSONObjectOptJSONObject2);
        }
        C0HZB c0hzbLIZIZ = C0HZB.LIZIZ();
        synchronized (c0hzbLIZIZ.LIZ) {
            array = c0hzbLIZIZ.LIZ.toArray();
        }
        for (Object obj : array) {
            ((ISettingsUpdateListener) obj).onSettingsUpdate();
        }
    }

    public C0HZH(Context context, JSONObject jSONObject, boolean z, String str) {
        this.b = context;
        this.a = jSONObject;
        this.c = z;
        this.d = str;
    }
}
