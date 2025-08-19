package X;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.193B, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C193B {
    public final AnonymousClass1939 LIZ;
    public final Aweme LIZIZ;
    public final Context LIZJ;
    public boolean LIZLLL;

    public final void LIZJ() {
        if (this.LIZ == null || this.LIZIZ == null) {
            return;
        }
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "click";
        anonymousClass1922.LIZJ = "card";
        anonymousClass1922.LIZJ(this.LIZIZ);
        Map<String, ? extends Object> adExtraData = LIZ(this.LIZIZ);
        Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
        anonymousClass1922.LJIIJ = adExtraData;
        LIZIZ(anonymousClass1922.LIZLLL());
    }

    public final void LIZLLL() {
        Aweme aweme;
        AnonymousClass1939 anonymousClass1939 = this.LIZ;
        if (anonymousClass1939 == null || (aweme = this.LIZIZ) == null || this.LIZLLL) {
            return;
        }
        String strLIZJ = anonymousClass1939.LIZJ(aweme);
        long jLJIILIIL = this.LIZ.LJIILIIL(this.LIZIZ);
        Map<String, ? extends Object> adExtraData = LIZ(this.LIZIZ);
        if (!TextUtils.isEmpty("")) {
            ((HashMap) adExtraData).put("form_type", "");
        }
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "close";
        anonymousClass1922.LIZJ = "card";
        anonymousClass1922.LIZJ(this.LIZIZ);
        anonymousClass1922.LIZIZ(strLIZJ);
        anonymousClass1922.LJIIIIZZ = jLJIILIIL;
        Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
        anonymousClass1922.LJIIJ = adExtraData;
        LIZIZ(anonymousClass1922.LIZLLL());
    }

    public static Map LIZ(Aweme aweme) {
        int cardType;
        HashMap map = new HashMap();
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            CardStruct cardStructLIZIZ = AnonymousClass1938.LIZIZ(aweme);
            if (cardStructLIZIZ != null) {
                if (AnonymousClass1938.LJII(cardStructLIZIZ.getCardUrl())) {
                    map.put("sub_refer", "feed_lynx_cardloki");
                }
                cardType = cardStructLIZIZ.getCardType();
            } else {
                cardType = 0;
            }
            map.put("card_type_int", Integer.valueOf(cardType));
        }
        return map;
    }

    public final void LIZIZ(C215245195k c215245195k) {
        AwemeRawAd awemeRawAdLIZIZ;
        Map<String, CardStruct> cardInfos;
        String str;
        UrlModel trackUrlList;
        AnonymousClass1939 anonymousClass1939 = this.LIZ;
        if (anonymousClass1939 == null) {
            return;
        }
        anonymousClass1939.LIZLLL(this.LIZJ, c215245195k);
        AnonymousClass1939 anonymousClass19392 = this.LIZ;
        if (anonymousClass19392 != null && anonymousClass19392.LIZ(c215245195k.LIZ) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(c215245195k.LIZ)) != null) {
            String str2 = c215245195k.LIZIZ;
            if (Intrinsics.areEqual(str2, "click")) {
                if (AdCardDependManager.LIZIZ.LIZ() != null) {
                    anonymousClass19392.LJJIIZ(awemeRawAdLIZIZ);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(str2, "othershow") || (cardInfos = awemeRawAdLIZIZ.getCardInfos()) == null) {
                return;
            }
            String str3 = c215245195k.LIZJ;
            TextUtils.equals(str3, "card");
            if (TextUtils.equals(str3, "coupon")) {
                str = "4";
            } else {
                str = "3";
            }
            if (!cardInfos.containsKey(str)) {
                return;
            }
            CardStruct cardStruct = cardInfos.get(str);
            if (cardStruct != null) {
                trackUrlList = cardStruct.getTrackUrlList();
            } else {
                trackUrlList = null;
            }
            anonymousClass19392.LJJIJIL(trackUrlList, c215245195k.LIZ);
        }
    }

    public C193B(AnonymousClass1939 anonymousClass1939, Aweme aweme, Context context) {
        this.LIZ = anonymousClass1939;
        this.LIZIZ = aweme;
        this.LIZJ = context;
    }
}
