package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.compliance.business.report.ab.HardAdVideoReportUrlSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0aRj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939480aRj {
    public static final String LIZ(Uri.Builder builder, Aweme aweme) {
        Long adId;
        Long creativeId;
        String logExtra;
        String str;
        String str2 = "";
        if (builder == null || aweme == null) {
            return "";
        }
        String queryParameter = builder.build().getQueryParameter("enter_method");
        if (queryParameter != null) {
            str2 = queryParameter;
        }
        Pair[] pairArr = new Pair[4];
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        Integer numValueOf = null;
        if (awemeRawAdLIZIZ != null) {
            adId = awemeRawAdLIZIZ.getAdId();
        } else {
            adId = null;
        }
        pairArr[0] = TuplesKt.to("adid", String.valueOf(adId));
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null) {
            creativeId = awemeRawAdLIZIZ2.getCreativeId();
        } else {
            creativeId = null;
        }
        pairArr[1] = TuplesKt.to("cid", String.valueOf(creativeId));
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null) {
            logExtra = awemeRawAdLIZIZ3.getLogExtra();
        } else {
            logExtra = null;
        }
        pairArr[2] = TuplesKt.to("log_extra", String.valueOf(logExtra));
        pairArr[3] = TuplesKt.to("enter_from", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ4 != null && awemeRawAdLIZIZ4.getReportAdType() != 0) {
            AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ5 != null) {
                numValueOf = Integer.valueOf(awemeRawAdLIZIZ5.getReportAdType());
            }
            mapMutableMapOf.put("report_ad_type", String.valueOf(numValueOf));
        }
        String str3 = (String) HardAdVideoReportUrlSettings.LIZ.getValue();
        if (Uri.parse(str3).getQuery() != null) {
            str = "&";
        } else {
            str = "?";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str3);
        sb.append(str);
        sb.append(builder.build().getEncodedQuery());
        return CommonAdUtilsKt.LIZ(StringBuilderCache.release(sb), mapMutableMapOf);
    }
}
