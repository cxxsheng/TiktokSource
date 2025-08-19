package X;

import android.app.Activity;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.android.ad.sdk.api.IAdTrackerDepend;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.init.BDASdkRuntimeInitConfig;
import com.bytedance.android.ad.sdk.init.BDASdkRuntimeInitializer;
import com.bytedance.android.ad.sdk.model.AdTrackEventModel;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.runtime.ab.SplashAdEventAllowListSettings;
import com.ss.android.ugc.aweme.ad.runtime.ab.SplashAdEventOpt;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdHostMonitorDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdHostUIDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdLocalTestDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdLocationDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdMiniAppDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdNetworkDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdPermissionDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdRouterDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdTeenModeDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdThreadExecutorDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdUserDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdWebViewDepend;
import com.ss.android.ugc.aweme.ad.runtime.lego.MobJobTask;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.utils.TrackMacUtils;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.aweme.local.LocaleBusinessUtils;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.routemonitorapi.LaunchMode;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.HashMap;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Izf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2405641Izf {
    public static void LIZ(Context context) {
        BDASdkRuntimeInitializer bDASdkRuntimeInitializer = BDASdkRuntimeInitializer.INSTANCE;
        if (bDASdkRuntimeInitializer.getInitialized().get() || !ProcessUtils.isMainProcess(context)) {
            return;
        }
        BDASdkRuntimeInitConfig bDASdkRuntimeInitConfig = new BDASdkRuntimeInitConfig(new IAppContextDepend() { // from class: X.12l0
            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final boolean isDebug() {
                return false;
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getAppName() {
                return AppContextManager.INSTANCE.getAppName();
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final Context getApplicationContext() {
                return AppContextManager.INSTANCE.getApplicationContext();
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getChannel() {
                return AppContextManager.INSTANCE.getChannel();
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getInstallId() {
                return AppLog.getInstallId();
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getMacAddress() {
                TrackMacUtils trackMacUtils = TrackMacUtils.LIZ;
                return TrackMacUtils.LIZ();
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getVersionName() {
                return AppContextManager.INSTANCE.getBussinessVersionName();
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getAppId() {
                return String.valueOf(AppContextManager.INSTANCE.getAppId());
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getDeviceId() {
                if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                    return "";
                }
                return TeaAgent.getServerDeviceId();
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getLanguage() {
                return LocaleBusinessUtils.getCurrentLocale().toString();
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getManifestVersionCode() {
                return String.valueOf(AppContextManager.INSTANCE.getVersionCode());
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getPackageName() {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                if (applicationContext != null) {
                    return applicationContext.getPackageName();
                }
                return null;
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getUpdateVersionCode() {
                return String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getUserId() {
                return AccountProxyService.userService().getCurUserId();
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getVersionCode() {
                return String.valueOf(AppContextManager.INSTANCE.getBussinessVersionCode());
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getLaunchModel() {
                LaunchMode launchMode;
                IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
                if (iRouteMonitorApiLJJJJLL != null && (launchMode = iRouteMonitorApiLJJJJLL.getLaunchMode()) != null) {
                    return launchMode.toString();
                }
                return null;
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getOpenUdid() {
                if (AppMonitor.INSTANCE.isAppBackground()) {
                    return "";
                }
                HashMap map = new HashMap();
                AppLog.getSSIDs(map);
                return (String) map.get("openudid");
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getUuid() {
                TelephonyManager telephonyManager;
                if (AppMonitor.INSTANCE.isAppBackground()) {
                    return "";
                }
                if (!TextUtils.isEmpty(C19888812l1.LIZ)) {
                    return C19888812l1.LIZ;
                }
                try {
                    Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("phone");
                    if (systemService instanceof TelephonyManager) {
                        telephonyManager = (TelephonyManager) systemService;
                    } else {
                        telephonyManager = null;
                    }
                    if (telephonyManager != null) {
                        String deviceId = TelephonyManagerEntry.Companion.getDeviceId(telephonyManager, TokenCert.Companion.with("bpea-aweme_utils_getSysDeviceId"));
                        if (deviceId == null) {
                            deviceId = "";
                        }
                        C19888812l1.LIZ = deviceId;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.sys30", "gsys2devid", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (TextUtils.isEmpty(C19888812l1.LIZ)) {
                    C19888812l1.LIZ = "";
                }
                return C19888812l1.LIZ;
            }
        });
        bDASdkRuntimeInitConfig.setAdNetworkDepend(new BDASdkAdNetworkDepend());
        bDASdkRuntimeInitConfig.setAdEventDepend(new C1552990qPG() { // from class: X.12XT
            public static void LIZ(String str, String str2, long j, long j2, JSONObject jSONObject, String str3) {
                JSONObject jSONObject2 = jSONObject;
                String str4 = str;
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                if (iAdLogServiceLJI != null) {
                    String str5 = "";
                    if (str4 == null) {
                        str4 = "";
                    }
                    if (str2 != null) {
                        str5 = str2;
                    }
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    iAdLogServiceLJI.LIZLLL(str4, str5, String.valueOf(j), str3, j2, jSONObject2);
                }
            }

            @Override // X.C1552990qPG, com.bytedance.android.ad.sdk.api.IAdEventDepend
            public void onAdEvent(String str, String str2, long j, long j2, JSONObject jSONObject, String str3) {
                Intrinsics.areEqual(str2, "open_url_app");
                if (Intrinsics.areEqual("splash_ad", str)) {
                    Set set = (Set) SplashAdEventAllowListSettings.LIZIZ.getValue();
                    if (((Boolean) SplashAdEventOpt.LIZ.getValue()).booleanValue()) {
                        LIZ(str, str2, j, j2, jSONObject, str3);
                        return;
                    } else {
                        if (CollectionsKt___CollectionsKt.contains(set, str2)) {
                            LIZ(str, str2, j, j2, jSONObject, str3);
                            return;
                        }
                        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
                        taskTransaction.addTask((LegoTask) new MobJobTask(str, str2, j, j2, jSONObject));
                        taskTransaction.commit();
                        return;
                    }
                }
                LIZ(str, str2, j, j2, jSONObject, str3);
            }
        });
        bDASdkRuntimeInitConfig.setAdTrackerDepend(new IAdTrackerDepend() { // from class: X.18nZ
            @Override // com.bytedance.android.ad.sdk.api.IAdTrackerDepend
            public void onC2SEvent(AdTrackEventModel eventModel) {
                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                ISendTrackService.LIZ.getClass();
                C930390aD4.LIZ().track(eventModel.getTrackLabel(), eventModel.getUrls(), Long.valueOf(eventModel.getAdId()), eventModel.getLogExtra(), eventModel.getAdExtJson());
            }
        });
        bDASdkRuntimeInitConfig.setAppLogDepend(new C19883312k8() { // from class: X.12k9
            @Override // X.C19883312k8, com.bytedance.android.ad.sdk.api.applog.IAppLogDepend
            public final void onPause(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (C21685819nB.LIZIZ()) {
                    return;
                }
                super.onPause(activity);
            }

            @Override // X.C19883312k8, com.bytedance.android.ad.sdk.api.applog.IAppLogDepend
            public final void onResume(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (C21685819nB.LIZIZ()) {
                    return;
                }
                MobClickCombiner.onResume(activity);
            }
        });
        bDASdkRuntimeInitConfig.setAdLocationDepend(new BDASdkAdLocationDepend());
        bDASdkRuntimeInitConfig.setAdPermissionDepend(new BDASdkAdPermissionDepend());
        bDASdkRuntimeInitConfig.setAdThreadExecutorDepend(new BDASdkAdThreadExecutorDepend());
        bDASdkRuntimeInitConfig.setAdWebViewDepend(new BDASdkAdWebViewDepend());
        bDASdkRuntimeInitConfig.setAdRouterDepend(new BDASdkAdRouterDepend());
        bDASdkRuntimeInitConfig.setAdUserDepend(new BDASdkAdUserDepend());
        bDASdkRuntimeInitConfig.setAdHostMonitorDepend(new BDASdkAdHostMonitorDepend());
        bDASdkRuntimeInitConfig.setAdHostUIDepend(new BDASdkAdHostUIDepend());
        bDASdkRuntimeInitConfig.setAdMiniAppDepend(new BDASdkAdMiniAppDepend());
        bDASdkRuntimeInitConfig.setAdLocalTestDepend(new BDASdkAdLocalTestDepend());
        bDASdkRuntimeInitConfig.setAdTeenModeDepend(new BDASdkAdTeenModeDepend());
        bDASdkRuntimeInitConfig.LJIJI = new InterfaceC21360518bo() { // from class: X.1Gvg
            @Override // com.bytedance.android.ad.sdk.api.IALogDepend
            public final void d(String tag, String str) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                AdALogHelper.LIZIZ(tag, str);
            }

            @Override // com.bytedance.android.ad.sdk.api.IALogDepend
            public final void i(String tag, String str) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                AdALogHelper.LJIIIIZZ(tag, str);
            }

            @Override // com.bytedance.android.ad.sdk.api.IALogDepend
            public final void v(String tag, String str) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                AdALogHelper.LJIIJ(tag, str);
            }

            @Override // com.bytedance.android.ad.sdk.api.IALogDepend
            public final void e(String tag, String str, Throwable th) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                AdALogHelper.LIZLLL(tag, str, th);
            }

            @Override // com.bytedance.android.ad.sdk.api.IALogDepend
            public final void w(String tag, String str, Throwable th) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" \n ");
                sb.append(StackTraceUtils.getStackTraceString(th));
                AdALogHelper.LJIIJJI(tag, StringBuilderCache.release(sb));
            }
        };
        bDASdkRuntimeInitializer.init(bDASdkRuntimeInitConfig);
    }
}
