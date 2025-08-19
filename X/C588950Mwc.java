package X;

import com.bytedance.android.ec.hybrid.list.entity.ECExposureDataVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECParamsFromClientVO;
import com.bytedance.android.ec.hybrid.list.entity.ECTrackDataVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECExposureDataDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECParamsFromClientDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECTrackDataDTO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mwc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588950Mwc {
    public static ECTrackDataVO LIZIZ(ECTrackDataDTO dto, ECHybridListItemVO listItemVo) {
        List<ECExposureDataVO> listLIZ;
        List<ECExposureDataVO> listLIZ2;
        Intrinsics.checkNotNullParameter(dto, "dto");
        Intrinsics.checkNotNullParameter(listItemVo, "listItemVo");
        ECTrackDataVO eCTrackDataVO = new ECTrackDataVO();
        eCTrackDataVO.a = dto.getCommonData();
        eCTrackDataVO.b = dto.getTrackCommonData();
        List<ECExposureDataDTO> exposureData = dto.getExposureData();
        List<ECExposureDataVO> listLIZ3 = null;
        if (exposureData != null) {
            ECTrackDataDTO.Companion.getClass();
            listLIZ = LIZ(exposureData, dto, listItemVo);
        } else {
            listLIZ = null;
        }
        eCTrackDataVO.c = listLIZ;
        eCTrackDataVO.d = dto.getAdActionData();
        List<ECExposureDataDTO> clickData = dto.getClickData();
        if (clickData != null) {
            ECTrackDataDTO.Companion.getClass();
            listLIZ2 = LIZ(clickData, dto, listItemVo);
        } else {
            listLIZ2 = null;
        }
        eCTrackDataVO.e = listLIZ2;
        eCTrackDataVO.f = dto.getFeedbackCommonData();
        List<ECExposureDataDTO> conditionData = dto.getConditionData();
        if (conditionData != null) {
            ECTrackDataDTO.Companion.getClass();
            listLIZ3 = LIZ(conditionData, dto, listItemVo);
        }
        eCTrackDataVO.g = listLIZ3;
        eCTrackDataVO.h = dto.getTrackDataKey();
        return eCTrackDataVO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List LIZ(List list, ECTrackDataDTO eCTrackDataDTO, ECHybridListItemVO itemVo) {
        Map<String, Object> params;
        Object obj;
        String string;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ECExposureDataDTO dto = (ECExposureDataDTO) it.next();
            ECExposureDataDTO.Companion.getClass();
            Intrinsics.checkNotNullParameter(dto, "dto");
            Intrinsics.checkNotNullParameter(itemVo, "itemVo");
            ECExposureDataVO eCExposureDataVO = new ECExposureDataVO();
            eCExposureDataVO.a = dto.getEventName();
            eCExposureDataVO.b = dto.getParams();
            eCExposureDataVO.d = dto.getExtra();
            eCExposureDataVO.e = itemVo;
            List<ECParamsFromClientDTO> paramsFromClient = dto.getParamsFromClient();
            ArrayList arrayList2 = null;
            if (paramsFromClient != null) {
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(paramsFromClient, 10));
                for (ECParamsFromClientDTO eCParamsFromClientDTO : paramsFromClient) {
                    ECParamsFromClientVO eCParamsFromClientVO = new ECParamsFromClientVO();
                    eCParamsFromClientVO.a = eCParamsFromClientDTO.getClientKey();
                    eCParamsFromClientVO.b = eCParamsFromClientDTO.getReportKey();
                    arrayList2.add(eCParamsFromClientVO);
                }
            }
            eCExposureDataVO.c = arrayList2;
            eCExposureDataVO.f = dto.getBstRuleKey();
            eCExposureDataVO.g = dto.getParamsSameAs();
            if (Intrinsics.areEqual(dto.getMergeRealCommon(), Boolean.TRUE)) {
                C588950Mwc c588950Mwc = ECTrackDataDTO.Companion;
                HashMap<String, Object> commonData = eCTrackDataDTO.getCommonData();
                c588950Mwc.getClass();
                if (commonData != null) {
                    if (eCExposureDataVO.getParams() == null) {
                        eCExposureDataVO.b = new HashMap();
                    }
                    Set<String> setKeySet = commonData.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    for (Object obj2 : setKeySet) {
                        Map<String, Object> params2 = eCExposureDataVO.getParams();
                        if (params2 == null || !params2.containsKey(obj2) || (params = eCExposureDataVO.getParams()) == null || (obj = params.get(obj2)) == null || (string = obj.toString()) == null || string.length() == 0) {
                            Map<String, Object> params3 = eCExposureDataVO.getParams();
                            if (params3 != 0) {
                                Intrinsics.checkNotNull(obj2);
                                params3.put(obj2, commonData.get(obj2));
                            }
                        }
                    }
                }
            }
            arrayList.add(eCExposureDataVO);
        }
        return arrayList;
    }
}
