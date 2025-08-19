package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.upload.DeviceInfoReporter;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@ABKey("preload_feed_download_params_opt_ab")
/* renamed from: X.0kFI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316170kFI {
    public static final int LIZ;

    static {
        int intValue = 1;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "preload_feed_download_params_opt_ab", 31744, 1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.PreloadFeedDownloadParamsOptAB", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }

    @JvmStatic
    public static final String LIZ() {
        JSONObject downloadModelInfo;
        int i = LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || (downloadModelInfo = AppDownloadServiceDelegate.LJIIL().getTTDownloader().getDownloadModelInfo()) == null) {
                    return "";
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(downloadModelInfo);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
            JSONObject jSONObjectReportWithoutSettings = DeviceInfoReporter.reportWithoutSettings();
            if (jSONObjectReportWithoutSettings == null) {
                return "";
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectReportWithoutSettings);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        }
        JSONObject downloadModelInfo2 = AppDownloadServiceDelegate.LJIIL().getTTDownloader().getDownloadModelInfo();
        if (downloadModelInfo2 == null) {
            return "";
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(downloadModelInfo2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
    }
}
