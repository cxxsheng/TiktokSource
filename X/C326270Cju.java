package X;

import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SliceGroup;
import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.slices.template.TemplateNode;
import com.bytedance.android.ecom.arch.slice.slices.template.TemplateSlice;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryBottom;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryPendants;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import com.bytedance.android.shopping.anchorv4.dto.business.UI;
import com.bytedance.android.shopping.anchorv4.voavhs.ComponentIDs;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadVO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326270Cju {
    public static int LIZIZ() {
        if (ECExperiments.LJJIIZI() == 1) {
            return 1;
        }
        ECExperiments.LIZ.getClass();
        Object obj = ExperimentEntityUtiilKt.setting("iesec_slice_update_mode", String.class, "merge", Setting.INSTANCE.isSticky());
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        if (Intrinsics.areEqual(obj, "replace")) {
            return 1;
        }
        Intrinsics.areEqual(obj, "merge");
        return 0;
    }

    public static Map LJI(Map map, Map map2) {
        if (map != null && !map.isEmpty()) {
            if (map2 != null && !map2.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(map2);
                linkedHashMap.putAll(map);
                return linkedHashMap;
            }
            return map;
        }
        return map2;
    }

    public static void LIZLLL(GalleryVO galleryVO, GalleryVO galleryVO2) {
        List<ISlice> slices;
        List<ISlice> slices2;
        List<ISlice> slices3;
        if (galleryVO != null && galleryVO2 != null) {
            GalleryPendants pendants = galleryVO.getPendants();
            List<ISlice> slices4 = null;
            if (pendants != null) {
                slices = pendants.getSlices();
            } else {
                slices = null;
            }
            GalleryPendants pendants2 = galleryVO2.getPendants();
            if (pendants2 != null) {
                slices2 = pendants2.getSlices();
            } else {
                slices2 = null;
            }
            LJFF(slices, slices2);
            GalleryBottom bottom = galleryVO.getBottom();
            if (bottom != null) {
                slices3 = bottom.getSlices();
            } else {
                slices3 = null;
            }
            GalleryBottom bottom2 = galleryVO2.getBottom();
            if (bottom2 != null) {
                slices4 = bottom2.getSlices();
            }
            LJFF(slices3, slices4);
        }
    }

    public static void LJFF(List list, List list2) {
        if (list != null && list2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ISlice iSlice = (ISlice) it.next();
                String sliceId = iSlice.getSliceId();
                if (sliceId != null) {
                    linkedHashMap.put(sliceId, iSlice);
                }
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                ISlice iSlice2 = (ISlice) it2.next();
                ISlice iSlice3 = (ISlice) linkedHashMap.get(iSlice2.getSliceId());
                if (iSlice3 != null) {
                    LJ(iSlice3, iSlice2);
                }
            }
        }
    }

    public static ISlice LJ(ISlice iSlice, ISlice iSlice2) {
        String type;
        Object next;
        Map<String, ? extends Object> data;
        String type2 = null;
        if ((iSlice instanceof SliceGroup) && (iSlice2 instanceof SliceGroup)) {
            ArrayList arrayList = new ArrayList();
            SliceGroup sliceGroup = (SliceGroup) iSlice;
            Object config = sliceGroup.getConfig("ban_refresh");
            List<ISlice> slices = sliceGroup.getSlices();
            if (config != null && ExtensionsKt.asBoolean(config)) {
                if (slices != null) {
                    arrayList.addAll(slices);
                }
            } else {
                List<ISlice> slices2 = ((SliceGroup) iSlice2).getSlices();
                if (slices2 != null) {
                    for (ISlice iSlice3 : slices2) {
                        if (StringUtilsKt.isNonNullOrEmpty(iSlice3.getSliceId())) {
                            if (slices != null) {
                                Iterator<T> it = slices.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (Intrinsics.areEqual(((ISlice) next).getSliceId(), iSlice3.getSliceId())) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                ISlice iSlice4 = (ISlice) next;
                                if (iSlice4 != null) {
                                    if (ECSettingKeys.getPDP_SLICE_MERGE_DATA_OPT()) {
                                        Object config2 = iSlice4.getConfig("ban_refresh");
                                        if (config2 != null && ExtensionsKt.asBoolean(config2)) {
                                            arrayList.add(iSlice4);
                                        } else {
                                            Map<String, Object> data2 = iSlice4.getData();
                                            if (data2 == null) {
                                                data2 = MapsKt__MapsKt.emptyMap();
                                            }
                                            Map<String, Object> data3 = iSlice3.getData();
                                            if (data3 == null) {
                                                data3 = MapsKt__MapsKt.emptyMap();
                                            }
                                            if (LIZIZ() != 1) {
                                                HashMap map = new HashMap();
                                                map.putAll(data2);
                                                map.putAll(data3);
                                                data3 = map;
                                            }
                                            iSlice3.updateData(data3, 1, true);
                                            iSlice3.setItemKey(iSlice4.getItemKey());
                                            arrayList.add(iSlice3);
                                        }
                                    } else {
                                        Object config3 = iSlice4.getConfig("ban_refresh");
                                        if ((config3 == null || !ExtensionsKt.asBoolean(config3)) && (data = iSlice3.getData()) != null) {
                                            iSlice4.updateData(data, LIZIZ(), true);
                                        }
                                        arrayList.add(iSlice4);
                                    }
                                }
                            }
                            arrayList.add(iSlice3);
                        } else {
                            arrayList.add(iSlice3);
                        }
                    }
                }
            }
            ((SliceGroup) iSlice2).updateSlices(arrayList);
            return iSlice2;
        }
        if (iSlice instanceof TemplateSlice) {
            TemplateNode template = ((TemplateSlice) iSlice).getTemplate();
            if (template != null) {
                type = template.getType();
            } else {
                type = null;
            }
            if (Intrinsics.areEqual(type, "ref") && (iSlice2 instanceof TemplateSlice)) {
                TemplateSlice templateSlice = (TemplateSlice) iSlice2;
                TemplateNode template2 = templateSlice.getTemplate();
                if (template2 != null) {
                    type2 = template2.getType();
                }
                if (Intrinsics.areEqual(type2, "ref")) {
                    Map<String, Object> data4 = templateSlice.getData();
                    if (data4 != null) {
                        iSlice.updateData(data4, LIZIZ(), true);
                    }
                    return iSlice;
                }
            }
        }
        return iSlice2;
    }

    public static List LIZJ(List list, List list2, boolean z) {
        if (z) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ISlcAdapterItem iSlcAdapterItem = (ISlcAdapterItem) it.next();
                if (iSlcAdapterItem instanceof ISlice) {
                    Object obj = null;
                    if (list2 != null) {
                        Iterator it2 = list2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next = it2.next();
                            ISlcAdapterItem iSlcAdapterItem2 = (ISlcAdapterItem) next;
                            if ((iSlcAdapterItem2 instanceof ISlice) && Intrinsics.areEqual(((ISlice) iSlcAdapterItem2).getSliceId(), ((ISlice) iSlcAdapterItem).getSliceId())) {
                                obj = next;
                                break;
                            }
                        }
                        ISlcAdapterItem iSlcAdapterItem3 = (ISlcAdapterItem) obj;
                        if (iSlcAdapterItem3 != null) {
                            if (iSlcAdapterItem3 instanceof ISlice) {
                                arrayList.add(LJ((ISlice) iSlcAdapterItem3, (ISlice) iSlcAdapterItem));
                            } else {
                                arrayList.add(iSlcAdapterItem);
                            }
                        }
                    }
                    arrayList.add(iSlcAdapterItem);
                } else if (iSlcAdapterItem instanceof VOIdentifier) {
                    arrayList.add(iSlcAdapterItem);
                }
            }
            return arrayList;
        }
        return list;
    }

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
