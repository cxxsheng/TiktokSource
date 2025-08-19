package X;

import android.content.Context;
import com.bytedance.android.ec.model.response.ECCommentVideo;
import com.bytedance.android.ec.model.response.ExtendTag;
import com.bytedance.android.ec.model.response.LynxCellData;
import com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentPhotoDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.api.SliceDataTypeEnum;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15SK, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15SK {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static List LJII(List oldMediaList) {
        List<AbstractC20568415Tr> list;
        Intrinsics.checkNotNullParameter(oldMediaList, "oldMediaList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : oldMediaList) {
            if (obj instanceof AbstractC20568415Tr) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            if (i % 3 == 0) {
                arrayList2.add(new C15SP(new ArrayList()));
            }
            int i2 = i / 3;
            if (i2 < arrayList2.size() && (list = ((C15SP) arrayList2.get(i2)).a) != 0) {
                list.add(arrayList.get(i));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : oldMediaList) {
            if (!(obj2 instanceof AbstractC20568415Tr)) {
                arrayList3.add(obj2);
            } else if (!z) {
                arrayList3.addAll(arrayList2);
                z = true;
            }
        }
        return arrayList3;
    }

    public static List LJI(List commentList) {
        int size;
        int size2;
        int size3;
        int size4;
        ECCommentVideo eCCommentVideo;
        ECCommentVideo eCCommentVideo2;
        Intrinsics.checkNotNullParameter(commentList, "commentList");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : commentList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0DU7 c0du7 = (C0DU7) obj;
            if ((c0du7 instanceof C15SL) && ((C15SL) c0du7).a.getType() == SliceDataTypeEnum.TYPE_TAB_CARD.getType()) {
                arrayList.add(c0du7);
            }
            if ((c0du7 instanceof C20566015St) && i <= 1) {
                arrayList.add(c0du7);
            }
            if ((c0du7 instanceof C20566115Su) && i <= 2) {
                arrayList.add(c0du7);
            }
            if (c0du7 instanceof CommentNodeVO) {
                CommentNodeVO commentNodeVO = (CommentNodeVO) c0du7;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                List<PromotionVideoInfo> videoInfo = commentNodeVO.getVideoInfo();
                if (videoInfo != null) {
                    size = videoInfo.size();
                } else {
                    size = 0;
                }
                List<PromotionProductCommentPhotoDTO> imagesInfos = commentNodeVO.getImagesInfos();
                if (imagesInfos != null) {
                    size2 = imagesInfos.size();
                } else {
                    size2 = 0;
                }
                List<PromotionVideoInfo> videoInfo2 = commentNodeVO.getVideoInfo();
                if (videoInfo2 != null) {
                    int i3 = 0;
                    for (Object obj2 : videoInfo2) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        PromotionVideoInfo promotionVideoInfo = (PromotionVideoInfo) obj2;
                        long id = commentNodeVO.getId();
                        List<ECCommentVideo> videoInfoV2 = commentNodeVO.getVideoInfoV2();
                        if (videoInfoV2 != null) {
                            eCCommentVideo2 = (ECCommentVideo) CollectionsKt___CollectionsKt.getOrNull(videoInfoV2, i3);
                        } else {
                            eCCommentVideo2 = null;
                        }
                        arrayList2.add(new C15TE(promotionVideoInfo, id, commentNodeVO, false, i3, size, size2, i2, eCCommentVideo2));
                        i3 = i4;
                    }
                }
                List<PromotionProductCommentPhotoDTO> imagesInfos2 = commentNodeVO.getImagesInfos();
                if (imagesInfos2 != null) {
                    int i5 = 0;
                    for (Object obj3 : imagesInfos2) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        arrayList3.add(new C15TF((PromotionProductCommentPhotoDTO) obj3, commentNodeVO.getId(), commentNodeVO, false, arrayList2.size() + i5, size, size2, i2));
                        i5 = i6;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    arrayList.addAll(arrayList2);
                }
                if (!arrayList3.isEmpty()) {
                    arrayList.addAll(arrayList3);
                }
                List<PromotionProductCommentAppendDTO> appendComment = commentNodeVO.getAppendComment();
                if (appendComment != null) {
                    for (PromotionProductCommentAppendDTO promotionProductCommentAppendDTO : appendComment) {
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        List<PromotionVideoInfo> videos = promotionProductCommentAppendDTO.getVideos();
                        if (videos != null) {
                            size3 = videos.size();
                        } else {
                            size3 = 0;
                        }
                        List<PromotionProductCommentPhotoDTO> photos = promotionProductCommentAppendDTO.getPhotos();
                        if (photos != null) {
                            size4 = photos.size();
                        } else {
                            size4 = 0;
                        }
                        List<PromotionVideoInfo> videos2 = promotionProductCommentAppendDTO.getVideos();
                        if (videos2 != null) {
                            int i7 = 0;
                            for (Object obj4 : videos2) {
                                int i8 = i7 + 1;
                                if (i7 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                PromotionVideoInfo promotionVideoInfo2 = (PromotionVideoInfo) obj4;
                                long id2 = commentNodeVO.getId();
                                List<ECCommentVideo> videosV2 = promotionProductCommentAppendDTO.getVideosV2();
                                if (videosV2 != null) {
                                    eCCommentVideo = (ECCommentVideo) CollectionsKt___CollectionsKt.getOrNull(videosV2, i7);
                                } else {
                                    eCCommentVideo = null;
                                }
                                arrayList4.add(new C15TE(promotionVideoInfo2, id2, commentNodeVO, true, i7, size3, size4, i2, eCCommentVideo));
                                i7 = i8;
                            }
                        }
                        List<PromotionProductCommentPhotoDTO> photos2 = promotionProductCommentAppendDTO.getPhotos();
                        if (photos2 != null) {
                            int i9 = 0;
                            for (Object obj5 : photos2) {
                                int i10 = i9 + 1;
                                if (i9 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                arrayList5.add(new C15TF((PromotionProductCommentPhotoDTO) obj5, commentNodeVO.getId(), commentNodeVO, true, arrayList4.size() + i9, size3, size4, i2));
                                i9 = i10;
                            }
                        }
                        if (!arrayList4.isEmpty()) {
                            arrayList.addAll(arrayList4);
                        }
                        if (!arrayList5.isEmpty()) {
                            arrayList.addAll(arrayList5);
                        }
                    }
                }
            }
            if (c0du7 instanceof C20565815Sr) {
                arrayList.add(c0du7);
            }
            if (c0du7 instanceof C15SS) {
                arrayList.add(c0du7);
            }
            i = i2;
        }
        return arrayList;
    }

    public static List LIZJ(List commentList, PromotionProductCommentSurveyDTO surveyV2) {
        Intrinsics.checkNotNullParameter(commentList, "commentList");
        Intrinsics.checkNotNullParameter(surveyV2, "surveyV2");
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (Object obj : commentList) {
            int i4 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (obj instanceof CommentNodeVO) {
                i3++;
                if (i3 == 10) {
                    ((ArrayList) commentList).add(i4, new C15RE(surveyV2));
                    return commentList;
                }
                i = i2;
            }
            i2 = i4;
        }
        if (i != 0) {
            ((ArrayList) commentList).add(i + 1, new C15RE(surveyV2));
        }
        return commentList;
    }

    public static void LIZ(LynxCellData lynxCellData, CommentParams commentParams, String str) {
        long jLongValue;
        Long productMinPrice;
        Map<String, String> extraData = lynxCellData.getExtraData();
        if (extraData == null) {
            extraData = new LinkedHashMap<>();
        }
        if (!extraData.containsKey("product_price")) {
            if (commentParams != null && (productMinPrice = commentParams.getProductMinPrice()) != null) {
                jLongValue = productMinPrice.longValue();
            } else {
                jLongValue = 0;
            }
            extraData.put("product_price", String.valueOf(jLongValue));
        }
        if (str.length() > 0) {
            str = str.substring(0, str.length() - 1);
            Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
        }
        if (!extraData.containsKey("comment_ids")) {
            extraData.put("comment_ids", str);
        }
        lynxCellData.setExtraData(extraData);
    }

    public static List LIZIZ(List commentList, LynxCellData npsData, CommentParams commentParams) {
        Intrinsics.checkNotNullParameter(commentList, "commentList");
        Intrinsics.checkNotNullParameter(npsData, "npsData");
        int i = 0;
        String strRelease = "";
        int i2 = 0;
        int i3 = 0;
        for (Object obj : commentList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0DU7 c0du7 = (C0DU7) obj;
            if (c0du7 instanceof CommentNodeVO) {
                i2++;
                if (i2 == 10) {
                    LIZ(npsData, commentParams, strRelease);
                    commentList.add(i4, new C0DU5(npsData, null));
                    return commentList;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(((CommentNodeVO) c0du7).getId());
                sb.append(',');
                strRelease = StringBuilderCache.release(sb);
                i = i3;
            }
            i3 = i4;
        }
        if (i > 0) {
            LIZ(npsData, commentParams, strRelease);
            commentList.add(i + 1, new C0DU5(npsData, null));
        }
        return commentList;
    }

    public static List LIZLLL(C15Q7 c15q7, List commentList, StatTagItem checkedStat) {
        Intrinsics.checkNotNullParameter(commentList, "commentList");
        Intrinsics.checkNotNullParameter(checkedStat, "checkedStat");
        ArrayList arrayList = new ArrayList();
        if (checkedStat.isStat() && checkedStat.getCount() == 0) {
            arrayList.add(new C15T5(null, false));
            return arrayList;
        }
        Iterator it = commentList.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next() instanceof CommentNodeVO) {
                    break;
                }
            } else {
                if (!commentList.isEmpty()) {
                    Iterator it2 = commentList.iterator();
                    while (it2.hasNext()) {
                        C0DU7 c0du7 = (C0DU7) it2.next();
                        if (c0du7 instanceof C20565815Sr) {
                            arrayList.add(new C15T5((C20565815Sr) c0du7, true));
                            return arrayList;
                        }
                    }
                    arrayList.add(new C15T5(null, false));
                    return arrayList;
                }
                if ((c15q7 == null || c15q7.LIZLLL.isEmpty()) && commentList.isEmpty()) {
                    arrayList.add(new C15T5(null, false));
                    return arrayList;
                }
            }
        }
        return null;
    }

    public static C20565815Sr LJ(Context context, C15SI c15si, C15Q7 c15q7, InterfaceC20565515So viewModel, List commentList, boolean z, long j, boolean z2) {
        Long lValueOf;
        boolean z3;
        ExtendTag extendTag;
        Integer counter;
        ExtendTag extendTag2;
        Integer counter2;
        Long lValueOf2;
        boolean z4;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(commentList, "commentList");
        ExtendTag extendTag3 = null;
        Integer numValueOf = null;
        if (context == null) {
            return null;
        }
        if (c15si != null) {
            if (c15si.LJ == 0) {
                return null;
            }
            if (c15si.LJ > 0) {
                String productId = viewModel.getProductId();
                if (productId != null) {
                    lValueOf2 = Long.valueOf(Long.parseLong(productId));
                } else {
                    lValueOf2 = null;
                }
                StatTagItem statTagItemLJIIIZ = viewModel.LJIIIZ();
                StatTagItem statTagItemLJIJ = viewModel.LJIJ();
                if (commentList.isEmpty()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ExtendTag extendTag4 = new ExtendTag();
                if (c15si != null) {
                    numValueOf = Integer.valueOf(c15si.LJ);
                }
                extendTag4.setCounter(numValueOf);
                return C15SG.LIZ(context, lValueOf2, statTagItemLJIIIZ, statTagItemLJIJ, z4, extendTag4, viewModel.LJJJJIZL(), z, j, z2);
            }
        }
        if ((c15q7 != null && (extendTag2 = c15q7.LJ) != null && (counter2 = extendTag2.getCounter()) != null && counter2.intValue() == 0) || c15si == null || c15si.LJ != -1 || (c15q7 != null && (extendTag = c15q7.LJ) != null && (counter = extendTag.getCounter()) != null && counter.intValue() == -1)) {
            return null;
        }
        String productId2 = viewModel.getProductId();
        if (productId2 != null) {
            lValueOf = Long.valueOf(Long.parseLong(productId2));
        } else {
            lValueOf = null;
        }
        StatTagItem statTagItemLJIIIZ2 = viewModel.LJIIIZ();
        StatTagItem statTagItemLJIJ2 = viewModel.LJIJ();
        if (commentList.isEmpty()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (c15q7 != null) {
            extendTag3 = c15q7.LJ;
        }
        return C15SG.LIZ(context, lValueOf, statTagItemLJIIIZ2, statTagItemLJIJ2, z3, extendTag3, viewModel.LJJJJIZL(), z, j, z2);
    }
}
