package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.plugin.autodownload.model.DownloadOnDemandStruct;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.015s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3197015s {
    public static DownloadOnDemandStruct LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Boolean] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        LIZIZ = ((Boolean) callScope.getCallResult().value).booleanValue();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Boolean.FALSE;
        }
        LIZJ = ((Boolean) callScope2.getCallResult().value).booleanValue();
    }

    public static DownloadOnDemandStruct LIZ() {
        try {
            if (!SettingsManager.getInstance().getBooleanValue("plugin_download_on_demand", false)) {
                C2319721FkN.LJI("download on-demand setting switch is closed", true);
                return null;
            }
            DownloadOnDemandStruct downloadOnDemandStruct = LIZ;
            if (downloadOnDemandStruct == null) {
                DownloadOnDemandStruct downloadOnDemandStruct2 = (DownloadOnDemandStruct) ABManager.getInstance().getValueSafely(true, "plugin_download_on_demand_experiment_low_device", 31744, DownloadOnDemandStruct.class, null);
                LIZ = downloadOnDemandStruct2;
                if (downloadOnDemandStruct2 == null) {
                    DownloadOnDemandStruct downloadOnDemandStruct3 = (DownloadOnDemandStruct) ABManager.getInstance().getValueSafely(true, "plugin_download_on_demand_experiment_mid_device", 31744, DownloadOnDemandStruct.class, null);
                    LIZ = downloadOnDemandStruct3;
                    if (downloadOnDemandStruct3 == null) {
                        DownloadOnDemandStruct downloadOnDemandStruct4 = (DownloadOnDemandStruct) ABManager.getInstance().getValueSafely(true, "plugin_download_on_demand_experiment_high_device", 31744, DownloadOnDemandStruct.class, null);
                        LIZ = downloadOnDemandStruct4;
                        return downloadOnDemandStruct4;
                    }
                    return downloadOnDemandStruct3;
                }
                return downloadOnDemandStruct2;
            }
            return downloadOnDemandStruct;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.aut16.ExperimentUtils", "gset", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
