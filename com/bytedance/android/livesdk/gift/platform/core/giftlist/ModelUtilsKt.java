package com.bytedance.android.livesdk.gift.platform.core.giftlist;

import X.C1649700svF;
import X.C1649710svG;
import X.C21248617yr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.IBaseGift;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftImage;
import com.bytedance.android.livesdk.gift.model.IGiftImageGroup;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.IGiftTopic;
import com.bytedance.android.livesdk.gift.model.PageInfo;
import com.bytedance.android.livesdk.gift.model.PageSectionInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes27.dex */
public final class ModelUtilsKt {
    public static final C1649700svF LIZLLL(IGiftPage iGiftPage) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Intrinsics.checkNotNullParameter(iGiftPage, "<this>");
        int pageType = iGiftPage.getPageType();
        String pageName = iGiftPage.getPageName();
        boolean display = iGiftPage.getDisplay();
        String eventName = iGiftPage.getEventName();
        IImageModel backgroundImage = iGiftPage.getBackgroundImage();
        IImageModel receiversModBg = iGiftPage.getReceiversModBg();
        List<PageSectionInfo> sectionList = iGiftPage.getSectionList();
        if (sectionList != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sectionList, 10));
            for (PageSectionInfo pageSectionInfo : sectionList) {
                Intrinsics.checkNotNullParameter(pageSectionInfo, "<this>");
                int[] intArray = CollectionsKt___CollectionsKt.toIntArray(pageSectionInfo.getSectionBgStartColor());
                int[] intArray2 = CollectionsKt___CollectionsKt.toIntArray(pageSectionInfo.getSectionBgEndColor());
                IImageModel sectionHeaderImg = pageSectionInfo.getSectionHeaderImg();
                String entranceText = pageSectionInfo.getEntranceText();
                IImageModel entranceIconImg = pageSectionInfo.getEntranceIconImg();
                List<IGift> gifts = pageSectionInfo.getGifts();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(gifts, 10));
                Iterator<T> it = gifts.iterator();
                while (it.hasNext()) {
                    arrayList3.add(Long.valueOf(((IGift) it.next()).getId()));
                }
                arrayList.add(new C1649710svG(intArray, intArray2, sectionHeaderImg, entranceText, entranceIconImg, arrayList3, pageSectionInfo.getSectionName(), pageSectionInfo.getEntranceSchema()));
            }
        } else {
            arrayList = null;
        }
        PageInfo pageInfo = iGiftPage.getPageInfo();
        List<IGift> gifts2 = iGiftPage.getGifts();
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(gifts2, 10));
        Iterator<T> it2 = gifts2.iterator();
        while (it2.hasNext()) {
            arrayList4.add(Long.valueOf(((IGift) it2.next()).getId()));
        }
        List<IBaseGift> baseGifts = iGiftPage.getBaseGifts();
        if (baseGifts != null) {
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(baseGifts, 10));
            Iterator<T> it3 = baseGifts.iterator();
            while (it3.hasNext()) {
                arrayList2.add(Long.valueOf(((IBaseGift) it3.next()).getId()));
            }
        } else {
            arrayList2 = new ArrayList();
        }
        return new C1649700svF(pageType, pageName, display, eventName, backgroundImage, receiversModBg, arrayList, pageInfo, CollectionsKt___CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList2), iGiftPage.getBaseGifts(), iGiftPage.getTopicList(), iGiftPage.getPageSortStrategy(), iGiftPage.getScrollPageNames(), iGiftPage.getForceInsertMap());
    }

    public static final IImageModel LIZ(IBaseGift iBaseGift, IGiftImage iGiftImage) {
        Map<Integer, IGiftImageGroup> giftImageGroupMap;
        Integer numValueOf;
        Map<Integer, IImageModel> giftImageMap;
        Integer numValueOf2 = null;
        if (iBaseGift == null || (giftImageGroupMap = iBaseGift.getGiftImageGroupMap()) == null) {
            return null;
        }
        if (iGiftImage != null) {
            numValueOf = Integer.valueOf(iGiftImage.getImageType());
        } else {
            numValueOf = null;
        }
        IGiftImageGroup iGiftImageGroup = giftImageGroupMap.get(numValueOf);
        if (iGiftImageGroup == null || (giftImageMap = iGiftImageGroup.getGiftImageMap()) == null) {
            return null;
        }
        if (iGiftImage != null) {
            numValueOf2 = Integer.valueOf(iGiftImage.getGroupId());
        }
        return giftImageMap.get(numValueOf2);
    }

    public static final C1649700svF LIZIZ(Function2 transform, C1649700svF c1649700svF, Function1 filter) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(c1649700svF, "<this>");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int i = c1649700svF.LIZ;
        String str = c1649700svF.LIZIZ;
        boolean z = c1649700svF.LIZJ;
        String str2 = c1649700svF.LIZLLL;
        IImageModel iImageModel = c1649700svF.LJ;
        IImageModel iImageModel2 = c1649700svF.LJFF;
        PageInfo pageInfo = c1649700svF.LJII;
        List list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(c1649700svF.LJIIIIZZ), new ALambdaS255S0300000_32(transform, (Function2<? super Long, ? super Integer, ? extends IGift>) c1649700svF, (C1649700svF) filter, (Function1<? super IGift, Boolean>) 25)));
        List<C1649710svG> list2 = c1649700svF.LJI;
        if (list2 != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (C1649710svG c1649710svG : list2) {
                ALambdaS505S0200000_32 aLambdaS505S0200000_32 = new ALambdaS505S0200000_32(transform, (Function2<? super Long, ? super Integer, ? extends IGift>) c1649700svF, (C1649700svF) 132);
                Intrinsics.checkNotNullParameter(c1649710svG, "<this>");
                arrayList.add(new C1649710svG(c1649710svG.LIZ, c1649710svG.LIZIZ, c1649710svG.LIZJ, c1649710svG.LIZLLL, c1649710svG.LJ, SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(c1649710svG.LJFF), new ALambdaS474S0200000_1(aLambdaS505S0200000_32, (Function1<? super Long, ? extends IGift>) filter, (Function1<? super IGift, Boolean>) 2))), c1649710svG.LJI, c1649710svG.LJII));
            }
        } else {
            arrayList = null;
        }
        return new C1649700svF(i, str, z, str2, iImageModel, iImageModel2, arrayList, pageInfo, list, c1649700svF.LJIIIZ, c1649700svF.LJIIJ, c1649700svF.LJIIJJI, c1649700svF.LJIIL, c1649700svF.LJIILIIL);
    }

    public static final IGiftPage LIZJ(C1649700svF c1649700svF, Function2<? super Long, ? super Integer, ? extends IGift> transform, Function2<? super List<IGift>, ? super Integer, ? extends List<IGift>> changePostion, Function1<? super IGift, Boolean> filter, boolean z) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(c1649700svF, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        Intrinsics.checkNotNullParameter(changePostion, "changePostion");
        Intrinsics.checkNotNullParameter(filter, "filter");
        IGiftPage iGiftPage = (IGiftPage) ((FlexModel) C21248617yr.LIZLLL(IGiftPage.class));
        iGiftPage.setPageType(c1649700svF.LIZ);
        iGiftPage.setPageName(c1649700svF.LIZIZ);
        iGiftPage.setDisplay(c1649700svF.LIZJ);
        iGiftPage.setEventName(c1649700svF.LIZLLL);
        iGiftPage.setBackgroundImage(c1649700svF.LJ);
        iGiftPage.setReceiversModBg(c1649700svF.LJFF);
        iGiftPage.setPageInfo(c1649700svF.LJII);
        List<C1649710svG> list = c1649700svF.LJI;
        List<? extends IBaseGift> mutableList = null;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C1649710svG c1649710svG : list) {
                ALambdaS505S0200000_32 aLambdaS505S0200000_32 = new ALambdaS505S0200000_32((Function2) transform, (Function2<? super Long, ? super Integer, ? extends IGift>) c1649700svF, (C1649700svF) 133);
                Intrinsics.checkNotNullParameter(c1649710svG, "<this>");
                PageSectionInfo pageSectionInfo = new PageSectionInfo();
                pageSectionInfo.setSectionBgStartColor(ArraysKt___ArraysKt.toList(c1649710svG.LIZ));
                pageSectionInfo.setSectionBgEndColor(ArraysKt___ArraysKt.toList(c1649710svG.LIZIZ));
                pageSectionInfo.setSectionHeaderImg(c1649710svG.LIZJ);
                pageSectionInfo.setEntranceIconImg(c1649710svG.LJ);
                List<Long> list2 = c1649710svG.LJFF;
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    Object objInvoke = aLambdaS505S0200000_32.invoke(Long.valueOf(((Number) it.next()).longValue()));
                    if (objInvoke != null) {
                        arrayList2.add(objInvoke);
                    }
                }
                pageSectionInfo.setGifts(arrayList2);
                pageSectionInfo.setSectionName(c1649710svG.LJI);
                pageSectionInfo.setEntranceSchema(c1649710svG.LJII);
                pageSectionInfo.setEntranceText(c1649710svG.LIZLLL);
                arrayList.add(pageSectionInfo);
            }
        } else {
            arrayList = null;
        }
        iGiftPage.setSectionList(arrayList);
        List<Long> list3 = c1649700svF.LJIIIIZZ;
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it2 = list3.iterator();
        while (it2.hasNext()) {
            IGift iGiftInvoke = transform.invoke(Long.valueOf(((Number) it2.next()).longValue()), Integer.valueOf(iGiftPage.getPageType()));
            if (iGiftInvoke != null) {
                arrayList3.add(iGiftInvoke);
            }
        }
        List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
        if (z) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : mutableList2) {
                if (filter.invoke(obj).booleanValue()) {
                    arrayList4.add(obj);
                }
            }
            iGiftPage.setGifts(changePostion.invoke(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4), Integer.valueOf(c1649700svF.LIZ)));
        } else {
            iGiftPage.setGifts(changePostion.invoke(mutableList2, Integer.valueOf(c1649700svF.LIZ)));
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : mutableList2) {
                if (filter.invoke(obj2).booleanValue()) {
                    arrayList5.add(obj2);
                }
            }
            iGiftPage.setGifts(arrayList5);
        }
        List<IBaseGift> list4 = c1649700svF.LJIIIZ;
        if (list4 != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list4);
        }
        iGiftPage.setBaseGifts(mutableList);
        List<IGiftTopic> listEmptyList = c1649700svF.LJIIJ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        iGiftPage.setTopicList(listEmptyList);
        iGiftPage.setPageSortStrategy(c1649700svF.LJIIJJI);
        iGiftPage.setScrollPageNames(c1649700svF.LJIIL);
        iGiftPage.setForceInsertMap(c1649700svF.LJIILIIL);
        return iGiftPage;
    }
}
