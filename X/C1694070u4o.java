package X;

import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0u4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694070u4o {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme, Integer num) {
        String str;
        if (num != null) {
            if (num.intValue() == VideoType.LONG_VIDEO.getType()) {
                return "lvideo";
            }
            if (num.intValue() == VideoType.MIX.getType()) {
                return "mix";
            }
            if (num.intValue() == VideoType.SERIES.getType()) {
                return "series";
            }
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        if (aweme != null) {
            if (aweme.isCopyRightLongVideo()) {
                return "lvideo";
            }
            MixStruct mixInfo = aweme.getMixInfo();
            if (mixInfo != null && (str = mixInfo.mixId) != null && str.length() > 0) {
                return "mix";
            }
            if (aweme.isSeriesAweme()) {
                return "series";
            }
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        return "unknown";
    }

    public static void LIZIZ(C1693640u47 result, Aweme aweme, String str) {
        String aid;
        int i;
        EntertainmentProductStruct entertainmentProductStruct;
        String str2;
        Intrinsics.checkNotNullParameter(result, "result");
        Pair[] pairArr = new Pair[4];
        String str3 = "";
        if (str == null) {
            str = "";
        }
        int i2 = 0;
        pairArr[0] = TuplesKt.to("enter_from", str);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        pairArr[1] = TuplesKt.to("aweme_id", aid);
        pairArr[2] = TuplesKt.to("business_scene", LIZ(aweme, Integer.valueOf(result.LIZJ)));
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme));
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        int i3 = 3;
        pairArr[3] = TuplesKt.to("logid", strLIZIZ);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (!C1697760uAl.LIZIZ.LJIIZILJ(aweme)) {
            mapHashMapOf.put("error_desc", "上报前检查 付费视频&非限免 失败");
            LJ(mapHashMapOf, 0, 0, 0);
            return;
        }
        if (result.LIZ == PayStatus.FAILURE.getType()) {
            if (aweme != null && (entertainmentProductStruct = aweme.entertainmentProductInfo) != null && (str2 = entertainmentProductStruct.buySchema) != null) {
                str3 = str2;
            }
            mapHashMapOf.put("buy_schema", str3);
            mapHashMapOf.put("error_desc", "支付失败");
            i = 102;
            i2 = 1;
        } else {
            mapHashMapOf.put("error_desc", "用户取消");
            i = 105;
            i3 = 0;
        }
        LJ(mapHashMapOf, i2, i, i3);
    }

    public static void LJ(HashMap monitorExtra, int i, int i2, int i3) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorExtra, "monitorExtra");
        JSONObject jSONObject = new JSONObject(monitorExtra);
        jSONObject.put("status", i);
        jSONObject.put("error_code", i2);
        jSONObject.put(PushMessageHelper.ERROR_TYPE, i3);
        ApmAgent.monitorEvent("entertainment_pay_status", jSONObject, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(boolean r7, java.lang.Boolean r8, com.ss.android.ugc.aweme.feed.model.Aweme r9, java.lang.Throwable r10, com.ss.android.ugc.aweme.feed.model.Aweme r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1694070u4o.LIZJ(boolean, java.lang.Boolean, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Throwable, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):void");
    }
}
