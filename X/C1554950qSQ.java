package X;

import android.os.Build;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.constant.MonitorGlobalSp;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.settings.IMonitorSettings;
import com.bytedance.android.monitorV2.settings.ISettingsApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.settings.IndividualManager;
import com.bytedance.news.common.settings.LazyConfig;
import com.bytedance.news.common.settings.SettingsConfig;
import com.bytedance.news.common.settings.SettingsUpdateListener;
import com.bytedance.news.common.settings.api.RequestService;
import com.bytedance.news.common.settings.api.Response;
import com.bytedance.news.common.settings.api.SettingsData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.google.gson.Gson;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qSQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554950qSQ {
    public final C1554960qSR LIZ = new C1554960qSR();

    public C1554950qSQ() {
        IndividualManager.obtainManager("hybrid_monitor").init(new LazyConfig() { // from class: X.0qMQ
            @Override // com.bytedance.news.common.settings.LazyConfig
            public final SettingsConfig create() {
                SettingsConfig.Builder builder = new SettingsConfig.Builder();
                builder.context(HybridMultiMonitor.getInstance().LIZ);
                builder.updateInterval(3600000L);
                builder.requestService(new RequestService() { // from class: X.0qSW
                    public final String LIZ = "MonitorRequestServiceImpl";
                    public final String LIZIZ = "https://is.snssdk.com/service/settings/v3/";
                    public String LIZJ = "";

                    @Override // com.bytedance.news.common.settings.api.RequestService
                    public final Response request() {
                        String strBody;
                        JSONObject jSONObject;
                        JSONObject jSONObject2;
                        String strLIZLLL;
                        String strLIZIZ;
                        StringBuilder sb = new StringBuilder(this.LIZIZ);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("?aid=");
                        sb2.append(HybridMultiMonitor.getInstance().getHybridSettingManager().getInitConfig().getAid());
                        sb.append(StringBuilderCache.release(sb2));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("&iid=");
                        sb3.append(HybridMultiMonitor.getInstance().getHybridSettingManager().getInitConfig().LJ);
                        sb.append(StringBuilderCache.release(sb3));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("&device_id=");
                        sb4.append(HybridMultiMonitor.getInstance().getHybridSettingManager().getInitConfig().LJFF);
                        sb.append(StringBuilderCache.release(sb4));
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("&device_brand=");
                        sb5.append(Build.BRAND);
                        sb.append(StringBuilderCache.release(sb5));
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("&device_type=");
                        sb6.append(Build.MODEL);
                        sb.append(StringBuilderCache.release(sb6));
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("&channel=");
                        sb7.append(HybridMultiMonitor.getInstance().getHybridSettingManager().getInitConfig().getChannel());
                        sb.append(StringBuilderCache.release(sb7));
                        sb.append("&device_platform=android");
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("&version_code=");
                        sb8.append(HybridMultiMonitor.getInstance().getHybridSettingManager().getInitConfig().getVersionCode());
                        sb.append(StringBuilderCache.release(sb8));
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("&update_version_code=");
                        sb9.append(HybridMultiMonitor.getInstance().getHybridSettingManager().getInitConfig().LJIIIIZZ);
                        sb.append(StringBuilderCache.release(sb9));
                        sb.append("&caller_name=hybrid_monitor");
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("&ctx_infos=");
                        sb10.append(this.LIZJ);
                        sb.append(StringBuilderCache.release(sb10));
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append("&os_api=");
                        sb11.append(Build.VERSION.SDK_INT);
                        sb.append(StringBuilderCache.release(sb11));
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append("&os_version=");
                        sb12.append(Build.VERSION.RELEASE);
                        sb.append(StringBuilderCache.release(sb12));
                        StringBuilder sb13 = StringBuilderCache.get();
                        sb13.append("&settings_time=");
                        sb13.append(MonitorGlobalSp.LIZIZ("monitor_app_settings_time"));
                        sb.append(StringBuilderCache.release(sb13));
                        ISettingsApi iSettingsApi = (ISettingsApi) RetrofitUtils.createSsService(this.LIZIZ, ISettingsApi.class);
                        String str = this.LIZ;
                        StringBuilder sb14 = StringBuilderCache.get();
                        sb14.append("MonitorRequestServiceImpl:startRequest:url = ");
                        sb14.append((Object) sb);
                        MonitorLog.i(str, StringBuilderCache.release(sb14));
                        String string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "urlBuilder.toString()");
                        Call<String> callDoPost = iSettingsApi.doPost(string, CollectionsKt__CollectionsKt.listOf((Object[]) new Header[]{new Header("Content-Type", "application/json"), new Header("mimeType", "application/json")}), new LinkedHashMap());
                        Response response = new Response();
                        response.success = false;
                        try {
                            SsResponse<String> ssResponseExecute = callDoPost.execute();
                            if (ssResponseExecute.isSuccessful() && (strBody = ssResponseExecute.body()) != null && strBody.length() != 0) {
                                C778650UZo c778650UZo = (C778650UZo) new Gson().fromJson(ssResponseExecute.body(), C778650UZo.class);
                                String str2 = this.LIZ;
                                StringBuilder sb15 = StringBuilderCache.get();
                                sb15.append("MonitorRequestServiceImpl:response:message = ");
                                sb15.append(c778650UZo.LIZIZ());
                                MonitorLog.i(str2, StringBuilderCache.release(sb15));
                                if (Intrinsics.areEqual(c778650UZo.LIZIZ(), "success") || Intrinsics.areEqual(c778650UZo.LIZIZ(), "demotion")) {
                                    C1555020qSX c1555020qSXLIZ = c778650UZo.LIZ();
                                    if (c1555020qSXLIZ != null && (strLIZIZ = c1555020qSXLIZ.LIZIZ()) != null) {
                                        jSONObject = new JSONObject(strLIZIZ);
                                    } else {
                                        jSONObject = new JSONObject(MonitorGlobalSp.LIZLLL("monitor_app_settings_response", "{}"));
                                    }
                                    String strLIZ = null;
                                    response.settingsData = new SettingsData(jSONObject, null);
                                    C1555020qSX c1555020qSXLIZ2 = c778650UZo.LIZ();
                                    if (c1555020qSXLIZ2 != null && (strLIZLLL = c1555020qSXLIZ2.LIZLLL()) != null) {
                                        jSONObject2 = new JSONObject(strLIZLLL);
                                    } else {
                                        jSONObject2 = null;
                                    }
                                    response.vidInfo = jSONObject2;
                                    C1555020qSX c1555020qSXLIZ3 = c778650UZo.LIZ();
                                    if (c1555020qSXLIZ3 != null) {
                                        strLIZ = c1555020qSXLIZ3.LIZ();
                                    }
                                    response.ctxInfos = strLIZ;
                                    response.success = true;
                                    C1555020qSX c1555020qSXLIZ4 = c778650UZo.LIZ();
                                    if (c1555020qSXLIZ4 != null) {
                                        Long lLIZJ = c1555020qSXLIZ4.LIZJ();
                                        if (lLIZJ != null) {
                                            MonitorGlobalSp.LJ("monitor_app_settings_time", lLIZJ.longValue());
                                        }
                                        String strLIZIZ2 = c1555020qSXLIZ4.LIZIZ();
                                        if (strLIZIZ2 != null) {
                                            MonitorGlobalSp.LJFF("monitor_app_settings_response", strLIZIZ2);
                                        }
                                    }
                                    String str3 = response.ctxInfos;
                                    Intrinsics.checkNotNullExpressionValue(str3, "response.ctxInfos");
                                    this.LIZJ = str3;
                                }
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                            return response;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.mon1.set1.mon27", "re", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return response;
                        }
                    }
                });
                return builder.build();
            }
        });
        MonitorLog.i("MonitorSettingsCenter", "monitor app settings init");
        IndividualManager.obtainManager("hybrid_monitor").registerListener(new SettingsUpdateListener() { // from class: X.0qSS
            @Override // com.bytedance.news.common.settings.SettingsUpdateListener
            public final void onSettingsUpdate(SettingsData settingsData) {
                this.LIZ.getClass();
                Object objObtain = IndividualManager.obtainManager("hybrid_monitor").obtain(IMonitorSettings.class);
                Intrinsics.checkNotNullExpressionValue(objObtain, "obtainManager(settingId)…itorSettings::class.java)");
                IMonitorSettings iMonitorSettings = (IMonitorSettings) objObtain;
                this.LIZ.LIZ.LIZ(C1GYI.class, iMonitorSettings.getWebBlankConfig());
                this.LIZ.LIZ.LIZ(C155R.class, iMonitorSettings.getMonitorConfig());
                this.LIZ.LIZ.LIZ(C1GYU.class, iMonitorSettings.getLynxBlankConfig());
                this.LIZ.getClass();
            }
        }, false);
        IndividualManager.obtainManager("hybrid_monitor").updateSettings(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T LIZ(java.lang.Class<T> r7) {
        /*
            r6 = this;
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = 0
            X.0qSR r0 = r6.LIZ     // Catch: java.lang.Throwable -> L30
            r0.getClass()     // Catch: java.lang.Throwable -> L30
            java.util.Map<java.lang.Class<?>, X.0qSU<?>> r0 = r0.LIZ     // Catch: java.lang.Throwable -> L30
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Throwable -> L30
            java.lang.Object r0 = r0.get(r7)     // Catch: java.lang.Throwable -> L30
            X.0qSU r0 = (X.InterfaceC1554990qSU) r0     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L2b
            java.lang.Object r1 = r0.provideInstance()     // Catch: java.lang.Throwable -> L30
            if (r1 == 0) goto L2b
            java.lang.Class r0 = r1.getClass()     // Catch: java.lang.Throwable -> L30
            boolean r0 = r7.isAssignableFrom(r0)     // Catch: java.lang.Throwable -> L30
            if (r0 != 0) goto L28
            r1 = r5
        L28:
            if (r1 == 0) goto L2b
            goto L2c
        L2b:
            r1 = r5
        L2c:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L30
            goto L43
        L30:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.mon1.set1.mon37"
            java.lang.String r2 = "obtset1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L43:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L4a
            return r1
        L4a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1554950qSQ.LIZ(java.lang.Class):java.lang.Object");
    }
}
