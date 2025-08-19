package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LimitFreeStruct;
import com.ss.ugc.aweme.MarketingInfo;
import com.ss.ugc.aweme.PayInfo;
import com.ss.ugc.aweme.RelatedVideoStruct;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.09Dz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2379609Dz {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZJ(Aweme aweme) {
        EntertainmentProductStruct entertainmentProductStruct;
        if (aweme != null) {
            entertainmentProductStruct = aweme.entertainmentProductInfo;
        } else {
            entertainmentProductStruct = null;
        }
        return LIZLLL(entertainmentProductStruct);
    }

    @JvmStatic
    public static final HashMap<String, String> LJFF(Aweme aweme) {
        HashMap<String, String> map = new HashMap<>();
        map.putAll(LJ(aweme));
        return map;
    }

    public static String LIZLLL(EntertainmentProductStruct entertainmentProductStruct) {
        MarketingInfo marketingInfo;
        LimitFreeStruct limitFreeStruct;
        if (entertainmentProductStruct != null && (marketingInfo = entertainmentProductStruct.marketInfo) != null && (limitFreeStruct = marketingInfo.limitFree) != null && limitFreeStruct.inFree) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @JvmStatic
    public static final String LJI(Aweme aweme) {
        Integer numValueOf;
        if (aweme != null) {
            numValueOf = Integer.valueOf(C1695730u7U.LJIIJJI(aweme));
        } else {
            numValueOf = null;
        }
        return String.valueOf(numValueOf);
    }

    @JvmStatic
    public static final Map<String, String> LIZ(RelatedVideoStruct relatedVideo) {
        Intrinsics.checkNotNullParameter(relatedVideo, "relatedVideo");
        try {
            Map<String, String> map = (Map) C09E0.LIZ().fromJson(relatedVideo.extra, new TypeToken<Map<String, ? extends String>>() { // from class: X.0885
            }.getType());
            if (map == null) {
                return new LinkedHashMap();
            }
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.rel20", "gfebarmp", "java/lang/Exception", ProfileManager.VERSION);
            return new LinkedHashMap();
        }
    }

    @JvmStatic
    public static final Map<String, Object> LIZIZ(RelatedVideoStruct relatedVideo) {
        Intrinsics.checkNotNullParameter(relatedVideo, "relatedVideo");
        try {
            Map<String, Object> map = (Map) C09E0.LIZ().fromJson(relatedVideo.extra, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Te
            }.getType());
            if (map == null) {
                return new LinkedHashMap();
            }
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.rel20", "gfebarp", "java/lang/Exception", ProfileManager.VERSION);
            return new LinkedHashMap();
        }
    }

    @JvmStatic
    public static final Map<String, String> LJ(Aweme aweme) {
        String str;
        EpisodeInfoStructNew episodeInfoStructNew;
        PayInfo payInfo;
        String str2;
        PayInfo payInfo2;
        EpisodeInfoStructNew episodeInfoStructNew2;
        PayInfo payInfo3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (aweme != null) {
            String strLJJI = C1695730u7U.LJJI(aweme);
            if ((!StringsKt__StringsKt.isBlank(strLJJI)) && strLJJI != null) {
                linkedHashMap.put("group_id", strLJJI);
            }
            String strLJIIZILJ = C1695730u7U.LJIIZILJ(aweme);
            if ((!StringsKt__StringsKt.isBlank(strLJIIZILJ)) && strLJIIZILJ != null) {
                linkedHashMap.put("album_id", strLJIIZILJ);
            }
            String strLJIJJLI = C1695730u7U.LJIJJLI(aweme);
            if ((!StringsKt__StringsKt.isBlank(strLJIJJLI)) && strLJIJJLI != null) {
                linkedHashMap.put("episode_id", strLJIJJLI);
            }
            Long lValueOf = Long.valueOf(C1695730u7U.LJJ(aweme));
            if (lValueOf.longValue() != -1) {
                linkedHashMap.put("episode_type", String.valueOf(lValueOf.longValue()));
            }
            Integer numValueOf = Integer.valueOf(C1695730u7U.LJJIFFI(aweme));
            if (numValueOf.intValue() != -1) {
                linkedHashMap.put("group_source", String.valueOf(numValueOf.intValue()));
            }
            linkedHashMap.put("payment_type", LJI(aweme));
            linkedHashMap.put("lv_payment_status", C1695730u7U.LJIIJ(aweme));
            linkedHashMap.put("free_type", LIZJ(aweme));
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (episodeInfoStructNew2 = lVideoBriefStruct.episodeInfo) != null && (payInfo3 = episodeInfoStructNew2.payInfo) != null && payInfo3.useCoupon) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_lvideo_tickets", str);
            LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
            if (lVideoBriefStruct2 != null && (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) != null && (payInfo = episodeInfoStructNew.payInfo) != null && payInfo.useCoupon) {
                EpisodeInfoStructNew episodeInfoStructNew3 = lVideoBriefStruct2.episodeInfo;
                if (episodeInfoStructNew3 == null || (payInfo2 = episodeInfoStructNew3.payInfo) == null || (str2 = payInfo2.couponMetaNo) == null) {
                    str2 = "";
                }
                linkedHashMap.put("ticket_id", str2);
            }
        }
        return linkedHashMap;
    }
}
