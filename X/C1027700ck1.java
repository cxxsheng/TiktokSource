package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.ugc.aweme.ProductImagePriceInfo;
import com.ss.ugc.aweme.ProductTagInteractionStickerStruct;
import com.ss.ugc.aweme.SpecialImageStruct;
import com.ss.ugc.aweme.TagBean;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ck1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027700ck1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, TagBean bean) {
        String str;
        String str2;
        int adType;
        ProductImagePriceInfo productImagePriceInfo;
        AwemeRawAd awemeRawAdLIZIZ;
        Long creativeId;
        ProductTagInteractionStickerStruct productTagInteractionStickerStruct;
        Intrinsics.checkNotNullParameter(bean, "bean");
        if (aweme == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        String ecomTuwenType = C1027220cjF.LIZIZ().getEcomTuwenType(aweme);
        if (ecomTuwenType != null) {
            eventMapBuilderNewBuilder.appendParam("ecom_tuwen_type", ecomTuwenType);
        }
        String ecomTuwenGuideInfo = C1027220cjF.LIZIZ().getEcomTuwenGuideInfo(aweme);
        if (ecomTuwenGuideInfo != null) {
            eventMapBuilderNewBuilder.appendParam("ecom_tuwen_guide_info", ecomTuwenGuideInfo);
        }
        String ecomTuwenPostType = C1027220cjF.LIZIZ().getEcomTuwenPostType(aweme);
        if (ecomTuwenPostType != null) {
            eventMapBuilderNewBuilder.appendParam("ecom_tuwen_post_type", ecomTuwenPostType);
        }
        TagInteractionStickerStruct tagInteractStruct = bean.getTagInteractStruct();
        String string = null;
        if (tagInteractStruct != null) {
            str = tagInteractStruct.title;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("product_label_name", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", bean.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("follow_status", aweme.getFollowStatus());
        TagInteractionStickerStruct tagInteractStruct2 = bean.getTagInteractStruct();
        if (tagInteractStruct2 != null && (productTagInteractionStickerStruct = tagInteractStruct2.productTag) != null) {
            str2 = productTagInteractionStickerStruct.productId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("product_id", str2);
        if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            eventMapBuilderNewBuilder.appendParam("cid", String.valueOf(creativeId.longValue()));
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null) {
            adType = awemeRawAdLIZIZ2.getAdType();
        } else {
            adType = 0;
        }
        eventMapBuilderNewBuilder.appendParam("ad_type", adType);
        eventMapBuilderNewBuilder.appendParam("request_id", aweme.getRequestId());
        eventMapBuilderNewBuilder.appendParam("ecom_entrance_form", "video_cart_tag");
        SpecialImageStruct specialImageStruct = aweme.specialImageInfo;
        if (specialImageStruct != null && (productImagePriceInfo = specialImageStruct.productInfo) != null) {
            string = Long.valueOf(productImagePriceInfo.anchorType).toString();
        }
        eventMapBuilderNewBuilder.appendParam("anchor_type", string);
        eventMapBuilderNewBuilder.appendParam("aweme_type", String.valueOf(aweme.getAwemeType()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_product_label_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.photos.ProductTagMobHelper", "com.ss.android.ugc.aweme.feed.quick.presenter.photos.ProductTagMobHelper", "logTagShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/ugc/aweme/TagBean;)V", "0");
    }
}
