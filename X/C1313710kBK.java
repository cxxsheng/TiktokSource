package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.compliance.api.interfaces.ScreenTimeData;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenCommonSettings;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeSettingResp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.TeenageModeApi;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kBK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313710kBK {
    public static TeenCommonSettings LIZ;

    static {
        TeenCommonSettings teenCommonSettings = new TeenCommonSettings();
        teenCommonSettings.setTimeForWeekday(TeenModeSpHelper.LIZ().getInt("teen_weekday_time_limit", 40));
        teenCommonSettings.setTimeForWeekend(TeenModeSpHelper.LIZ().getInt("teen_weekend_time_limit", 40));
        teenCommonSettings.setUseLocalTimeZone(TeenModeSpHelper.LIZ().getBoolean("teen_use_local_time_zone", false));
        LIZ = teenCommonSettings;
    }

    public static void LIZ(TeenCommonSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        LIZ = settings;
        Lazy lazy = TeenModeSpHelper.LIZ;
        TeenModeSpHelper.LIZ().storeInt("teen_weekday_time_limit", settings.getTimeForWeekday());
        TeenModeSpHelper.LIZ().storeInt("teen_weekend_time_limit", settings.getTimeForWeekend());
        TeenModeSpHelper.LIZ().storeBoolean("teen_use_local_time_zone", settings.getUseLocalTimeZone());
    }

    public static void LIZIZ(IBDNetworkTagContextProvider provider, final Function1 function1, final InterfaceC1313670kBG interfaceC1313670kBG, int i) {
        Object objCreateFailure;
        if ((i & 2) != 0) {
            function1 = null;
        }
        if ((i & 4) != 0) {
            interfaceC1313670kBG = null;
        }
        Intrinsics.checkNotNullParameter(provider, "provider");
        TeenageModeApi.LIZ.getClass();
        TeenageModeApi teenageModeApiLIZ = C1314950kDK.LIZ();
        try {
            objCreateFailure = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(provider).second;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.tee.TeenageSettingManager", "gteemod1set1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        String str = (String) objCreateFailure;
        Intrinsics.checkNotNull(str);
        teenageModeApiLIZ.getTeenModeSettings(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<TeenModeSettingResp>() { // from class: X.0kBI
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
                Intrinsics.checkNotNullParameter(disposable, "disposable");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                InterfaceC1313670kBG interfaceC1313670kBG2 = interfaceC1313670kBG;
                if (interfaceC1313670kBG2 != null) {
                    interfaceC1313670kBG2.onFailed();
                }
                String message = t2.getMessage();
                if (t2 instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) t2;
                    if (StringUtilsKt.isNonNullOrEmpty(apiServerException.getErrorMsg())) {
                        message = apiServerException.getErrorMsg();
                    }
                }
                ApmAgent.monitorEvent("teen_compliance_page_event_v2", new JSONObject().put("get_minor_settings_fail", true), null, new JSONObject().put("message", message));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get teen mode common settings error: ");
                sb.append(message);
                ALog.i("TeenageSettingManager", StringBuilderCache.release(sb));
            }

            @Override // io.reactivex.Observer
            public final void onNext(TeenModeSettingResp teenModeSettingResp) {
                TeenModeSettingResp resp = teenModeSettingResp;
                Intrinsics.checkNotNullParameter(resp, "resp");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get teen mode common settings success: ");
                sb.append(resp);
                ALog.i("TeenageSettingManager", StringBuilderCache.release(sb));
                if (resp.status_code == 0) {
                    ScreenTimeData timeSettings = resp.getTimeSettings();
                    if (timeSettings != null) {
                        TeenCommonSettings teenCommonSettings = new TeenCommonSettings();
                        teenCommonSettings.setTimeForWeekday(timeSettings.getTimeForWeekday());
                        teenCommonSettings.setTimeForWeekend(timeSettings.getTimeForWeekend());
                        teenCommonSettings.setUseLocalTimeZone(resp.getUseLocalTimeZone());
                        TeenCommonSettings teenCommonSettings2 = C1313710kBK.LIZ;
                        C1313710kBK.LIZ(teenCommonSettings);
                    }
                    Function1<TeenModeSettingResp, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(resp);
                    }
                    InterfaceC1313670kBG interfaceC1313670kBG2 = interfaceC1313670kBG;
                    if (interfaceC1313670kBG2 != null) {
                        interfaceC1313670kBG2.onSuccess();
                        return;
                    }
                    return;
                }
                InterfaceC1313670kBG interfaceC1313670kBG3 = interfaceC1313670kBG;
                if (interfaceC1313670kBG3 != null) {
                    interfaceC1313670kBG3.onFailed();
                }
                ApmAgent.monitorEvent("teen_compliance_page_event_v2", new JSONObject().put("get_minor_settings_fail", true), null, new JSONObject().put("message", resp.status_msg));
            }
        });
    }
}
