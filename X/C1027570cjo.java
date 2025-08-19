package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.ugc.aweme.ProductImagePriceInfo;
import com.ss.ugc.aweme.SpecialImageStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cjo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027570cjo {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String enterFrom, String actionType) {
        ProductImagePriceInfo productImagePriceInfo;
        String string;
        String str;
        Long creativeId;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (aweme == null) {
            return;
        }
        SpecialImageStruct specialImageStruct = aweme.specialImageInfo;
        String string2 = null;
        if (specialImageStruct != null) {
            productImagePriceInfo = specialImageStruct.productInfo;
        } else {
            productImagePriceInfo = null;
        }
        C1027580cjp c1027580cjp = new C1027580cjp();
        c1027580cjp.LJIILL = C1027220cjF.LIZIZ().getEcomImageClickFrame(aweme);
        c1027580cjp.LJIILLIIL = C1027220cjF.LIZIZ().getEcomTuwenGuideInfo(aweme);
        c1027580cjp.LJIIZILJ = C1027220cjF.LIZIZ().getEcomTuwenType(aweme);
        c1027580cjp.LJIILJJIL = C1027220cjF.LIZIZ().getEcomTuwenPostType(aweme);
        c1027580cjp.LJ = enterFrom;
        c1027580cjp.LJIJ = actionType;
        c1027580cjp.LJFF = aweme.getAuthorUid();
        c1027580cjp.LJI = aweme.getAid();
        c1027580cjp.LJII = String.valueOf(aweme.getFollowStatus());
        if (productImagePriceInfo != null) {
            string = Long.valueOf(productImagePriceInfo.productId).toString();
        } else {
            string = null;
        }
        c1027580cjp.LJIIJ = string;
        if (productImagePriceInfo != null) {
            str = productImagePriceInfo.commodityId;
        } else {
            str = null;
        }
        c1027580cjp.LJIIIIZZ = str;
        if (productImagePriceInfo != null) {
            string2 = Long.valueOf(productImagePriceInfo.commodityType).toString();
        }
        c1027580cjp.LJIIIZ = string2;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            c1027580cjp.LJIIJJI = String.valueOf(creativeId.longValue());
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null) {
            c1027580cjp.LJIIL = String.valueOf(awemeRawAdLIZIZ2.getAdType());
        }
        c1027580cjp.LJIILIIL = aweme.getRequestId();
        c1027580cjp.LJI();
    }
}
