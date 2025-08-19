package X;

import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.shopping.api.mall.model.ChunkedSectionData;
import com.bytedance.android.shopping.api.mall.model.ChunkedTrackAndRec;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Mnv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583560Mnv {
    public static void LIZ(HomePageDTO renderData, HomePageDTO homePageDTO) {
        List<ChunkedSectionData> chunkDataList;
        List<ChunkedTrackAndRec> chunkInfo;
        ECHybridListDTO feed;
        List<ECHybridListSectionDTO> sections;
        ArrayList<ECHybridListItemDTO> items;
        ChunkedTrackAndRec chunkedTrackAndRec;
        Intrinsics.checkNotNullParameter(renderData, "renderData");
        if (homePageDTO != null && (chunkDataList = homePageDTO.getChunkDataList()) != null) {
            for (ChunkedSectionData chunkedSectionData : chunkDataList) {
                if (chunkedSectionData.getChunkSectionId() != null) {
                    String chunkSectionId = chunkedSectionData.getChunkSectionId();
                    if (Intrinsics.areEqual(chunkSectionId, "multi_in_one_section")) {
                        List<ChunkedTrackAndRec> chunkInfo2 = chunkedSectionData.getChunkInfo();
                        if (chunkInfo2 != null && renderData.getChunkDataList() == null) {
                            renderData.setChunkDataList(CollectionsKt__CollectionsJVMKt.listOf(new ChunkedSectionData("multi_in_one_section", chunkInfo2)));
                        }
                    } else if (Intrinsics.areEqual(chunkSectionId, "favorite_section") && (chunkInfo = chunkedSectionData.getChunkInfo()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : chunkInfo) {
                            if (((ChunkedTrackAndRec) obj).getId() != null) {
                                arrayList.add(obj);
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            String id = ((ChunkedTrackAndRec) next).getId();
                            Intrinsics.checkNotNull(id);
                            linkedHashMap.put(id, next);
                        }
                        HomePageBffDTO bff = renderData.getBff();
                        if (bff != null && (feed = bff.getFeed()) != null && (sections = feed.getSections()) != null) {
                            for (ECHybridListSectionDTO eCHybridListSectionDTO : sections) {
                                if (Intrinsics.areEqual(eCHybridListSectionDTO.getSectionId(), "favorite_section") && (items = eCHybridListSectionDTO.getItems()) != null) {
                                    Iterator<ECHybridListItemDTO> it2 = items.iterator();
                                    while (it2.hasNext()) {
                                        ECHybridListItemDTO next2 = it2.next();
                                        String itemId = next2.getItemId();
                                        if (itemId != null && (chunkedTrackAndRec = (ChunkedTrackAndRec) linkedHashMap.get(itemId)) != null) {
                                            next2.setRecommendInfoFromChunked(chunkedTrackAndRec.getRecommendInfo());
                                            next2.setTrackData(chunkedTrackAndRec.getTrackData());
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
