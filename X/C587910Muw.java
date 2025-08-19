package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Muw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587910Muw {
    public static final void LIZ(HomePageDTO homePageDTO, String title) {
        HomePageBffDTO bff;
        ECHybridListDTO feed;
        List<ECHybridListSectionDTO> sections;
        ECHybridListDTO feed2;
        Intrinsics.checkNotNullParameter(homePageDTO, "<this>");
        Intrinsics.checkNotNullParameter(title, "title");
        if (title.length() != 0 && (bff = homePageDTO.getBff()) != null && (feed = bff.getFeed()) != null && (sections = feed.getSections()) != null) {
            Iterator<T> it = sections.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((ECHybridListSectionDTO) next).getSectionId(), MiPushMessage.KEY_TITLE)) {
                    if (next != null) {
                        return;
                    }
                }
            }
            HomePageBffDTO bff2 = homePageDTO.getBff();
            if (bff2 != null && (feed2 = bff2.getFeed()) != null) {
                ECHybridListSectionDTO eCHybridListSectionDTO = new ECHybridListSectionDTO();
                eCHybridListSectionDTO.setLayoutColumn(1);
                eCHybridListSectionDTO.setSectionId(MiPushMessage.KEY_TITLE);
                ECHybridListItemDTO eCHybridListItemDTO = new ECHybridListItemDTO();
                eCHybridListItemDTO.setItemType(Integer.valueOf(ECHybridListItemType.HYBRID_LIST_TITLE.getType()));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(MiPushMessage.KEY_TITLE, title);
                eCHybridListItemDTO.setItemData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                eCHybridListSectionDTO.setItems(CollectionsKt__CollectionsKt.arrayListOf(eCHybridListItemDTO));
                List<ECHybridListSectionDTO> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(eCHybridListSectionDTO);
                listMutableListOf.addAll(1, sections);
                feed2.setSections(listMutableListOf);
            }
        }
    }
}
