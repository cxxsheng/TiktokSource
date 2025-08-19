package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.widget.bottomsearch.AdLiveSearchBottomBarSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import org.json.JSONTokener;

/* renamed from: X.0a7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927180a7t {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        String nickname;
        String str = "";
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return "";
        }
        String strValueOf = String.valueOf(awemeRawAdLIZIZ.getCustomerId());
        String videoId = awemeRawAdLIZIZ.getVideoId();
        if (videoId == null) {
            videoId = "";
        }
        String strValueOf2 = String.valueOf(awemeRawAdLIZIZ.pricingType);
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("customer_id", strValueOf);
        pairArr[1] = TuplesKt.to("video_id", videoId);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        pairArr[2] = TuplesKt.to("aweme_id", aid);
        pairArr[3] = TuplesKt.to("c_id", awemeRawAdLIZIZ.getCreativeIdStr());
        pairArr[4] = TuplesKt.to("channel_id", "94349584030");
        pairArr[5] = TuplesKt.to("pricing_type", strValueOf2);
        pairArr[6] = TuplesKt.to("ad_title", aweme.getDesc());
        User author = aweme.getAuthor();
        if (author != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        pairArr[7] = TuplesKt.to("nickname", nickname);
        pairArr[8] = TuplesKt.to("ad_source_type", Integer.valueOf(awemeRawAdLIZIZ.getAdSourceType()));
        pairArr[9] = TuplesKt.to("is_double_stock", Integer.valueOf(awemeRawAdLIZIZ.isDoubleStock() ? 1 : 0));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null) {
            mapMutableMapOf.put("anchor_type", anchorInfo.getType());
            if (StringExtKt.isNotNullOrEmpty(anchorInfo.getTitle())) {
                mapMutableMapOf.put("anchor_title", anchorInfo.getTitle());
            }
            try {
                String extra = anchorInfo.getExtra();
                if (extra == null) {
                    extra = "";
                }
                Object objNextValue = new JSONTokener(extra).nextValue();
                if (objNextValue instanceof JSONObject) {
                    String strOptString = ((JSONObject) objNextValue).optString(MiPushMessage.KEY_TITLE);
                    if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                        mapMutableMapOf.put("anchor_extra_title", strOptString);
                    }
                }
                String logExtra = anchorInfo.getLogExtra();
                if (logExtra != null) {
                    str = logExtra;
                }
                Object objNextValue2 = new JSONTokener(str).nextValue();
                if (objNextValue2 instanceof JSONObject) {
                    String strOptString2 = ((JSONObject) objNextValue2).optString("anchor_title");
                    if (StringExtKt.isNotNullOrEmpty(strOptString2)) {
                        mapMutableMapOf.put("anchor_log_extra", strOptString2);
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.w.bot7.adp10", "pen2p", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mapMutableMapOf));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static boolean LIZ(AbstractC925730a5Y whWidget, Aweme aweme) {
        Intrinsics.checkNotNullParameter(whWidget, "whWidget");
        if (whWidget.d == null) {
            return false;
        }
        return LIZIZ(aweme, whWidget.Eh().j);
    }

    public static boolean LIZIZ(Aweme aweme, String str) {
        String[] strArrLIZIZ;
        if (aweme == null || !aweme.isAd() || str == null || str.length() == 0) {
            return false;
        }
        C925480a59 c925480a59 = (C925480a59) AdLiveSearchBottomBarSetting.LIZIZ.getValue();
        if (!c925480a59.LIZ() || (strArrLIZIZ = c925480a59.LIZIZ()) == null || !ArraysKt___ArraysKt.contains(strArrLIZIZ, str)) {
            return false;
        }
        return true;
    }
}
