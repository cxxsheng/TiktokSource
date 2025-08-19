package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.settings.EnterpriseTransformLayoutDownloadPermitSetting;
import kotlin.jvm.JvmStatic;

@SettingsKey("enterprise_transform_layout_download_permit_settings")
/* renamed from: X.10Tm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19293910Tm {
    static {
        new C19293910Tm();
    }

    @JvmStatic
    public static final int LIZ() {
        Integer callScene;
        int iIntValue = 0;
        try {
            EnterpriseTransformLayoutDownloadPermitSetting enterpriseTransformLayoutDownloadPermitSetting = (EnterpriseTransformLayoutDownloadPermitSetting) SettingsManager.getInstance().getValueSafely("enterprise_transform_layout_download_permit_settings", EnterpriseTransformLayoutDownloadPermitSetting.class, null);
            if (enterpriseTransformLayoutDownloadPermitSetting != null && (callScene = enterpriseTransformLayoutDownloadPermitSetting.getCallScene()) != null) {
                iIntValue = callScene.intValue();
                return iIntValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.set1.ent24", "gcalsce", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return iIntValue;
    }

    @JvmStatic
    public static final int LIZIZ() {
        Integer ignoreInterceptor;
        int iIntValue = 1;
        try {
            EnterpriseTransformLayoutDownloadPermitSetting enterpriseTransformLayoutDownloadPermitSetting = (EnterpriseTransformLayoutDownloadPermitSetting) SettingsManager.getInstance().getValueSafely("enterprise_transform_layout_download_permit_settings", EnterpriseTransformLayoutDownloadPermitSetting.class, null);
            if (enterpriseTransformLayoutDownloadPermitSetting != null && (ignoreInterceptor = enterpriseTransformLayoutDownloadPermitSetting.getIgnoreInterceptor()) != null) {
                iIntValue = ignoreInterceptor.intValue();
                return iIntValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.set1.ent24", "gigint5", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return iIntValue;
    }

    @JvmStatic
    public static final int LIZJ() {
        Integer numIsAds;
        int iIntValue = 1;
        try {
            EnterpriseTransformLayoutDownloadPermitSetting enterpriseTransformLayoutDownloadPermitSetting = (EnterpriseTransformLayoutDownloadPermitSetting) SettingsManager.getInstance().getValueSafely("enterprise_transform_layout_download_permit_settings", EnterpriseTransformLayoutDownloadPermitSetting.class, null);
            if (enterpriseTransformLayoutDownloadPermitSetting != null && (numIsAds = enterpriseTransformLayoutDownloadPermitSetting.isAds()) != null) {
                iIntValue = numIsAds.intValue();
                return iIntValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.set1.ent24", "gisads", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return iIntValue;
    }
}
