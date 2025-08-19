package X;

import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.UI;
import com.bytedance.android.shopping.anchorv4.voavhs.ComponentIDs;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadVO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cjt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326260Cjt {
    @Deprecated(message = "后续删除")
    public static List LIZ(Map voParseCache, PackResponseDTO packDTO, boolean z) {
        List<ISlice> components;
        List<ISlice> listFilterNotNull;
        String containerType;
        AnchorV4HeadV2VO headerV2;
        Intrinsics.checkNotNullParameter(voParseCache, "voParseCache");
        Intrinsics.checkNotNullParameter(packDTO, "packDTO");
        ArrayList arrayList = new ArrayList();
        PackParsedDTO parsedDTO = packDTO.getParsedDTO();
        if (parsedDTO != null && (headerV2 = parsedDTO.getHeaderV2()) != null) {
            arrayList.add(headerV2);
        }
        PackParsedDTO parsedDTO2 = packDTO.getParsedDTO();
        if (parsedDTO2 != null && (components = parsedDTO2.getComponents()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(components)) != null) {
            for (ISlice iSlice : listFilterNotNull) {
                if (iSlice instanceof ComponentDTO) {
                    ComponentDTO componentDTO = (ComponentDTO) iSlice;
                    String componentId = componentDTO.getComponentId();
                    ComponentIDs componentIDs = ComponentIDs.HEAD_SLIDES;
                    if (Intrinsics.areEqual(componentId, componentIDs.getId())) {
                        AnchorV4HeadVO.Companion.getClass();
                        AnchorV4HeadVO anchorV4HeadVOLIZ = C320510Cac.LIZ(componentDTO);
                        if (anchorV4HeadVOLIZ != null) {
                            voParseCache.put(componentIDs.getId(), anchorV4HeadVOLIZ);
                            arrayList.add(anchorV4HeadVOLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.RECEIVING_NOTICE.getId())) {
                        C0CWH.e.getClass();
                        C0CWH c0cwhLIZ = C320490Caa.LIZ(componentDTO);
                        if (c0cwhLIZ != null) {
                            arrayList.add(c0cwhLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.BASE_INFO.getId())) {
                        C0CWW.f.getClass();
                        C0CWW c0cwwLIZ = C320450CaW.LIZ(componentDTO, z);
                        if (c0cwwLIZ != null) {
                            arrayList.add(c0cwwLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.LOGISTICS_AND_COUPON.getId())) {
                        C0CWO.e.getClass();
                        C0CWO c0cwoLIZ = C320480CaZ.LIZ(componentDTO);
                        if (c0cwoLIZ != null) {
                            arrayList.add(c0cwoLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.CAR_ADDRESS.getId())) {
                        C0CWM.e.getClass();
                        C0CWM c0cwmLIZ = C320440CaV.LIZ(componentDTO);
                        if (c0cwmLIZ != null) {
                            arrayList.add(c0cwmLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.COMMENTS.getId())) {
                        C319100CWb.e.getClass();
                        C319100CWb c319100CWbLIZIZ = C320560Cah.LIZIZ(componentDTO);
                        if (c319100CWbLIZIZ != null) {
                            arrayList.add(c319100CWbLIZIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.SHOP_AND_STORE.getId())) {
                        C319280CWt.f.getClass();
                        C319280CWt c319280CWtLIZ = C320540Caf.LIZ(componentDTO);
                        if (c319280CWtLIZ != null) {
                            arrayList.add(c319280CWtLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.AUCTION_FLOW.getId())) {
                        C0CWJ.e.getClass();
                        C0CWJ c0cwjLIZ = C320470CaY.LIZ(componentDTO);
                        if (c0cwjLIZ != null) {
                            arrayList.add(c0cwjLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.OFFER_RECORDS.getId())) {
                        C0CWI.e.getClass();
                        C0CWI c0cwiLIZ = C320460CaX.LIZ(componentDTO);
                        if (c0cwiLIZ != null) {
                            arrayList.add(c0cwiLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.SHOP_COUPONS.getId())) {
                        C0CZY.g.getClass();
                        arrayList.add(C326320Cjz.LIZ(componentDTO));
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.EP_COURSES.getId())) {
                        C0CZY.g.getClass();
                        arrayList.add(C326320Cjz.LIZ(componentDTO));
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.EP_REGISTER.getId())) {
                        C0CZY.g.getClass();
                        arrayList.add(C326320Cjz.LIZ(componentDTO));
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.EP_TEACHER.getId())) {
                        C0CZY.g.getClass();
                        arrayList.add(C326320Cjz.LIZ(componentDTO));
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.SHOP_CONFIGURED_GOODS.getId())) {
                        C0CZY.g.getClass();
                        arrayList.add(C326320Cjz.LIZ(componentDTO));
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.DELETED_PRODUCT_TIP.getId())) {
                        C0CWK.d.getClass();
                        C0CWK c0cwkLIZ = C320520Cad.LIZ(componentDTO);
                        if (c0cwkLIZ != null) {
                            arrayList.add(c0cwkLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.KOL_EVALUATION.getId())) {
                        C0CWL.e.getClass();
                        C0CWL c0cwlLIZ = C320500Cab.LIZ(componentDTO);
                        if (c0cwlLIZ != null) {
                            arrayList.add(c0cwlLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.COMBINE.getId())) {
                        C0CWZ c0cwzLIZ = C320550Cag.LIZ(componentDTO);
                        if (c0cwzLIZ != null) {
                            arrayList.add(c0cwzLIZ);
                        }
                    } else {
                        UI ui = componentDTO.getUi();
                        String containerType2 = null;
                        if (ui != null) {
                            containerType = ui.getContainerType();
                        } else {
                            containerType = null;
                        }
                        if (Intrinsics.areEqual(containerType, "lynx")) {
                            C0CZY.g.getClass();
                            arrayList.add(C326320Cjz.LIZ(componentDTO));
                        }
                        UI ui2 = componentDTO.getUi();
                        if (ui2 != null) {
                            containerType2 = ui2.getContainerType();
                        }
                        if (Intrinsics.areEqual(containerType2, "lynx-air")) {
                            C0CZX.g.getClass();
                            arrayList.add(C326330Ck0.LIZ(componentDTO));
                        }
                    }
                } else {
                    arrayList.add(iSlice);
                }
            }
        }
        return arrayList;
    }
}
