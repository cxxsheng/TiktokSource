package X;

import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO;
import com.bytedance.android.shopping.anchorv4.bottomnav.BottomNavVO;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.PageConfig;
import com.bytedance.android.shopping.anchorv4.dto.PendantContainer;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import com.bytedance.android.shopping.anchorv4.dto.business.HeadMoreVideo;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.dto.meta.PageMeta;
import com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerVO;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.perf.PdpPerfOptManager;
import com.bytedance.android.shopping.anchorv4.topbanner.TopBannerVO;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4State;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Cnm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328670Cnm {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final AnchorV4VM LIZ;
    public final Map<String, ISlcAdapterItem> LIZIZ;
    public final PackResponseDTO LIZJ;
    public PackResponseDTO LIZLLL;
    public BottomButtonVO LJ;
    public TopRightControlsVO LJFF;
    public C326790Ckk LJI;
    public List<ISlcAdapterItem> LJII;

    public final void LIZJ() {
        PackResponseDTO packResponseDTO;
        List<ISlice> listEmptyList;
        List<ISlice> listEmptyList2;
        PackParsedDTO parsedDTO;
        if (!this.LIZJ.isChunk()) {
            return;
        }
        if (this.LIZJ.hasMultipleChunks()) {
            if (this.LIZLLL != null) {
                PackParsedDTO parsedDTO2 = this.LIZJ.getParsedDTO();
                if (parsedDTO2 != null) {
                    ArrayList arrayList = new ArrayList();
                    PackParsedDTO parsedDTO3 = this.LIZJ.getParsedDTO();
                    if (parsedDTO3 == null || (listEmptyList = parsedDTO3.getComponents()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    arrayList.addAll(listEmptyList);
                    PackResponseDTO packResponseDTO2 = this.LIZLLL;
                    if (packResponseDTO2 == null || (parsedDTO = packResponseDTO2.getParsedDTO()) == null || (listEmptyList2 = parsedDTO.getComponents()) == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    arrayList.addAll(listEmptyList2);
                    parsedDTO2.setComponents(arrayList);
                }
                packResponseDTO = this.LIZJ;
            } else {
                return;
            }
        } else {
            packResponseDTO = this.LIZJ;
        }
        if (packResponseDTO != null) {
            AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
            String str = this.LIZ.c;
            anchorV4DataManager.getClass();
            PdpPackRequestParam pdpPackRequestParamLJFF = AnchorV4DataManager.LJFF(str);
            C328490CnU c328490CnU = C328490CnU.LIZ;
            Boolean boolValueOf = Boolean.valueOf(AnchorV4DataManager.LJI(pdpPackRequestParamLJFF));
            c328490CnU.getClass();
            if (C328490CnU.LIZ(boolValueOf) && pdpPackRequestParamLJFF != null) {
                packResponseDTO.setTimestamp(System.currentTimeMillis());
                AnchorV4DataManager.LIZIZ.put(pdpPackRequestParamLJFF, packResponseDTO);
            }
        }
    }

    public final void LIZLLL(PackResponseDTO packResponseDTO) {
        C0CXG actionStorage;
        Map<String, IAction> mapLIZ;
        PackParsedDTO parsedDTO = packResponseDTO.getParsedDTO();
        if (parsedDTO != null && (actionStorage = parsedDTO.getActionStorage()) != null && (mapLIZ = actionStorage.LIZ()) != null && (!mapLIZ.isEmpty())) {
            this.LIZ.G = mapLIZ;
            PdpPerfOptManager pdpPerfOptManager = this.LIZ.T2;
            Function0<Unit> function0 = pdpPerfOptManager.LIZJ;
            if (function0 != null) {
                function0.invoke();
            }
            pdpPerfOptManager.LIZJ = null;
            return;
        }
        this.LIZ.G = MapsKt__MapsKt.emptyMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0242  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.shopping.anchorv4.vm.AnchorV4State LIZ(com.bytedance.android.shopping.anchorv4.vm.AnchorV4State r61) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C328670Cnm.LIZ(com.bytedance.android.shopping.anchorv4.vm.AnchorV4State):com.bytedance.android.shopping.anchorv4.vm.AnchorV4State");
    }

    public final AnchorV4State LJ(AnchorV4State state) {
        boolean z;
        Map<String, SlcElement> templates;
        ComponentDTO bottomButton;
        V4NativeParams nativeParams;
        JSONObject jSONObjectLIZLLL;
        List<String> listLIZIZ;
        Map<String, Object> mapLIZJ;
        String strLIZ;
        BottomNavVO bottomNavVO;
        TopBannerVO topBannerVO;
        PendantContainer pendantContainer;
        GalleryVO galleryVO;
        HeadMoreVideo moreVideo;
        C328690Cno global;
        C328690Cno global2;
        C328690Cno global3;
        PageMeta pageMeta;
        CommonMeta commonMeta;
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.LIZJ.hasMultipleChunks()) {
            PackResponseDTO packResponseDTO = this.LIZLLL;
            if (packResponseDTO != null) {
                return LIZIZ(state, packResponseDTO);
            }
            return LIZ(state);
        }
        if (this.LIZ.pl1().LIZLLL > 0) {
            boolean z2 = true;
            if (this.LIZ.pl1().LIZLLL > 0) {
                z = true;
            } else {
                z = false;
            }
            Map<String, ISlcAdapterItem> map = this.LIZIZ;
            PackResponseDTO packResponseDTO2 = this.LIZJ;
            C326790Ckk c326790Ckk = this.LJI;
            if (c326790Ckk == null || !c326790Ckk.LIZ) {
                z2 = false;
            }
            List<? extends ISlcAdapterItem> listLIZJ = C326270Cju.LIZJ(C326270Cju.LIZ(map, packResponseDTO2, z2), state.getComponentVOS(), z);
            Map<String, SlcElement> templates2 = state.getTemplates();
            PackParsedDTO parsedDTO = this.LIZJ.getParsedDTO();
            AnchorV4HeadV2VO headerV2 = null;
            if (parsedDTO != null) {
                templates = parsedDTO.getTemplates();
            } else {
                templates = null;
            }
            Map<String, SlcElement> mapLJI = C326270Cju.LJI(templates2, templates);
            C325400CiV c325400CiV = BottomButtonVO.Companion;
            PackParsedDTO parsedDTO2 = this.LIZJ.getParsedDTO();
            if (parsedDTO2 != null) {
                bottomButton = parsedDTO2.getBottomButton();
            } else {
                bottomButton = null;
            }
            AnchorV4Param anchorV4Param = this.LIZ.e;
            if (anchorV4Param != null) {
                nativeParams = anchorV4Param.getNativeParams();
            } else {
                nativeParams = null;
            }
            BottomButtonVO bottomButtonVO = state.getBottomButtonVO();
            c325400CiV.getClass();
            BottomButtonVO bottomButtonVOLIZ = C325400CiV.LIZ(bottomButton, nativeParams, bottomButtonVO);
            PackParsedDTO parsedDTO3 = this.LIZJ.getParsedDTO();
            if (parsedDTO3 != null && (pageMeta = parsedDTO3.getPageMeta()) != null && (commonMeta = pageMeta.getCommonMeta()) != null) {
                jSONObjectLIZLLL = C328180Cmz.LIZLLL(commonMeta);
            } else {
                jSONObjectLIZLLL = null;
            }
            PackParsedDTO parsedDTO4 = this.LIZJ.getParsedDTO();
            if (parsedDTO4 != null && (global3 = parsedDTO4.getGlobal()) != null) {
                listLIZIZ = global3.LIZIZ();
            } else {
                listLIZIZ = null;
            }
            PackParsedDTO parsedDTO5 = this.LIZJ.getParsedDTO();
            if (parsedDTO5 != null && (global2 = parsedDTO5.getGlobal()) != null) {
                mapLIZJ = global2.LIZJ();
            } else {
                mapLIZJ = null;
            }
            PackParsedDTO parsedDTO6 = this.LIZJ.getParsedDTO();
            if (parsedDTO6 != null && (global = parsedDTO6.getGlobal()) != null) {
                strLIZ = global.LIZ();
            } else {
                strLIZ = null;
            }
            PackParsedDTO parsedDTO7 = this.LIZJ.getParsedDTO();
            if (parsedDTO7 != null) {
                bottomNavVO = parsedDTO7.getBottomNavVO();
            } else {
                bottomNavVO = null;
            }
            PackParsedDTO parsedDTO8 = this.LIZJ.getParsedDTO();
            if (parsedDTO8 != null) {
                topBannerVO = parsedDTO8.getTopBannerVO();
            } else {
                topBannerVO = null;
            }
            C329240Coh c329240Coh = PendantContainerVO.Companion;
            PackParsedDTO parsedDTO9 = this.LIZJ.getParsedDTO();
            if (parsedDTO9 != null) {
                pendantContainer = parsedDTO9.getPendantContainer();
            } else {
                pendantContainer = null;
            }
            c329240Coh.getClass();
            PendantContainerVO pendantContainerVOLIZJ = C329240Coh.LIZJ(pendantContainer);
            GalleryVO galleryVO2 = state.getGalleryVO();
            PackParsedDTO parsedDTO10 = this.LIZJ.getParsedDTO();
            if (parsedDTO10 != null) {
                galleryVO = parsedDTO10.getGalleryVO();
            } else {
                galleryVO = null;
            }
            C326270Cju.LIZLLL(galleryVO2, galleryVO);
            PackParsedDTO parsedDTO11 = this.LIZJ.getParsedDTO();
            if (parsedDTO11 != null) {
                moreVideo = parsedDTO11.getMoreVideo();
            } else {
                moreVideo = null;
            }
            PackParsedDTO parsedDTO12 = this.LIZJ.getParsedDTO();
            if (parsedDTO12 != null) {
                headerV2 = parsedDTO12.getHeaderV2();
            }
            return state.copy(listLIZJ, mapLJI, state.detailHeadVO, state.detailImageVOS, state.unifiedTipsVOS, state.guessUVOS, state.showGuessULike, bottomButtonVOLIZ, state.topRightControlsVO, state.halfStrandVO, state.questionnaireEntrance, pendantContainerVOLIZJ, state.showMoreEntrance, state.smallVideoWindowVO, state.shopFloatEntry, state.playBackEntryVO, headerV2, state.shopRecommends, state.IFindSameGoods, state.searchSuggest, state.scrollNodes, state.collapseInfo, state.loadingMore, state.hasMore, state.lastPageState, state.pendantsVOS, state.leftPanGuideVO, state.interactTime, state.addCartGuide, state.bottomTipsVisible, state.globalAction, jSONObjectLIZLLL, listLIZIZ, mapLIZJ, state.topNavVO, bottomNavVO, topBannerVO, state.titleSingleLineData, galleryVO, strLIZ, state.instantRevisionRecommendData, moreVideo, state.containerLayout);
        }
        return LIZIZ(LIZ(state), this.LIZJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0137 A[PHI: r43
      0x0137: PHI (r43v1 com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO) = 
      (r43v0 com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO)
      (r43v4 com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO)
     binds: [B:39:0x0133, B:20:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.shopping.anchorv4.vm.AnchorV4State LIZIZ(com.bytedance.android.shopping.anchorv4.vm.AnchorV4State r61, com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO r62) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C328670Cnm.LIZIZ(com.bytedance.android.shopping.anchorv4.vm.AnchorV4State, com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO):com.bytedance.android.shopping.anchorv4.vm.AnchorV4State");
    }

    public C328670Cnm(AnchorV4VM viewModel, Map<String, ISlcAdapterItem> voParseCache, PackResponseDTO firstChunkData) {
        Boolean boolValueOf;
        List<String> collapseIgnoreList;
        ComponentDTO bottomButton;
        V4NativeParams nativeParams;
        PageConfig pageConfig;
        PageConfig pageConfig2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(voParseCache, "voParseCache");
        Intrinsics.checkNotNullParameter(firstChunkData, "firstChunkData");
        this.LIZ = viewModel;
        this.LIZIZ = voParseCache;
        this.LIZJ = firstChunkData;
        PackParsedDTO parsedDTO = firstChunkData.getParsedDTO();
        if (parsedDTO != null && (pageConfig2 = parsedDTO.getPageConfig()) != null) {
            boolValueOf = Boolean.valueOf(pageConfig2.getCollapseDetail());
        } else {
            boolValueOf = null;
        }
        boolean zLJIIIIZZ = C337620D5h.LJIIIIZZ(boolValueOf);
        PackParsedDTO parsedDTO2 = firstChunkData.getParsedDTO();
        if (parsedDTO2 != null && (pageConfig = parsedDTO2.getPageConfig()) != null) {
            collapseIgnoreList = pageConfig.getCollapseIgnoreList();
        } else {
            collapseIgnoreList = null;
        }
        this.LJI = new C326790Ckk(zLJIIIIZZ, collapseIgnoreList);
        C325400CiV c325400CiV = BottomButtonVO.Companion;
        PackParsedDTO parsedDTO3 = firstChunkData.getParsedDTO();
        if (parsedDTO3 != null) {
            bottomButton = parsedDTO3.getBottomButton();
        } else {
            bottomButton = null;
        }
        AnchorV4Param anchorV4Param = viewModel.e;
        if (anchorV4Param != null) {
            nativeParams = anchorV4Param.getNativeParams();
        } else {
            nativeParams = null;
        }
        BottomButtonVO bottomButtonVO = (BottomButtonVO) viewModel.xl1(AFLambdaS359S0000000_7.get$arr$(90));
        c325400CiV.getClass();
        this.LJ = C325400CiV.LIZ(bottomButton, nativeParams, bottomButtonVO);
        C320580Caj c320580Caj = TopRightControlsVO.Companion;
        PackParsedDTO parsedDTO4 = firstChunkData.getParsedDTO();
        ComponentDTO topRightControls = parsedDTO4 != null ? parsedDTO4.getTopRightControls() : null;
        c320580Caj.getClass();
        this.LJFF = C320580Caj.LIZ(topRightControls);
        this.LJII = C326270Cju.LIZ(voParseCache, firstChunkData, zLJIIIIZZ);
        LIZLLL(firstChunkData);
        LIZJ();
    }
}
