package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979850bUq {
    public static C979860bUr LIZ(JSONObject cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        C979860bUr c979860bUr = new C979860bUr();
        c979860bUr.LIZ = cardInfo.optString("feed_type");
        cardInfo.optString("feed_list_id");
        c979860bUr.LIZIZ = cardInfo.optString("show_order");
        c979860bUr.LIZJ = cardInfo.optString("outer_card_id");
        c979860bUr.LIZLLL = cardInfo.optString("recommend_info");
        return c979860bUr;
    }
}
