package X;

import android.net.Uri;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.commercialize.settings.QianChuanAdBtmSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* renamed from: X.0qkp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566360qkp {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(String str) {
        if (str == null) {
            return "c964228.d0";
        }
        switch (str.hashCode()) {
            case -1545039107:
                str.equals("support_area");
                return "c964228.d0";
            case -1377687758:
                if (!str.equals("button")) {
                    return "c964228.d0";
                }
                return "c964228.d16000";
            case 114075:
                if (!str.equals("sow")) {
                    return "c964228.d0";
                }
                return "c964228.d951695";
            case 3373707:
                if (!str.equals("name")) {
                    return "c964228.d0";
                }
                return "c964228.d711023";
            case 3452485:
                if (!str.equals("pull")) {
                    return "c964228.d0";
                }
                return "c964228.d327581";
            case 93819220:
                if (!str.equals("blank")) {
                    return "c964228.d0";
                }
                return "c964228.d557326";
            case 106642994:
                if (!str.equals(UGCMonitor.TYPE_PHOTO)) {
                    return "c964228.d0";
                }
                return "c964228.d325861";
            default:
                return "c964228.d0";
        }
    }

    public static String LIZIZ(AwemeRawAd awemeRawAd, String str, String str2) {
        AwemeAdData awemeAdData;
        AwemeAdData awemeAdData2;
        AwemeAdData awemeAdData3;
        if (str2 != null && str2.length() != 0 && str != null && str.length() != 0 && ((Boolean) QianChuanAdBtmSetting.LIZ.getValue()).booleanValue() && awemeRawAd != null && (awemeRawAd.getSystemOrigin() == 12 || awemeRawAd.getOriginalSystemOrigin() == 12 || (((awemeAdData = awemeRawAd.adData) != null && awemeAdData.getSystemOrigin() == 12) || (((awemeAdData2 = awemeRawAd.adData) != null && awemeAdData2.getOriginalSystemOrigin() == 12) || awemeRawAd.isUseGoodsDetail() || ((awemeAdData3 = awemeRawAd.adData) != null && awemeAdData3.getUseGoodsDetail()))))) {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter("source_btm_token", str2);
            return builderBuildUpon.build().toString();
        }
        return str;
    }

    public static void LIZ(String str, String str2, Aweme aweme, C1554520qRj c1554520qRj) {
        AwemeRawAd awemeRawAdLIZIZ;
        C1554600qRr c1554600qRr;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        String strLIZIZ = LIZIZ(awemeRawAdLIZIZ, str, str2);
        if (strLIZIZ != null && strLIZIZ.length() != 0 && (c1554600qRr = c1554520qRj.LIZJ) != null) {
            c1554600qRr.LIZ(strLIZIZ);
        }
    }
}
