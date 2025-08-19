package X;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.impl.PushNetworkClient;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.LocalFrequencySettings;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0HaG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC447690HaG implements Runnable {
    public static final Object e = new Object();
    public CallbackRunnable _d_p;
    public final boolean a;
    public final boolean b;
    public List<String> c;
    public final boolean d;

    public static boolean LIZ() {
        boolean z;
        Application application = C0HAY.LIZ;
        PushOnlineSettings pushOnlineSettings = (PushOnlineSettings) C0HTK.LIZ(application, PushOnlineSettings.class);
        LocalFrequencySettings localFrequencySettings = (LocalFrequencySettings) C0HTK.LIZ(application, LocalFrequencySettings.class);
        long jLIZ = pushOnlineSettings.LIZ();
        long jLJFF = localFrequencySettings.LJFF();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jLJFF > jLIZ) {
            z = true;
        } else {
            z = false;
        }
        Map<String, String> mapLIZIZ = C0HZ3.LJIJJLI.LIZIZ();
        String str = mapLIZIZ.get("version_code");
        String str2 = mapLIZIZ.get("update_version_code");
        String str3 = mapLIZIZ.get("channel");
        String strLLLILZLLLI = localFrequencySettings.LLLILZLLLI();
        String strLLJJIJIL = localFrequencySettings.LLJJIJIL();
        String strLJJLIIIJ = localFrequencySettings.LJJLIIIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("frequency = ");
        sb.append(z);
        sb.append(" lastRequestSettingsTime =");
        sb.append(jLJFF);
        sb.append(" currentTimeMillis = ");
        sb.append(jCurrentTimeMillis);
        sb.append(" requestSettingsInterval = ");
        sb.append(jLIZ);
        sb.append(" versionCode：");
        sb.append(str);
        sb.append(" lastVersionCode：");
        sb.append(strLLLILZLLLI);
        sb.append(" updateVersionCode：");
        sb.append(str2);
        sb.append(" lastUpdateVersionCode：");
        sb.append(strLLJJIJIL);
        sb.append(" channel：");
        sb.append(str3);
        sb.append(" lastChannel：");
        sb.append(strLJJLIIIJ);
        C0HZA.LIZIZ("RequestSettingsTask", StringBuilderCache.release(sb));
        if (!z && TextUtils.equals(str, strLLLILZLLLI) && TextUtils.equals(str2, strLLJJIJIL) && TextUtils.equals(str3, strLJJLIIIJ)) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Application application;
        Map<String, String> mapLIZIZ;
        synchronized (e) {
            try {
                application = C0HAY.LIZ;
                if (!this.b) {
                    if (!this.a) {
                        if (PushServiceManager.get().getIPermissionBootExternalService().sdkNeedRequestSettings()) {
                            C0HZA.LIZIZ("RequestSettingsTask", "set allow sdk request to true because PermissionBootExternalService");
                            if (this.c == null) {
                                ArrayList arrayList = new ArrayList();
                                this.c = arrayList;
                                arrayList.add("PushSDK");
                            }
                        } else {
                            C0HZA.LIZIZ("RequestSettingsTask", "sdk not request because allowRequest is false");
                            return;
                        }
                    }
                    C0HZA.LIZIZ("RequestSettingsTask", "allow request is true,mAutoRequestSettings:" + this.a);
                    if (!LIZ()) {
                        C0HZA.LIZIZ("RequestSettingsTask", "RequestSettingsTask checkFrequency false");
                        return;
                    }
                } else {
                    C0HZA.LIZIZ("RequestSettingsTask", "request now because mForceRequestSettings is true");
                }
                mapLIZIZ = C0HZ3.LJIJJLI.LIZIZ();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.pus.ta.RequestSettingsTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                C0HZA.LJ("RequestSettingsTask", "RequestSettingsTask parse failed：" + Log.getStackTraceString(e2));
            }
            if (TextUtils.isEmpty(mapLIZIZ.get("device_id"))) {
                C0HZA.LIZIZ("RequestSettingsTask", "RequestSettingsTask device_id is empty");
                return;
            }
            mapLIZIZ.putAll(C452680HiJ.LIZ(application));
            String str = mapLIZIZ.get("version_code");
            String str2 = mapLIZIZ.get("update_version_code");
            String str3 = mapLIZIZ.get("channel");
            List<String> list = this.c;
            if (list == null) {
                LIZIZ(application, "PushSDK", mapLIZIZ);
                LIZIZ(application, "alliance_sdk", mapLIZIZ);
            } else {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    LIZIZ(application, it.next(), mapLIZIZ);
                }
            }
            LocalFrequencySettings localFrequencySettings = (LocalFrequencySettings) C0HTK.LIZ(application, LocalFrequencySettings.class);
            localFrequencySettings.LJ(System.currentTimeMillis());
            localFrequencySettings.LJJ(str);
            localFrequencySettings.LJJIJIIJIL(str2);
            localFrequencySettings.LLIIIL(str3);
        }
    }

    public RunnableC447690HaG(boolean z) {
        this.a = z;
        this.b = false;
    }

    public RunnableC447690HaG(List list, boolean z, boolean z2) {
        this.a = true;
        this.b = z;
        this.c = list;
        this.d = z2;
    }

    public final void LIZIZ(Context context, String str, Map<String, String> map) {
        map.put("caller_name", str);
        map.put("device_platform", "android");
        String strLIZJ = ToolUtils.LIZJ(C441060HBd.LIZ("/service/settings/v3/"), map);
        NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
        reqContext.addCommonParams = true;
        String str2 = PushNetworkClient.getDefault().get(strLIZJ, ToolUtils.LIZ(null), reqContext);
        JSONObject jSONObject = new JSONObject(str2);
        String strOptString = jSONObject.optString("message");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (TextUtils.equals(strOptString, "success") && jSONObjectOptJSONObject != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("auto updateSettings resp for ");
            sb.append(str);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str2);
            C0HZA.LIZIZ("RequestSettingsTask", StringBuilderCache.release(sb));
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("settings");
            if (this.d) {
                new C0HZH(context, jSONObjectOptJSONObject2, C0HZ3.LJIJJLI.LIZJ().LJIJJ, "settings_source_sdk").run();
            } else {
                new C0HZH(context, jSONObjectOptJSONObject2, C0HZ3.LJIJJLI.LIZJ().LJIJJ, "settings_source_sdk").run();
            }
        }
    }
}
