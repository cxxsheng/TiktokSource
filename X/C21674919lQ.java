package X;

import android.util.Pair;
import com.bytedance.applog.IBDAccountCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.IBDAccount;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.common.applog.AppLog;
import com.ss.android.deviceregister.DeviceCategory;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.experiment.InitApplogOptExperiment;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.19lQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21674919lQ {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, java.lang.Boolean] */
    public final void LIZ() {
        boolean zLIZ;
        DeviceCategory deviceCategory;
        boolean z;
        AppLog.setActiveOnce(false);
        DeviceRegisterManager.setSharedStorageConfig(false, true);
        AppLog.setBDInstallInitHook(new InterfaceC21673219l9() { // from class: X.0IBm
            @Override // X.InterfaceC21673219l9
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC21673219l9
            public final void LIZ(C466060I9h c466060I9h) {
                if (c466060I9h != null) {
                    c466060I9h.LIZ = true;
                    c466060I9h.LIZIZ = false;
                }
            }
        });
        if (C937170aO0.LIZIZ().getBoolean("enable_app_log_get_uid_from_event", false)) {
            AppLog.setBDAccountCallback(new IBDAccountCallback() { // from class: X.0VMd
                @Override // com.bytedance.applog.IBDAccountCallback
                public final Pair<Integer, Long> getOdinUserInfo() {
                    try {
                        IBDAccount iBDAccountInstance = BDAccountDelegate.instance(AppContextManager.INSTANCE.getApplicationContext());
                        return new Pair<>(Integer.valueOf(iBDAccountInstance.LJFF()), Long.valueOf(iBDAccountInstance.getUserId()));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sta4.ConfigManagerInitAction$runWhenInit$2", "getOdinUserInfo", "java/lang/Throwable", ProfileManager.VERSION);
                        return new Pair<>(0, 0L);
                    }
                }
            });
            AppLog.setEnableEventUserId(true);
        }
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("applog_bpea_switch", "com/ss/android/ugc/aweme/experiment/BpeaApplogAB", "default", false)) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (InitApplogOptExperiment.LIZ() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                callResult.value = Boolean.valueOf(z);
            }
            AppLog.setSensitiveApiCallback(new C453570Hjk(AppContextManager.INSTANCE.getApplicationContext(), ((Boolean) callScope.getCallResult().value).booleanValue()));
            AppLog.setOpenBpea(true);
        }
        AppLog.setEnableKeepUserId(C385001Uv.LJ("ab_repo_cold_boot").LIZ("applog_user_id_fix", "com/ss/android/ugc/aweme/experiment/ApplogUserIDFixAb", "ExpGroup2", false));
        try {
            zLIZ = C385001Uv.LJ("ab_repo_cold_boot").LIZ("enable_tea_event_sampling", "com/ss/android/ugc/aweme/settings/EnableTeaEventSamplingSettings", "ExpGroup2", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sta4.con89", "ruwhin", "java/lang/Throwable", ProfileManager.VERSION);
            zLIZ = true;
        }
        AppLog.setEventSamplingEnable(zLIZ);
        AppLog.setEventFilterEnable(AppContextManager.INSTANCE.getApplicationContext(), C937170aO0.LIZIZ().getInt("enable_app_log_event_filter", 1));
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            deviceCategory = DeviceCategory.PAD;
        } else {
            deviceCategory = DeviceCategory.PHONE;
        }
        AppLog.setDeviceCategory(deviceCategory);
        int i = C937170aO0.LIZIZ().getInt("enable_applog_pack_misc_cpu_exception_fix", 0);
        if (i != 1) {
            if (i == 2) {
                AppLog.setAbortPackMiscIfException(true);
                AppLog.setExtendCursorWindowIfOverflow(true);
                return;
            }
            return;
        }
        AppLog.setAbortPackMiscIfException(true);
    }
}
