package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.util.AdChargeMonitor;
import com.ss.android.ugc.aweme.playlet.lynx_payment.ContentType;
import com.ss.android.ugc.aweme.playlet.lynx_payment.CustomCode;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0u7y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696030u7y {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String awemeId, ApiServerException error, String str) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(error, "error");
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(awemeId);
        if (awemeById != null && C1694520u5X.LIZIZ.LJIIJJI(awemeById)) {
            if (str2 == null) {
                str2 = "";
            }
            String seriesId = awemeById.getSeriesId();
            Intrinsics.checkNotNullExpressionValue(seriesId, "getSeriesId(...)");
            int errorCode = error.getErrorCode();
            String errorMsg = error.getErrorMsg();
            if (errorMsg == null || errorMsg.length() <= 0) {
                errorMsg = "series 多集 doMonitorRefreshFail";
            }
            AdChargeMonitor.LIZ(102, errorCode, awemeById, str2, seriesId, errorMsg, C1079690e5s.LIZJ(error));
        }
    }

    public static void LIZ(String str, CustomCode customCode, Aweme aweme, ApiServerException apiServerException, String str2) {
        String value;
        int i;
        Integer numValueOf;
        String str3 = "content_video_payment_process_in_detail_monitor";
        String str4 = "content_video_payment_process_in_feed_monitor";
        if (apiServerException == null) {
            if (customCode != null) {
                if (Intrinsics.areEqual(str, "playlet")) {
                    str3 = "content_video_payment_process_in_feed_monitor";
                } else if (!Intrinsics.areEqual(str, "playlet_detail")) {
                    str3 = "content_payment_process_in_single_video_monitor";
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("content_type", ContentType.SERIES.getValue());
                jSONObject.put("error_code", customCode.getKey());
                if (customCode == CustomCode.ERROR_102) {
                    String value2 = customCode.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(value2);
                    if (aweme != null) {
                        numValueOf = Integer.valueOf(aweme.getSeriesPaidStatus());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    value = StringBuilderCache.release(sb);
                } else {
                    value = customCode.getValue();
                }
                jSONObject.put("error_desc", value);
                CustomCode customCode2 = CustomCode.SUCCESS;
                int i2 = 0;
                if (customCode == customCode2) {
                    i = 0;
                } else {
                    i = 3;
                }
                jSONObject.put(PushMessageHelper.ERROR_TYPE, i);
                if (customCode != customCode2) {
                    i2 = 1;
                }
                jSONObject.put("status", i2);
                jSONObject.put("logid", str2);
                jSONObject.put("enter_from", str);
                ApmAgent.monitorEvent(str3, jSONObject, null, null);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "playlet")) {
            if (Intrinsics.areEqual(str, "playlet_detail")) {
                str4 = "content_video_payment_process_in_detail_monitor";
            } else {
                str4 = "content_payment_process_in_single_video_monitor";
            }
        }
        C2178271A6s.LJ(str4, apiServerException, str2, str, 0, null, ContentType.SERIES.getValue(), 48);
    }
}
