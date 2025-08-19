package X;

import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.ImageExtend;
import com.bytedance.android.ec.model.response.anchorv3.Product3DEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.ProductArEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.ProductImageActivityStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLiveEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionReplayInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.ec.model.response.anchorv3.matchpurchase.CombinationJumpStruct;
import com.bytedance.android.ec.model.response.anchorv3.matchpurchase.CombinationStruct;
import com.bytedance.android.ec.model.response.anchorv3.matchpurchase.DetailArea;
import com.bytedance.android.ec.model.response.anchorv3.matchpurchase.HotArea;
import com.bytedance.android.ec.model.response.anchorv3.matchpurchase.ImageComponent;
import com.bytedance.android.ec.model.response.anchorv3.matchpurchase.Point;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.CombinationVO;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337770D5w {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final int LIZ(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1383228885:
                    if (str.equals("bottom")) {
                        return 3;
                    }
                    break;
                case 115029:
                    if (str.equals("top")) {
                        return 2;
                    }
                    break;
                case 3317767:
                    str.equals("left");
                    return 0;
                case 108511772:
                    if (str.equals("right")) {
                        return 1;
                    }
                    break;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.ArrayList] */
    public static C0D2E LIZIZ(PromotionProductStruct promotionProductStruct) {
        List<ECUrlModel> listEmptyList;
        C292260BQv c292260BQv;
        PromotionReplayInfo replayInfo;
        Product3DEntryStruct product3dEntry;
        ProductArEntryStruct productArEntry;
        PlayInfo playInfo;
        ProductImageActivityStruct imageActivity;
        PromotionVideoInfo productVideo;
        PromotionProductLiveEntryStruct liveEntry;
        ECUrlModel authorAvatar;
        String navLink;
        String authorName;
        PromotionProductLiveEntryStruct liveEntry2;
        ImageComponent combination;
        List listEmptyList2;
        List listEmptyList3;
        String text;
        Integer numValueOf;
        ECUrlModel image;
        ImageComponent combination2;
        CombinationStruct combinationStruct;
        ECUrlModel image2;
        String url;
        String strAppendOrReplaceParamsToSchema;
        List<HotArea> imageHotAreas;
        List<HotArea> imageHotAreas2;
        ECUrlModel icon;
        String text2;
        String subText;
        String url2;
        String productId;
        String direction;
        List<ImageExtend> imageExtend;
        Intrinsics.checkNotNullParameter(promotionProductStruct, "<this>");
        ArrayList arrayList = new ArrayList();
        String strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f118235);
        PromotionProductBaseStruct baseInfo = promotionProductStruct.getBaseInfo();
        if (baseInfo == null || (listEmptyList = baseInfo.getImages()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList.add(new C0CYD(strLIZJ, "picture", listEmptyList, null, null, null, 56));
        PromotionProductExtraStruct extraInfo = promotionProductStruct.getExtraInfo();
        ECUrlModel detailFrame = null;
        if (extraInfo != null && (imageExtend = extraInfo.getImageExtend()) != null && (!imageExtend.isEmpty())) {
            for (ImageExtend imageExtend2 : imageExtend) {
                arrayList.add(new C0CYD(imageExtend2.getLabel(), imageExtend2.getType(), imageExtend2.getImages(), null, null, null, 56));
            }
        }
        PromotionProductAuthorEntriesStruct entryInfo = promotionProductStruct.getEntryInfo();
        if (entryInfo != null) {
            entryInfo.getProduct3dEntry();
        }
        PromotionProductAuthorEntriesStruct entryInfo2 = promotionProductStruct.getEntryInfo();
        if (entryInfo2 != null) {
            entryInfo2.getProductArEntry();
        }
        PromotionProductExtraStruct extraInfo2 = promotionProductStruct.getExtraInfo();
        if (extraInfo2 != null && (combination = extraInfo2.getCombination()) != null) {
            CombinationStruct combinationStruct2 = combination.getCombinationStruct();
            String str = "";
            if (combinationStruct2 != null && (imageHotAreas2 = combinationStruct2.getImageHotAreas()) != null) {
                listEmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageHotAreas2, 10));
                for (HotArea hotArea : imageHotAreas2) {
                    DetailArea detailArea = hotArea.getDetailArea();
                    if (detailArea != null) {
                        icon = detailArea.getIcon();
                    } else {
                        icon = null;
                    }
                    DetailArea detailArea2 = hotArea.getDetailArea();
                    if (detailArea2 == null || (text2 = detailArea2.getText()) == null) {
                        text2 = "";
                    }
                    DetailArea detailArea3 = hotArea.getDetailArea();
                    if (detailArea3 == null || (subText = detailArea3.getSubText()) == null) {
                        subText = "";
                    }
                    DetailArea detailArea4 = hotArea.getDetailArea();
                    if (detailArea4 == null || (url2 = detailArea4.getUrl()) == null) {
                        url2 = "";
                    }
                    DetailArea detailArea5 = hotArea.getDetailArea();
                    if (detailArea5 != null) {
                        productId = detailArea5.getProductId();
                    } else {
                        productId = null;
                    }
                    DetailArea detailArea6 = hotArea.getDetailArea();
                    if (detailArea6 != null) {
                        direction = detailArea6.getDirection();
                    } else {
                        direction = null;
                    }
                    listEmptyList2.add(new C2261408mn(icon, text2, subText, url2, productId, LIZ(direction)));
                }
            } else {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            CombinationStruct combinationStruct3 = combination.getCombinationStruct();
            if (combinationStruct3 != null && (imageHotAreas = combinationStruct3.getImageHotAreas()) != null) {
                listEmptyList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageHotAreas, 10));
                Iterator it = imageHotAreas.iterator();
                while (it.hasNext()) {
                    Point point = ((HotArea) it.next()).getPoint();
                    if (point == null) {
                        point = new Point(0, 0);
                    }
                    listEmptyList3.add(point);
                }
            } else {
                listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
            }
            CombinationJumpStruct combinationJump = combination.getCombinationJump();
            if (combinationJump != null && (url = combinationJump.getUrl()) != null && (strAppendOrReplaceParamsToSchema = ECUrlUtil.INSTANCE.appendOrReplaceParamsToSchema(url, C337760D5v.LIZ)) != null) {
                str = strAppendOrReplaceParamsToSchema;
            }
            CombinationJumpStruct combinationJump2 = combination.getCombinationJump();
            if (combinationJump2 != null) {
                text = combinationJump2.getText();
            } else {
                text = null;
            }
            C2261908ms c2261908ms = new C2261908ms(str, text);
            CombinationStruct combinationStruct4 = combination.getCombinationStruct();
            if (combinationStruct4 != null && (image2 = combinationStruct4.getImage()) != null) {
                numValueOf = Integer.valueOf(image2.getHeight());
            } else {
                numValueOf = null;
            }
            CombinationVO combinationVO = new CombinationVO(C337620D5h.LJI(numValueOf), listEmptyList2, listEmptyList3, c2261908ms, false, false);
            String strLIZJ2 = C333640Cvn.LIZJ(R.string.__res_0x7f118237);
            PromotionProductExtraStruct extraInfo3 = promotionProductStruct.getExtraInfo();
            if (extraInfo3 != null && (combination2 = extraInfo3.getCombination()) != null && (combinationStruct = combination2.getCombinationStruct()) != null) {
                image = combinationStruct.getImage();
            } else {
                image = null;
            }
            arrayList.add(new C0CYD(strLIZJ2, "combination", CollectionsKt__CollectionsKt.listOfNotNull(image), null, combinationVO, null, 40));
        }
        PromotionProductAuthorEntriesStruct entryInfo3 = promotionProductStruct.getEntryInfo();
        if (entryInfo3 != null && (liveEntry = entryInfo3.getLiveEntry()) != null && Intrinsics.areEqual(liveEntry.getLiving(), Boolean.TRUE)) {
            PromotionProductAuthorEntriesStruct entryInfo4 = promotionProductStruct.getEntryInfo();
            if (entryInfo4 != null) {
                authorAvatar = entryInfo4.getAuthorAvatar();
            } else {
                authorAvatar = null;
            }
            PromotionProductAuthorEntriesStruct entryInfo5 = promotionProductStruct.getEntryInfo();
            if (entryInfo5 != null && (liveEntry2 = entryInfo5.getLiveEntry()) != null) {
                navLink = liveEntry2.getNavLink();
            } else {
                navLink = null;
            }
            PromotionProductAuthorEntriesStruct entryInfo6 = promotionProductStruct.getEntryInfo();
            if (entryInfo6 != null) {
                authorName = entryInfo6.getAuthorName();
            } else {
                authorName = null;
            }
            c292260BQv = new C292260BQv(authorAvatar, navLink, authorName);
        } else {
            c292260BQv = null;
        }
        PromotionProductExtraStruct extraInfo4 = promotionProductStruct.getExtraInfo();
        if (extraInfo4 != null) {
            replayInfo = extraInfo4.getReplayInfo();
        } else {
            replayInfo = null;
        }
        PromotionProductAuthorEntriesStruct entryInfo7 = promotionProductStruct.getEntryInfo();
        if (entryInfo7 != null) {
            product3dEntry = entryInfo7.getProduct3dEntry();
        } else {
            product3dEntry = null;
        }
        PromotionProductAuthorEntriesStruct entryInfo8 = promotionProductStruct.getEntryInfo();
        if (entryInfo8 != null) {
            productArEntry = entryInfo8.getProductArEntry();
        } else {
            productArEntry = null;
        }
        PromotionProductExtraStruct extraInfo5 = promotionProductStruct.getExtraInfo();
        if (extraInfo5 != null && (productVideo = extraInfo5.getProductVideo()) != null) {
            playInfo = new PlayInfo(productVideo.getMainUrl(), productVideo.getBackupUrl(), productVideo.getVideoId(), productVideo.getWidth(), productVideo.getHeight(), productVideo.getDuration(), productVideo.getPosterUrl(), false, true, false, false, false, null, false, 0L, null, null);
        } else {
            playInfo = null;
        }
        PromotionProductBaseStruct baseInfo2 = promotionProductStruct.getBaseInfo();
        if (baseInfo2 != null && (imageActivity = baseInfo2.getImageActivity()) != null) {
            detailFrame = imageActivity.getDetailFrame();
        }
        return new C0D2E(arrayList, c292260BQv, replayInfo, product3dEntry, productArEntry, playInfo, detailFrame);
    }
}
