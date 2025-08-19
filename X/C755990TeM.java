package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.BrandTagInteractionStickerStruct;
import com.ss.ugc.aweme.CustomTagInteractionStickerStruct;
import com.ss.ugc.aweme.PoiTagInteractionStickerStruct;
import com.ss.ugc.aweme.ProductTagInteractionStickerStruct;
import com.ss.ugc.aweme.ShootPositionTagInteractionStickerStruct;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import com.ss.ugc.aweme.UserTagInteractionStickerStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TeM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755990TeM {
    public static final void LIZLLL(EventMapBuilder eventMapBuilder, InterfaceC744940T3x model) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        model.sp(eventMapBuilder);
    }

    public static final void LIZIZ(VideoPublishEditModel model, EventMapBuilder paramsBuilder) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        if (model.isImageEditMode()) {
            LIZJ(model.getMainBusinessContext(), model.getImageAlbumData().getImageAlbumItems(), paramsBuilder);
        }
    }

    public static final void LIZ(VideoPublishEditModel model, EventMapBuilder paramsBuilder) {
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        List<ImageEditBean> imageAlbumItems = model.getImageAlbumData().getImageAlbumItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : imageAlbumItems) {
            ImageEditBean imageEditBean = (ImageEditBean) obj;
            if (imageEditBean.getWidth() == 0 || imageEditBean.getHeight() == 0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ImageEditBean imageEditBean2 = (ImageEditBean) it.next();
            int[] iArrLIZLLL = C540660L2f.LIZLLL(imageEditBean2.getEditPath());
            if (iArrLIZLLL != null) {
                imageEditBean2.setWidth(iArrLIZLLL[0]);
                imageEditBean2.setHeight(iArrLIZLLL[1]);
            }
        }
        List<ImageEditBean> imageAlbumItems2 = model.getImageAlbumData().getImageAlbumItems();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems2, 10));
        Iterator<T> it2 = imageAlbumItems2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ImageEditBean) it2.next()).getImageAdjustInfo());
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : mutableList) {
            ImageAdjustInfo imageAdjustInfo = (ImageAdjustInfo) obj2;
            if (imageAdjustInfo != null && imageAdjustInfo.getSelectedIndex() != 0) {
                arrayList3.add(obj2);
            }
        }
        paramsBuilder.appendParam("change_photo_ratio_cnt", arrayList3.size());
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : mutableList) {
            ImageAdjustInfo imageAdjustInfo2 = (ImageAdjustInfo) obj3;
            if (imageAdjustInfo2 != null && imageAdjustInfo2.isScale()) {
                arrayList4.add(obj3);
            }
        }
        paramsBuilder.appendParam("pinch_photo_cnt", arrayList4.size());
        Iterator it3 = mutableList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next = it3.next();
            ImageAdjustInfo imageAdjustInfo3 = (ImageAdjustInfo) next;
            if (imageAdjustInfo3 != null && !imageAdjustInfo3.isInit()) {
                if (next != null) {
                    str = ProfileManager.VERSION;
                }
            }
        }
        str = "0";
        paramsBuilder.appendParam("is_cut_photo", str);
        paramsBuilder.appendParam("pic_ratio", C2268221DjV.LIZ().LJIIZILJ().LJIJI(model.getImageAlbumData().getImageAlbumItems()));
    }

    public static final <T> void LIZJ(MainBusinessContext mainBusinessContext, List<? extends T> medias, EventMapBuilder eventMapBuilder) {
        List<InteractStickerStruct> listLJIIJJI;
        Integer numValueOf;
        CustomTagInteractionStickerStruct customTagInteractionStickerStruct;
        Comparable comparable;
        UserTagInteractionStickerStruct userTagInteractionStickerStruct;
        PoiTagInteractionStickerStruct poiTagInteractionStickerStruct;
        ProductTagInteractionStickerStruct productTagInteractionStickerStruct;
        BrandTagInteractionStickerStruct brandTagInteractionStickerStruct;
        ShootPositionTagInteractionStickerStruct shootPositionTagInteractionStickerStruct;
        Intrinsics.checkNotNullParameter(medias, "medias");
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        if (mainBusinessContext != null && (listLJIIJJI = C0TMS.LJIIJJI(mainBusinessContext, 19, InteractTrackPage.TRACK_PAGE_EDIT)) != null) {
            HashMap map = new HashMap();
            Iterator<T> it = medias.iterator();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (it.hasNext()) {
                it.next();
                int i8 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Integer numValueOf2 = Integer.valueOf(i8);
                ArrayList arrayList = new ArrayList();
                for (T t2 : listLJIIJJI) {
                    Integer num = ((InteractStickerStruct) t2).imageIndex;
                    if (num != null && num.intValue() == i) {
                        arrayList.add(t2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    InteractStickerStruct interactStickerStruct = (InteractStickerStruct) it2.next();
                    TagInteractionStickerStruct tagInteractionStickerStruct = interactStickerStruct.tagInteraction;
                    if (tagInteractionStickerStruct != null) {
                        numValueOf = Integer.valueOf(tagInteractionStickerStruct.type);
                    } else {
                        numValueOf = null;
                    }
                    int iLJI = C0G0D.LJI(numValueOf);
                    if (iLJI != 1) {
                        if (iLJI != 2) {
                            if (iLJI != 3) {
                                if (iLJI != 4) {
                                    if (iLJI != 5) {
                                        if (iLJI != 8) {
                                            comparable = -1;
                                        } else {
                                            i7++;
                                            TagInteractionStickerStruct tagInteractionStickerStruct2 = interactStickerStruct.tagInteraction;
                                            if (tagInteractionStickerStruct2 != null && (shootPositionTagInteractionStickerStruct = tagInteractionStickerStruct2.shootPositionTag) != null) {
                                                comparable = shootPositionTagInteractionStickerStruct.shootPositionId;
                                            } else {
                                                comparable = null;
                                            }
                                        }
                                    } else {
                                        i5++;
                                        TagInteractionStickerStruct tagInteractionStickerStruct3 = interactStickerStruct.tagInteraction;
                                        if (tagInteractionStickerStruct3 != null) {
                                            brandTagInteractionStickerStruct = tagInteractionStickerStruct3.brandTag;
                                        } else {
                                            brandTagInteractionStickerStruct = null;
                                        }
                                        Intrinsics.checkNotNull(brandTagInteractionStickerStruct);
                                        comparable = brandTagInteractionStickerStruct.brandId;
                                    }
                                } else {
                                    i4++;
                                    TagInteractionStickerStruct tagInteractionStickerStruct4 = interactStickerStruct.tagInteraction;
                                    if (tagInteractionStickerStruct4 != null) {
                                        productTagInteractionStickerStruct = tagInteractionStickerStruct4.productTag;
                                    } else {
                                        productTagInteractionStickerStruct = null;
                                    }
                                    Intrinsics.checkNotNull(productTagInteractionStickerStruct);
                                    comparable = productTagInteractionStickerStruct.productId;
                                }
                            } else {
                                i3++;
                                TagInteractionStickerStruct tagInteractionStickerStruct5 = interactStickerStruct.tagInteraction;
                                if (tagInteractionStickerStruct5 != null) {
                                    poiTagInteractionStickerStruct = tagInteractionStickerStruct5.poiTag;
                                } else {
                                    poiTagInteractionStickerStruct = null;
                                }
                                Intrinsics.checkNotNull(poiTagInteractionStickerStruct);
                                comparable = poiTagInteractionStickerStruct.poiId;
                            }
                        } else {
                            i2++;
                            TagInteractionStickerStruct tagInteractionStickerStruct6 = interactStickerStruct.tagInteraction;
                            if (tagInteractionStickerStruct6 != null) {
                                userTagInteractionStickerStruct = tagInteractionStickerStruct6.userTag;
                            } else {
                                userTagInteractionStickerStruct = null;
                            }
                            Intrinsics.checkNotNull(userTagInteractionStickerStruct);
                            comparable = userTagInteractionStickerStruct.userId;
                        }
                    } else {
                        i6++;
                        TagInteractionStickerStruct tagInteractionStickerStruct7 = interactStickerStruct.tagInteraction;
                        if (tagInteractionStickerStruct7 != null) {
                            customTagInteractionStickerStruct = tagInteractionStickerStruct7.customTag;
                        } else {
                            customTagInteractionStickerStruct = null;
                        }
                        Intrinsics.checkNotNull(customTagInteractionStickerStruct);
                        comparable = customTagInteractionStickerStruct.name;
                    }
                    arrayList2.add(comparable);
                }
                String string = arrayList2.toString();
                map.put(numValueOf2, string.subSequence(1, string.length() - 1).toString());
                i = i8;
            }
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : map.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                String str = (String) entry.getValue();
                if (!TextUtils.isEmpty(str)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(iIntValue);
                    sb2.append(':');
                    sb2.append(str);
                    sb2.append(';');
                    sb.append(StringBuilderCache.release(sb2));
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(iIntValue);
                    sb3.append(":null;");
                    sb.append(StringBuilderCache.release(sb3));
                }
            }
            eventMapBuilder.appendParam("tag_list", sb.toString());
            eventMapBuilder.appendParam("tag_cnt", listLJIIJJI.size());
            eventMapBuilder.appendParam("user_tag_cnt", i2);
            eventMapBuilder.appendParam("poi_tag_cnt", i3);
            eventMapBuilder.appendParam("goods_tag_cnt", i4);
            eventMapBuilder.appendParam("brand_tag_cnt", i5);
            eventMapBuilder.appendParam("custom_tag_cnt", i6);
            eventMapBuilder.appendParam("shoot_position_tag_cnt", i7);
        }
    }
}
