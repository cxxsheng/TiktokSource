package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECCommentVideo;
import com.bytedance.android.ec.model.response.PromotionCommentTagsDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentPhotoDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentTagsStruct;
import com.bytedance.android.ec.model.response.PromotionShopCommentProductCard;
import com.bytedance.android.ec.model.response.ShowOrderInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentStatStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentTagStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15WU, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15WU {
    public static final List<StatTagItem> LIZ(PromotionCommentTagsDTO promotionCommentTagsDTO) {
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(promotionCommentTagsDTO, "<this>");
        List<PromotionProductCommentStatStruct> stats = promotionCommentTagsDTO.getStats();
        if (stats != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(stats, 10));
            int i = 0;
            for (Object obj : stats) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                PromotionProductCommentStatStruct promotionProductCommentStatStruct = (PromotionProductCommentStatStruct) obj;
                Long id = promotionProductCommentStatStruct.getId();
                if (id != null) {
                    jLongValue = id.longValue();
                } else {
                    jLongValue = 0;
                }
                Long count = promotionProductCommentStatStruct.getCount();
                if (count != null) {
                    jLongValue2 = count.longValue();
                } else {
                    jLongValue2 = 0;
                }
                String title = promotionProductCommentStatStruct.getTitle();
                if (title == null) {
                    title = "";
                }
                String caption = promotionProductCommentStatStruct.getCaption();
                if (caption == null) {
                    caption = "";
                }
                arrayList.add(new StatTagItem(jLongValue, jLongValue2, title, caption, -2L, true, "", 0L));
                i = i2;
            }
            List<StatTagItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList != null) {
                return mutableList;
            }
        }
        return new ArrayList();
    }

    public static final List<StatTagItem> LIZIZ(PromotionCommentTagsDTO promotionCommentTagsDTO) {
        long jLongValue;
        String strValueOf;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        Intrinsics.checkNotNullParameter(promotionCommentTagsDTO, "<this>");
        List<PromotionProductCommentTagStruct> tags = promotionCommentTagsDTO.getTags();
        if (tags != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tags, 10));
            int i = 0;
            for (Object obj : tags) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                PromotionProductCommentTagStruct promotionProductCommentTagStruct = (PromotionProductCommentTagStruct) obj;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(promotionProductCommentTagStruct.getTagName());
                sb.append(' ');
                Long countNumber = promotionProductCommentTagStruct.getCountNumber();
                long jLongValue5 = 0;
                if (countNumber != null) {
                    jLongValue = countNumber.longValue();
                } else {
                    jLongValue = 0;
                }
                float f = jLongValue;
                if (jLongValue >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    f += 0.5f;
                }
                if (jLongValue >= 100000000) {
                    DecimalFormat decimalFormat = new DecimalFormat("0.0");
                    decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
                    strValueOf = C333640Cvn.LIZLLL(R.string.__res_0x7f11177e, decimalFormat.format(Float.valueOf(f / 1.0E8f)));
                } else if (jLongValue >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    DecimalFormat decimalFormat2 = new DecimalFormat("0.0");
                    decimalFormat2.setRoundingMode(RoundingMode.HALF_UP);
                    strValueOf = C333640Cvn.LIZLLL(R.string.__res_0x7f111780, decimalFormat2.format(Float.valueOf(f / 10000.0f)));
                } else {
                    strValueOf = String.valueOf(jLongValue);
                }
                sb.append(strValueOf);
                String strRelease = StringBuilderCache.release(sb);
                Long id = promotionProductCommentTagStruct.getId();
                if (id != null) {
                    jLongValue2 = id.longValue();
                } else {
                    jLongValue2 = 0;
                }
                Long countNumber2 = promotionProductCommentTagStruct.getCountNumber();
                if (countNumber2 != null) {
                    jLongValue3 = countNumber2.longValue();
                } else {
                    jLongValue3 = 0;
                }
                String tagName = promotionProductCommentTagStruct.getTagName();
                if (tagName == null) {
                    tagName = "";
                }
                Long sentiment = promotionProductCommentTagStruct.getSentiment();
                if (sentiment != null) {
                    jLongValue4 = sentiment.longValue();
                } else {
                    jLongValue4 = -2;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(promotionProductCommentTagStruct.getTagName());
                sb2.append(' ');
                Long countNumber3 = promotionProductCommentTagStruct.getCountNumber();
                if (countNumber3 != null) {
                    jLongValue5 = countNumber3.longValue();
                }
                sb2.append(jLongValue5);
                arrayList.add(new StatTagItem(jLongValue2, jLongValue3, strRelease, tagName, jLongValue4, false, StringBuilderCache.release(sb2), promotionProductCommentTagStruct.getTagVersion()));
                i = i2;
            }
            List<StatTagItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList != null) {
                return mutableList;
            }
        }
        return new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    public static final CommentNodeVO LIZJ(PromotionProductCommentDTO promotionProductCommentDTO, boolean z, int i, int i2, String str) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        boolean zBooleanValue;
        C0DQ4 c0dq4;
        List listEmptyList;
        boolean zBooleanValue2;
        Intrinsics.checkNotNullParameter(promotionProductCommentDTO, "<this>");
        Long id = promotionProductCommentDTO.getId();
        long jLongValue5 = 0;
        if (id != null) {
            jLongValue = id.longValue();
        } else {
            jLongValue = 0;
        }
        Long productId = promotionProductCommentDTO.getProductId();
        if (productId != null) {
            jLongValue2 = productId.longValue();
        } else {
            jLongValue2 = 0;
        }
        Long orderId = promotionProductCommentDTO.getOrderId();
        if (orderId != null) {
            jLongValue3 = orderId.longValue();
        } else {
            jLongValue3 = 0;
        }
        String content = promotionProductCommentDTO.getContent();
        String str2 = "";
        if (content == null) {
            content = "";
        }
        String shopReply = promotionProductCommentDTO.getShopReply();
        if (shopReply == null) {
            shopReply = "";
        }
        String commentTime = promotionProductCommentDTO.getCommentTime();
        if (commentTime == null) {
            commentTime = "";
        }
        Long rank = promotionProductCommentDTO.getRank();
        if (rank != null) {
            jLongValue4 = rank.longValue();
        } else {
            jLongValue4 = 0;
        }
        String sku = promotionProductCommentDTO.getSku();
        if (sku == null) {
            sku = "";
        }
        String shopDescription = promotionProductCommentDTO.getShopDescription();
        String userName = promotionProductCommentDTO.getUserName();
        if (userName == null) {
            userName = "";
        }
        ECUrlModel userAvatar = promotionProductCommentDTO.getUserAvatar();
        if (userAvatar == null) {
            userAvatar = new ECUrlModel();
        }
        Long likes = promotionProductCommentDTO.getLikes();
        if (likes != null) {
            jLongValue5 = likes.longValue();
        }
        Boolean liked = promotionProductCommentDTO.getLiked();
        if (liked != null) {
            zBooleanValue = liked.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Boolean consed = promotionProductCommentDTO.getConsed();
        List<PromotionVideoInfo> videos = promotionProductCommentDTO.getVideos();
        List<ECCommentVideo> videosV2 = promotionProductCommentDTO.getVideosV2();
        List<PromotionProductCommentPhotoDTO> photos = promotionProductCommentDTO.getPhotos();
        List<PromotionProductCommentAppendDTO> appends = promotionProductCommentDTO.getAppends();
        PromotionShopCommentProductCard productCard = promotionProductCommentDTO.getProductCard();
        if (productCard != null) {
            c0dq4 = new C0DQ4(productCard.getProductId(), productCard.getIcon(), productCard.getTitle(), productCard.getPrice(), productCard.getStatusText(), productCard.getGoodRatio());
        } else {
            c0dq4 = null;
        }
        List<PromotionProductCommentTagsStruct> tags = promotionProductCommentDTO.getTags();
        if (tags != null) {
            listEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tags, 10));
            for (PromotionProductCommentTagsStruct promotionProductCommentTagsStruct : tags) {
                listEmptyList.add(new C359090Dvk(promotionProductCommentTagsStruct.getTagType(), promotionProductCommentTagsStruct.getTagText(), promotionProductCommentTagsStruct.getTagIcon()));
            }
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ECUrlModel rankTypeIcon = promotionProductCommentDTO.getRankTypeIcon();
        String browseCount = promotionProductCommentDTO.getBrowseCount();
        if (browseCount == null) {
            browseCount = "";
        }
        ShowOrderInfo showOrderInfo = promotionProductCommentDTO.getShowOrderInfo();
        Boolean boolIsAnonymous = promotionProductCommentDTO.isAnonymous();
        if (boolIsAnonymous != null) {
            zBooleanValue2 = boolIsAnonymous.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        String userPageSchema = promotionProductCommentDTO.getUserPageSchema();
        if (userPageSchema != null) {
            str2 = userPageSchema;
        }
        return new CommentNodeVO(jLongValue, jLongValue2, jLongValue3, content, shopReply, commentTime, jLongValue4, sku, shopDescription, userName, userAvatar, jLongValue5, zBooleanValue, consed, false, videos, videosV2, photos, appends, c0dq4, listEmptyList, rankTypeIcon, browseCount, zBooleanValue2, str2, showOrderInfo, z, i2, i, promotionProductCommentDTO.getLowQualityType(), str, promotionProductCommentDTO.getRankType(), promotionProductCommentDTO.getHighlights(), promotionProductCommentDTO.getLogMap(), null, promotionProductCommentDTO.getMoreActions(), promotionProductCommentDTO.isAuthor(), promotionProductCommentDTO.getReplyData(), promotionProductCommentDTO.isSelected());
    }
}
