package X;

import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.PageConfig;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.dto.meta.PageMeta;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328610Cng {
    public final AnchorV4VM LIZ;
    public final Map<String, ISlcAdapterItem> LIZIZ;
    public final Map<String, C328670Cnm> LIZJ;

    public final C328670Cnm LIZ(PackResponseDTO packDTO) {
        String str;
        C328670Cnm c328670Cnm;
        PageMeta pageMeta;
        CommonMeta commonMeta;
        String screenShotParams;
        PackParsedDTO parsedDTO;
        PageMeta pageMeta2;
        CommonMeta commonMeta2;
        PageMeta pageMeta3;
        CommonMeta commonMeta3;
        JsonObject pdpLynxData;
        PackParsedDTO parsedDTO2;
        PageMeta pageMeta4;
        CommonMeta commonMeta4;
        C0CXG actionStorage;
        Map<String, IAction> mapLIZ;
        PackParsedDTO parsedDTO3;
        PageConfig pageConfig;
        Intrinsics.checkNotNullParameter(packDTO, "packDTO");
        if (packDTO.hasMultipleChunks() && !packDTO.isFirstChunk()) {
            String str2 = packDTO.getStatus().LJ;
            if (str2 != null && (c328670Cnm = (C328670Cnm) ((LinkedHashMap) this.LIZJ).get(str2)) != null) {
                this.LIZJ.remove(str2);
                c328670Cnm.LIZLLL = packDTO;
                PackParsedDTO parsedDTO4 = packDTO.getParsedDTO();
                Boolean boolValueOf = null;
                if (parsedDTO4 != null && (pageConfig = parsedDTO4.getPageConfig()) != null) {
                    boolValueOf = Boolean.valueOf(pageConfig.getCollapseDetail());
                }
                List listLIZ = C326270Cju.LIZ(c328670Cnm.LIZIZ, packDTO, C337620D5h.LJIIIIZZ(boolValueOf));
                ArrayList arrayList = new ArrayList();
                List<ISlcAdapterItem> listEmptyList = c328670Cnm.LJII;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.addAll(listEmptyList);
                arrayList.addAll(listLIZ);
                c328670Cnm.LJII = arrayList;
                c328670Cnm.LIZLLL(packDTO);
                PackResponseDTO packResponseDTO = c328670Cnm.LIZJ;
                PackParsedDTO parsedDTO5 = packDTO.getParsedDTO();
                if (parsedDTO5 != null && (actionStorage = parsedDTO5.getActionStorage()) != null && (mapLIZ = actionStorage.LIZ()) != null && (!mapLIZ.isEmpty()) && (parsedDTO3 = packResponseDTO.getParsedDTO()) != null) {
                    parsedDTO3.setActionStorage(actionStorage);
                }
                PackParsedDTO parsedDTO6 = packDTO.getParsedDTO();
                if (parsedDTO6 != null && (pageMeta3 = parsedDTO6.getPageMeta()) != null && (commonMeta3 = pageMeta3.getCommonMeta()) != null && (pdpLynxData = commonMeta3.getPdpLynxData()) != null && (parsedDTO2 = packResponseDTO.getParsedDTO()) != null && (pageMeta4 = parsedDTO2.getPageMeta()) != null && (commonMeta4 = pageMeta4.getCommonMeta()) != null) {
                    commonMeta4.setPdpLynxData(pdpLynxData);
                }
                PackParsedDTO parsedDTO7 = packDTO.getParsedDTO();
                if (parsedDTO7 != null && (pageMeta = parsedDTO7.getPageMeta()) != null && (commonMeta = pageMeta.getCommonMeta()) != null && (screenShotParams = commonMeta.getScreenShotParams()) != null && (parsedDTO = packResponseDTO.getParsedDTO()) != null && (pageMeta2 = parsedDTO.getPageMeta()) != null && (commonMeta2 = pageMeta2.getCommonMeta()) != null) {
                    commonMeta2.setScreenShotParams(screenShotParams);
                }
                c328670Cnm.LIZJ();
                return c328670Cnm;
            }
            return new C328670Cnm(this.LIZ, this.LIZIZ, packDTO);
        }
        C328670Cnm c328670Cnm2 = new C328670Cnm(this.LIZ, this.LIZIZ, packDTO);
        if (packDTO.isFirstChunk() && (str = packDTO.getStatus().LJ) != null) {
            this.LIZJ.put(str, c328670Cnm2);
        }
        return c328670Cnm2;
    }

    public C328610Cng(AnchorV4VM viewModel, Map<String, ISlcAdapterItem> voParseCache) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(voParseCache, "voParseCache");
        this.LIZ = viewModel;
        this.LIZIZ = voParseCache;
        this.LIZJ = new LinkedHashMap();
    }
}
