package X;

import com.ss.android.ugc.aweme.discover.commodity.pitaya.PitayaHelper;
import com.ss.android.ugc.aweme.discover.commodity.pitaya.model.InsertStatus;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0ZJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901830ZJi {
    public static List<Integer> LIZIZ;
    public static InterfaceC1183520gnL LIZLLL;
    public static InsertStatus LIZ = InsertStatus.UNKNOWN;
    public static int LIZJ = -1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public static void LIZJ(C0ZK6 c0zk6) {
        if (!C0UVT.LIZIZ() || c0zk6 == null) {
            return;
        }
        Object obj = C0UVT.LIZ().get("realtime_push_lock_position_item_result_type");
        ?? arrayList = C0UVT.LIZ;
        if (obj != null && (obj instanceof List)) {
            arrayList = new ArrayList();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(LIZLLL(17, it.next())));
            }
        }
        LIZIZ = arrayList;
        PitayaHelper.LIZ("aweme_ecom_search_interact_rec", c0zk6, LiveAudienceAvatarConfig.DEFAULT);
    }

    public static boolean LIZIZ(SearchAggregateCommodity searchAggregateCommodity) {
        Integer resultType;
        int iIntValue;
        Aweme aweme;
        Aweme aweme2;
        AwemeRawAd awemeRawAd;
        Aweme aweme3;
        Aweme aweme4;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme aweme5;
        AwemeRawAd awemeRawAdLIZIZ3;
        if (searchAggregateCommodity == null || (resultType = searchAggregateCommodity.getResultType()) == null) {
            return false;
        }
        resultType.intValue();
        List<Integer> listEmptyList = LIZIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Integer resultType2 = searchAggregateCommodity.getResultType();
        if (resultType2 != null) {
            iIntValue = resultType2.intValue();
        } else {
            iIntValue = -1;
        }
        if (!listEmptyList.contains(Integer.valueOf(iIntValue)) && (((aweme = searchAggregateCommodity.getAweme()) == null || AwemeRawAdExtensions.LIZIZ(aweme) == null || (aweme5 = searchAggregateCommodity.getAweme()) == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme5)) == null || awemeRawAdLIZIZ3.getAdStyleType() != 26 || !C861680XkR.LIZ()) && (((aweme2 = searchAggregateCommodity.getAweme()) == null || AwemeRawAdExtensions.LIZIZ(aweme2) == null || ((((aweme3 = searchAggregateCommodity.getAweme()) == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) == null || awemeRawAdLIZIZ2.getAdStyleType() != 25) && ((aweme4 = searchAggregateCommodity.getAweme()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4)) == null || awemeRawAdLIZIZ.getAdStyleType() != 27)) || !C861680XkR.LIZ())) && (searchAggregateCommodity.getAwemeRawAd() == null || (awemeRawAd = searchAggregateCommodity.getAwemeRawAd()) == null || awemeRawAd.getAdStyleType() != 29 || !C861680XkR.LIZ())))) {
            return false;
        }
        return true;
    }

    public static int LIZ(int i, Integer num) {
        int iIntValue;
        int i2 = C774680UKh.LIZ[LIZ.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    return i + iIntValue;
                }
                throw new NoWhenBranchMatchedException();
            }
            return i + 1;
        }
        return i;
    }

    public static int LIZLLL(int i, Object obj) {
        if (obj == null) {
            return i;
        }
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof Long) {
            return (int) ((Number) obj).longValue();
        }
        if (obj instanceof Float) {
            return (int) ((Number) obj).floatValue();
        }
        if (obj instanceof Double) {
            return (int) ((Number) obj).doubleValue();
        }
        if (!(obj instanceof String)) {
            return i;
        }
        return Integer.parseInt((String) obj);
    }
}
