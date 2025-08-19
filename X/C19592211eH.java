package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11eH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19592211eH implements C0YUB {
    public final void LIZLLL(AwemeRawAd awemeRawAd, String str) {
        C19592311eI.LIZ("function_click", awemeRawAd, str, "result_ad");
    }

    public final boolean LIZ(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null || str.length() == 0) {
            return false;
        }
        DownloadInfo downloadInfo = TTDownloader.inst(context).getDownloadInfo(str);
        if (downloadInfo == null || downloadInfo.getStatus() == 0) {
            return true;
        }
        return false;
    }

    public final void LJFF(String str, String str2, String str3) {
        C19592311eI.LIZIZ("permission_click", str, str2, str3);
    }

    public final void LJII(String str, String str2, String str3) {
        C19592311eI.LIZIZ("policy_click", str, str2, str3);
    }

    public final void LJ(AwemeRawAd awemeRawAd, String str, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C19592311eI.LIZ("permission_click", awemeRawAd, str, tag);
    }

    public final void LJI(AwemeRawAd awemeRawAd, String str, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C19592311eI.LIZ("policy_click", awemeRawAd, str, tag);
    }

    public final void LJIIIIZZ(AwemeRawAd awemeRawAd, String str, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C19592311eI.LIZ("record_click", awemeRawAd, str, tag);
    }

    public final void LIZIZ(AwemeRawAd awemeRawAd, String str, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C19818112Zc c19818112ZcLIZIZ = C19818012Zb.LIZIZ(tag, "download_start_click", awemeRawAd, null, Boolean.FALSE, null);
        c19818112ZcLIZIZ.LIZLLL("download_compliance_info", "refer");
        c19818112ZcLIZIZ.LIZJ(str, "text");
        c19818112ZcLIZIZ.LJIIIZ();
    }

    public final void LIZJ(String str, String str2, String str3) {
        boolean z;
        String str4 = str2;
        if (str4 != null && str4.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && !Intrinsics.areEqual(str4, "0")) {
            if (str4 == null) {
                str4 = "";
            }
            C19818112Zc c19818112ZcLIZJ = C19818012Zb.LIZJ("landing_ad", "download_start_click", str4, str3, "0", null, Boolean.FALSE, null);
            c19818112ZcLIZJ.LIZLLL("download_compliance_info", "refer");
            c19818112ZcLIZJ.LIZJ(str, "text");
            c19818112ZcLIZJ.LJIIIZ();
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tag", "landing_ad");
        linkedHashMap.put("log_extra", str3);
        linkedHashMap.put("refer", "download_compliance_info");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("text", str);
        linkedHashMap.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("download_start_click", linkedHashMap, "com.ss.android.ugc.aweme.commercialize.log.DownloadComplianceMoniterUtil", "com.ss.android.ugc.aweme.commercialize.log.DownloadComplianceMoniterUtil", "logDownloadStart", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
