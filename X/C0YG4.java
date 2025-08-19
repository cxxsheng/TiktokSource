package X;

import android.content.Context;
import android.widget.TextView;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.Coupon;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0YG4, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YG4 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZLLL(Aweme aweme) {
        C0YG3 c0yg3LLLLLZL;
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ.LLLLLZL()) != null) {
            return c0yg3LLLLLZL.getLiveRoomAnchorIdOuter(aweme);
        }
        return null;
    }

    @JvmStatic
    public static final Long LJFF(Aweme aweme) {
        C0YG3 c0yg3LLLLLZL;
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ.LLLLLZL()) != null) {
            return c0yg3LLLLLZL.getLiveRoomIdOuter(aweme);
        }
        return null;
    }

    public static boolean LJIIIIZZ(SearchAggregateCommodity searchAggregateCommodity) {
        AwemeRawAd awemeRawAd;
        AwemeRawAd awemeRawAd2;
        if (searchAggregateCommodity != null) {
            awemeRawAd = searchAggregateCommodity.getAwemeRawAd();
        } else {
            awemeRawAd = null;
        }
        if (awemeRawAd == null || searchAggregateCommodity == null || (awemeRawAd2 = searchAggregateCommodity.getAwemeRawAd()) == null || awemeRawAd2.getAdStyleType() != 29) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final long LJ(Aweme aweme) {
        Long lValueOf;
        C0YG3 c0yg3LLLLLZL;
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ.LLLLLZL()) != null) {
            lValueOf = Long.valueOf(c0yg3LLLLLZL.getLiveRoomAnchorIdLongOuter(aweme));
        } else {
            lValueOf = null;
        }
        Intrinsics.checkNotNull(lValueOf);
        return lValueOf.longValue();
    }

    public static boolean LJII(SearchAggregateCommodity searchAggregateCommodity) {
        Commodity commodity;
        List<Coupon> rights;
        if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (rights = commodity.getRights()) != null) {
            Iterator<T> it = rights.iterator();
            boolean z = false;
            while (it.hasNext()) {
                String impression = ((Coupon) it.next()).getImpression();
                if (impression != null && StringsKt__StringsKt.contains$default((CharSequence) impression, (CharSequence) "activity_id", false, 2, (Object) null)) {
                    z = true;
                }
            }
            if (z && LJIIIIZZ(searchAggregateCommodity)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJI(AwemeRawAd awemeRawAd, TextView adTag) {
        C0YG3 c0yg3LLLLLZL;
        Intrinsics.checkNotNullParameter(adTag, "adTag");
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ.LLLLLZL()) != null) {
            c0yg3LLLLLZL.handleBrandAdTag(awemeRawAd, adTag);
        }
    }

    public static JSONObject LIZ(Context context, ItemMobParam itemMobParam, AwemeRawAd awemeRawAd) {
        JSONObject jSONObjectConstructEntranceInfoParams;
        C0YG3 c0yg3LLLLLZL;
        Intrinsics.checkNotNullParameter(context, "context");
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ.LLLLLZL()) != null) {
            jSONObjectConstructEntranceInfoParams = c0yg3LLLLLZL.constructEntranceInfoParams(context, itemMobParam, awemeRawAd);
        } else {
            jSONObjectConstructEntranceInfoParams = null;
        }
        Intrinsics.checkNotNull(jSONObjectConstructEntranceInfoParams);
        return jSONObjectConstructEntranceInfoParams;
    }

    public static JSONObject LIZJ(Context context, ItemMobParam itemMobParam, AwemeRawAd awemeRawAd) {
        JSONObject jSONObjectConstructSearchParams;
        C0YG3 c0yg3LLLLLZL;
        Intrinsics.checkNotNullParameter(context, "context");
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ.LLLLLZL()) != null) {
            jSONObjectConstructSearchParams = c0yg3LLLLLZL.constructSearchParams(context, itemMobParam, awemeRawAd);
        } else {
            jSONObjectConstructSearchParams = null;
        }
        Intrinsics.checkNotNull(jSONObjectConstructSearchParams);
        return jSONObjectConstructSearchParams;
    }

    @JvmStatic
    public static final JSONObject LIZIZ(String str, AwemeRawAd awemeRawAd, String sourceMethod, String carrierSource) {
        C0YG3 c0yg3LLLLLZL;
        JSONObject jSONObjectConstructMetaEntranceInfoParamsForCommodity;
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        Intrinsics.checkNotNullParameter(carrierSource, "carrierSource");
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ.LLLLLZL()) != null && (jSONObjectConstructMetaEntranceInfoParamsForCommodity = c0yg3LLLLLZL.constructMetaEntranceInfoParamsForCommodity(str, awemeRawAd, sourceMethod, carrierSource)) != null) {
            return jSONObjectConstructMetaEntranceInfoParamsForCommodity;
        }
        return new JSONObject();
    }

    public static void LJIIJJI(Context context, ItemMobParam itemMobParam, AwemeRawAd awemeRawAd, String buttonType, String str) {
        C0YG3 c0yg3LLLLLZL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ.LLLLLZL()) != null) {
            c0yg3LLLLLZL.logSearchResultClickOuter(context, itemMobParam, awemeRawAd, buttonType, str);
        }
    }

    public static void LJIIIZ(Aweme aweme, String label, String str, int i, long j, int i2) {
        boolean z;
        boolean z2;
        C0YG3 c0yg3LLLLLZL;
        long j2 = j;
        int i3 = i;
        String refer = str;
        if ((i2 & 4) != 0) {
            refer = "";
        }
        if ((i2 & 8) != 0) {
            z = false;
        } else {
            z = true;
        }
        if ((i2 & 16) != 0) {
            i3 = 0;
        }
        if ((i2 & 32) != 0) {
            j2 = 0;
        }
        if ((i2 & 128) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ.LLLLLZL()) != null) {
            c0yg3LLLLLZL.logAdOuter(aweme, label, refer, z, i3, j2, false, z2);
        }
    }

    public static void LJIIJ(Aweme aweme, String label, String refer, boolean z, long j, Map map, int i) {
        boolean z2;
        AwemeRawAd awemeRawAdLIZIZ;
        C0YG3 c0yg3LLLLLZL;
        C0YG3 c0yg3LLLLLZL2;
        String string;
        Map map2 = map;
        String str = "";
        if ((i & 4) != 0) {
            refer = "";
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            j = 0;
        }
        String string2 = null;
        if ((i & 32) != 0) {
            map2 = null;
        }
        if ((i & 64) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAdLIZIZ, label, null);
            if (z) {
                if (StringUtilsKt.isNonNullOrEmpty(String.valueOf(LIZLLL(aweme)))) {
                    c19818112ZcLJ.LIZJ(String.valueOf(LIZLLL(aweme)), "anchor_id");
                }
                Long lLJFF = LJFF(aweme);
                if (lLJFF != null) {
                    string = lLJFF.toString();
                } else {
                    string = null;
                }
                if (StringUtilsKt.isNonNullOrEmpty(string)) {
                    Long lLJFF2 = LJFF(aweme);
                    if (lLJFF2 != null) {
                        string2 = lLJFF2.toString();
                    }
                    c19818112ZcLJ.LIZJ(string2, "room_id");
                }
            }
            if (StringUtilsKt.isNonNullOrEmpty(refer)) {
                c19818112ZcLJ.LIZLLL(refer, "refer");
            }
            if (j > 0) {
                c19818112ZcLJ.LIZLLL(Long.valueOf(j), "duration");
            }
            if (map2 != null) {
                c19818112ZcLJ.LIZ(map2);
            }
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            if (creativeIdStr != null) {
                str = creativeIdStr;
            }
            c19818112ZcLJ.LIZ(C21403418ij.LIZ(str));
            c19818112ZcLJ.LJIIIZ();
            if (z2) {
                if (Intrinsics.areEqual(label, "click")) {
                    ISearchService.LIZ.getClass();
                    ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
                    if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL2 = iSearchServiceLIZIZ.LLLLLZL()) != null) {
                        c0yg3LLLLLZL2.sendThirdLogOuter(awemeRawAdLIZIZ, true);
                    }
                }
                if (Intrinsics.areEqual(label, "show")) {
                    ISearchService.LIZ.getClass();
                    ISearchService iSearchServiceLIZIZ2 = ISearchService.Companion.LIZIZ();
                    if (iSearchServiceLIZIZ2 != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ2.LLLLLZL()) != null) {
                        c0yg3LLLLLZL.sendThirdLogOuter(awemeRawAdLIZIZ, false);
                    }
                }
            }
        }
    }
}
