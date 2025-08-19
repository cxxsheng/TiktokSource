package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.download.compliance.AppDownloaderComplianceConfig;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("apk_downloader_compliance_config")
/* renamed from: X.017G, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017G {

    @Group(isDefault = true)
    public static final AppDownloaderComplianceConfig LIZ = new AppDownloaderComplianceConfig(true, null);

    public static AppDownloaderComplianceConfig LIZ() {
        AppDownloaderComplianceConfig appDownloaderComplianceConfig;
        try {
            appDownloaderComplianceConfig = (AppDownloaderComplianceConfig) SettingsManager.getInstance().getValueSafely("apk_downloader_compliance_config", AppDownloaderComplianceConfig.class, LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.do.com6.app70", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (appDownloaderComplianceConfig != null) {
            return appDownloaderComplianceConfig;
        }
        Result.m1866constructorimpl(null);
        return LIZ;
    }
}
