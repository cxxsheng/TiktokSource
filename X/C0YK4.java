package X;

import com.ss.android.ugc.aweme.discover.model.CardProtocolTypeInfo;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.PriceCouponBgInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchShopWindowControlInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YK4, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YK4 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL(Integer num) {
        if (num != null && 4 == num.intValue()) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(SearchAggregateCommodity searchAggregateCommodity) {
        String cardType;
        SearchShopWindowControlInfo controlInfo;
        CardProtocolTypeInfo cardProtocolTypeInfo;
        if (searchAggregateCommodity != null && (controlInfo = searchAggregateCommodity.getControlInfo()) != null && (cardProtocolTypeInfo = controlInfo.getCardProtocolTypeInfo()) != null) {
            cardType = cardProtocolTypeInfo.getCardType();
        } else {
            cardType = null;
        }
        return Intrinsics.areEqual(cardType, "new_people");
    }

    public static boolean LIZIZ(SearchAggregateCommodity searchAggregateCommodity) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Commodity commodity = searchAggregateCommodity.getCommodity();
        if (commodity != null && commodity.getPriceAreaInfo() != null) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(SearchAggregateCommodity searchAggregateCommodity) {
        PriceCouponBgInfo priceBackgroundImage;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Commodity commodity = searchAggregateCommodity.getCommodity();
        if (commodity != null && (priceBackgroundImage = commodity.getPriceBackgroundImage()) != null && priceBackgroundImage.getBackgroundImage() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0228  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(android.content.Context r26, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r27, java.lang.String r28, com.ss.android.ugc.aweme.search.mob.ItemMobParam r29, org.json.JSONObject r30, java.lang.String r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YK4.LJ(android.content.Context, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, java.lang.String, com.ss.android.ugc.aweme.search.mob.ItemMobParam, org.json.JSONObject, java.lang.String, java.lang.String):void");
    }
}
