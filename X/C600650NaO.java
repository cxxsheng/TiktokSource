package X;

import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.JsonUtil;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.AuthorReputationDTO;
import com.bytedance.android.ec.store.common.headlive.StoreV3LiveRoomVO;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.store.product.ProductTabFirstScreenOpt;
import com.bytedance.android.ec.store.repository.vo.AuthorReputationVO;
import com.bytedance.android.shopping.store.home.entity.Blcok;
import com.bytedance.android.shopping.store.home.entity.ECAbnormalShopBasicInfo;
import com.bytedance.android.shopping.store.home.entity.ECShopAccountInfoModuleDTO;
import com.bytedance.android.shopping.store.home.entity.ECShopBasicInfoModuleDTO;
import com.bytedance.android.shopping.store.home.entity.ECShopBrandHeaderStyleDto;
import com.bytedance.android.shopping.store.home.entity.ECShopBrandModuleInfo;
import com.bytedance.android.shopping.store.home.entity.ECShopConfigInfoModuleDTO;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.entity.ECShopLiveTabHomeInfoModuleDTO;
import com.bytedance.android.shopping.store.home.entity.ECShopMediaInfoModuleDTO;
import com.bytedance.android.shopping.store.home.entity.ECShopModuleType;
import com.bytedance.android.shopping.store.home.entity.ECShopSellingPointDTO;
import com.bytedance.android.shopping.store.home.entity.ECShopShareInfoModuleDTO;
import com.bytedance.android.shopping.store.home.entity.Module;
import com.bytedance.android.shopping.store.home.entity.ServiceEntryInfo;
import com.bytedance.android.shopping.store.home.entity.ShopHeaderVideoInfo;
import com.bytedance.android.shopping.store.home.slice.ECStoreHeaderInfoSliceConfig;
import com.bytedance.android.shopping.store.repository.vo.ShopHeaderVideoInfoVO;
import com.bytedance.android.shopping.store.repository.vo.ShopHeaderVideoVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NaO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600650NaO {
    public static C0NXQ LIZ(ECShopHeadInfoBlock response) {
        Map<String, String> mapConvert2MapOrNull;
        Object objFromJson;
        Object objFromJson2;
        Module module;
        Object objFromJson3;
        Object objFromJson4;
        Object objFromJson5;
        Object objFromJson6;
        Object objFromJson7;
        Object objFromJson8;
        Object objFromJson9;
        Object objFromJson10;
        Object objFromJson11;
        Object objFromJson12;
        C600620NaL c600620NaL;
        C599710NXi c599710NXi;
        C600770Naa c600770Naa;
        C600060NYr c600060NYr;
        C0NX9 c0nx9;
        C600810Nae c600810Nae;
        C600760NaZ c600760NaZ;
        Map<String, String> extra;
        Map<String, ECStoreHeaderInfoSliceConfig> mapEmptyMap;
        String str;
        Object obj;
        Object objFromJson13;
        Blcok block;
        List<Module> moduleList;
        String strLIZ;
        String strLIZIZ;
        StoreV3LiveRoomVO storeV3LiveRoomVO;
        ArrayList arrayList;
        List<String> urlList;
        C600870Nak c600870Nak;
        C600850Nai c600850Nai;
        ServiceEntryInfo customServiceEntryInfo;
        List<String> urlList2;
        List<Module> moduleList2;
        Intrinsics.checkNotNullParameter(response, "response");
        Blcok block2 = response.getBlock();
        if (block2 != null && (moduleList2 = block2.getModuleList()) != null) {
            mapConvert2MapOrNull = null;
            objFromJson = null;
            objFromJson2 = null;
            module = null;
            objFromJson3 = null;
            objFromJson4 = null;
            objFromJson5 = null;
            objFromJson6 = null;
            objFromJson7 = null;
            objFromJson8 = null;
            objFromJson9 = null;
            objFromJson10 = null;
            objFromJson11 = null;
            objFromJson12 = null;
            for (Module module2 : moduleList2) {
                try {
                    String name = module2.getName();
                    try {
                        if (Intrinsics.areEqual(name, ECShopModuleType.ABNORMAL_SHOP_BASIC_INFO.getType())) {
                            objFromJson10 = new Gson().fromJson(module2.getData(), ECAbnormalShopBasicInfo.class);
                            objFromJson8 = objFromJson8;
                            objFromJson2 = objFromJson2;
                        } else if (Intrinsics.areEqual(name, ECShopModuleType.SHOPBASICINFO.getType())) {
                            objFromJson = new Gson().fromJson(module2.getData(), ECShopBasicInfoModuleDTO.class);
                            objFromJson8 = objFromJson8;
                            objFromJson2 = objFromJson2;
                        } else if (Intrinsics.areEqual(name, ECShopModuleType.SHOPACCOUNTINFO.getType())) {
                            objFromJson3 = new Gson().fromJson(module2.getData(), ECShopAccountInfoModuleDTO.class);
                            objFromJson8 = objFromJson8;
                            objFromJson2 = objFromJson2;
                        } else if (Intrinsics.areEqual(name, ECShopModuleType.SHOPLISTINFO.getType())) {
                            objFromJson4 = new Gson().fromJson(module2.getData(), C269320AaF.class);
                            objFromJson8 = objFromJson8;
                            objFromJson2 = objFromJson2;
                        } else if (Intrinsics.areEqual(name, ECShopModuleType.HOMECONFIGINFO.getType())) {
                            objFromJson5 = new Gson().fromJson(module2.getData(), ECShopConfigInfoModuleDTO.class);
                            objFromJson8 = objFromJson8;
                            objFromJson2 = objFromJson2;
                        } else if (Intrinsics.areEqual(name, ECShopModuleType.ABNORMAL_SHOP_HOME_CONFIG_INFO.getType())) {
                            objFromJson8 = objFromJson8;
                            objFromJson2 = new Gson().fromJson(module2.getData(), C0NXC.class);
                        } else if (Intrinsics.areEqual(name, ECShopModuleType.SHOPMEDIAINFO.getType())) {
                            objFromJson6 = new Gson().fromJson(module2.getData(), ECShopMediaInfoModuleDTO.class);
                            objFromJson8 = objFromJson8;
                            objFromJson2 = objFromJson2;
                        } else if (Intrinsics.areEqual(name, ECShopModuleType.SHOPHEADERSTYLE.getType())) {
                            objFromJson8 = new Gson().fromJson(module2.getData(), C0NYQ.class);
                            objFromJson2 = objFromJson2;
                        } else if (Intrinsics.areEqual(name, ECShopModuleType.SHOP_LIVE_TAB_INFO.getType())) {
                            objFromJson7 = new Gson().fromJson(module2.getData(), ECShopLiveTabHomeInfoModuleDTO.class);
                            objFromJson8 = objFromJson8;
                            objFromJson2 = objFromJson2;
                        } else if (Intrinsics.areEqual(name, ECShopModuleType.SHOP_SHARE_INFO.getType())) {
                            objFromJson9 = new Gson().fromJson(module2.getData(), ECShopShareInfoModuleDTO.class);
                            objFromJson8 = objFromJson8;
                            objFromJson2 = objFromJson2;
                        } else if (Intrinsics.areEqual(name, ECShopModuleType.SHOPINFOLYNX.getType())) {
                            module = module2;
                            objFromJson8 = objFromJson8;
                            objFromJson2 = objFromJson2;
                        } else if (Intrinsics.areEqual(name, ECShopModuleType.SHOPLOGEXTRA.getType())) {
                            mapConvert2MapOrNull = JsonUtil.INSTANCE.convert2MapOrNull(module2.getData());
                            objFromJson8 = objFromJson8;
                            objFromJson2 = objFromJson2;
                        } else if (Intrinsics.areEqual(name, ECShopModuleType.SHOP_BRAND_MODULE_INFO.getType())) {
                            objFromJson12 = new Gson().fromJson(module2.getData(), ECShopBrandModuleInfo.class);
                            objFromJson8 = objFromJson8;
                            objFromJson2 = objFromJson2;
                        } else {
                            objFromJson8 = objFromJson8;
                            objFromJson2 = objFromJson2;
                            if (Intrinsics.areEqual(name, ECShopModuleType.SHOP_BRAND_HEADER_STYLE.getType())) {
                                objFromJson11 = new Gson().fromJson(module2.getData(), ECShopBrandHeaderStyleDto.class);
                                objFromJson8 = objFromJson8;
                                objFromJson2 = objFromJson2;
                            }
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        th = th;
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hom.ent1.ecs113", "f", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } else {
            mapConvert2MapOrNull = null;
            objFromJson = null;
            objFromJson2 = null;
            module = null;
            objFromJson3 = null;
            objFromJson4 = null;
            objFromJson5 = null;
            objFromJson6 = null;
            objFromJson7 = null;
            objFromJson8 = null;
            objFromJson9 = null;
            objFromJson10 = null;
            objFromJson11 = null;
            objFromJson12 = null;
        }
        C0NXQ c0nxq = new C0NXQ();
        c0nxq.LJIILL = response;
        ECShopBasicInfoModuleDTO eCShopBasicInfoModuleDTO = (ECShopBasicInfoModuleDTO) objFromJson;
        if (eCShopBasicInfoModuleDTO != null) {
            c600620NaL = new C600620NaL();
            c600620NaL.LIZ = eCShopBasicInfoModuleDTO.getShopId();
            c600620NaL.LIZIZ = eCShopBasicInfoModuleDTO.getShopName();
            c600620NaL.LIZJ = eCShopBasicInfoModuleDTO.getShopLogo();
            eCShopBasicInfoModuleDTO.getBrandTag();
            C600790Nac c600790Nac = AuthorReputationVO.Companion;
            AuthorReputationDTO reputationDTO = eCShopBasicInfoModuleDTO.getReputationDTO();
            c600790Nac.getClass();
            c600620NaL.LJ = C600790Nac.LIZ(reputationDTO);
            c600620NaL.LJFF = eCShopBasicInfoModuleDTO.getShowSales();
            c600620NaL.LJI = eCShopBasicInfoModuleDTO.getShopValueInfo();
            c600620NaL.LJII = eCShopBasicInfoModuleDTO.getShopValueInfoWhite();
            c600620NaL.LJIIIIZZ = eCShopBasicInfoModuleDTO.getShopDisplayName();
            c600620NaL.LJIIIZ = eCShopBasicInfoModuleDTO.getTagList();
            eCShopBasicInfoModuleDTO.getShopLogoIcon();
            c600620NaL.LJIIJ = eCShopBasicInfoModuleDTO.getShopXZGInfo();
            c600620NaL.LJIIJJI = eCShopBasicInfoModuleDTO.getShopType();
            c600620NaL.LJIIL = eCShopBasicInfoModuleDTO.getHeaderStyleConfig();
            c600620NaL.LJIILIIL = eCShopBasicInfoModuleDTO.getShopTypeDescription();
            List<ECShopSellingPointDTO> shopSellingPoint = eCShopBasicInfoModuleDTO.getShopSellingPoint();
            if (shopSellingPoint == null) {
                shopSellingPoint = CollectionsKt__CollectionsKt.emptyList();
            }
            Intrinsics.checkNotNullParameter(shopSellingPoint, "<set-?>");
            c600620NaL.LJIILJJIL = shopSellingPoint;
            c600620NaL.LJIILL = eCShopBasicInfoModuleDTO.getTagV2List();
            c600620NaL.LJIILLIIL = eCShopBasicInfoModuleDTO.getTopTagList();
            c600620NaL.LJIIZILJ = eCShopBasicInfoModuleDTO.getWelfareCorpLabelDTO();
            c600620NaL.LJIJ = eCShopBasicInfoModuleDTO.getShopTags();
            ECUrlModel eCUrlModel = c600620NaL.LIZJ;
            if (eCUrlModel != null) {
                urlList2 = eCUrlModel.getUrlList();
            } else {
                urlList2 = null;
            }
            c600620NaL.LIZLLL = ImageExtensionsKt.LJJIII(urlList2, (C1886380z4z) ProductTabFirstScreenOpt.LIZ.getValue(), Integer.valueOf(ExtensionsKt.LIZ(40)), Integer.valueOf(ExtensionsKt.LIZ(40)), true);
        } else {
            c600620NaL = null;
        }
        c0nxq.LIZIZ = c600620NaL;
        ECShopAccountInfoModuleDTO eCShopAccountInfoModuleDTO = (ECShopAccountInfoModuleDTO) objFromJson3;
        if (eCShopAccountInfoModuleDTO != null) {
            c599710NXi = new C599710NXi();
            c599710NXi.LIZ = eCShopAccountInfoModuleDTO.getAuthorId();
            c599710NXi.LIZIZ = eCShopAccountInfoModuleDTO.getSecAuthorId();
            c599710NXi.LIZJ = eCShopAccountInfoModuleDTO.getFollowStatus();
            c599710NXi.LIZLLL = eCShopAccountInfoModuleDTO.getHideFollowBtn();
            c599710NXi.LJ = eCShopAccountInfoModuleDTO.getShowInfoColumn();
            eCShopAccountInfoModuleDTO.getFollowIconType();
            c599710NXi.LJFF = eCShopAccountInfoModuleDTO.getFollowGiftConfig();
            c599710NXi.LJI = eCShopAccountInfoModuleDTO.getEntranceInformation();
            c599710NXi.LJII = eCShopAccountInfoModuleDTO.getFansInfo();
            c599710NXi.LJIIIIZZ = eCShopAccountInfoModuleDTO.getAuthorAvatar();
            c599710NXi.LJIIIZ = eCShopAccountInfoModuleDTO.getAuthorNickName();
            c599710NXi.LJIIJ = eCShopAccountInfoModuleDTO.getFollowTaskText();
        } else {
            c599710NXi = null;
        }
        c0nxq.LIZJ = c599710NXi;
        C269320AaF c269320AaF = (C269320AaF) objFromJson4;
        if (c269320AaF != null) {
            c600770Naa = new C600770Naa();
            c600770Naa.LIZ = c269320AaF.LIZJ();
            c600770Naa.LIZIZ = c269320AaF.LIZLLL();
            c600770Naa.LIZJ = c269320AaF.LIZ();
            c600770Naa.LJ = c269320AaF.LIZIZ();
            c600770Naa.LIZLLL = c269320AaF.LJ();
        } else {
            c600770Naa = null;
        }
        c0nxq.LIZLLL = c600770Naa;
        ECShopConfigInfoModuleDTO eCShopConfigInfoModuleDTO = (ECShopConfigInfoModuleDTO) objFromJson5;
        if (eCShopConfigInfoModuleDTO != null) {
            c600060NYr = new C600060NYr();
            c600060NYr.LIZ = eCShopConfigInfoModuleDTO.getProductCount();
            c600060NYr.LIZIZ = eCShopConfigInfoModuleDTO.getStoreDetailUrl();
            c600060NYr.LIZJ = eCShopConfigInfoModuleDTO.getHideStoreDetailEntry();
            c600060NYr.LIZLLL = eCShopConfigInfoModuleDTO.getCartEntryConfig();
            c600060NYr.LJ = eCShopConfigInfoModuleDTO.getDisplaySearch();
            c600060NYr.LJFF = eCShopConfigInfoModuleDTO.getSearchHint();
            c600060NYr.LJI = eCShopConfigInfoModuleDTO.getOrderUrl();
            c600060NYr.LJII = eCShopConfigInfoModuleDTO.getCustomServiceEntryInfo();
            ServiceEntryInfo customServiceEntryInfo2 = eCShopConfigInfoModuleDTO.getCustomServiceEntryInfo();
            if ((customServiceEntryInfo2 != null && customServiceEntryInfo2.getIcon() != null) || ((customServiceEntryInfo = eCShopConfigInfoModuleDTO.getCustomServiceEntryInfo()) != null && customServiceEntryInfo.getSchema() != null)) {
                c600060NYr.LJII = eCShopConfigInfoModuleDTO.getCustomServiceEntryInfo();
            } else {
                ServiceEntryInfo serviceEntryInfo = new ServiceEntryInfo();
                serviceEntryInfo.setSchema(eCShopConfigInfoModuleDTO.getCustomServiceEntry());
                c600060NYr.LJII = serviceEntryInfo;
            }
            c600060NYr.LJIIIIZZ = eCShopConfigInfoModuleDTO.getTopSearchInfo();
            c600060NYr.LJIIIZ = eCShopConfigInfoModuleDTO.getHideLiveInfo();
            c600060NYr.LJIIJ = Boolean.valueOf(eCShopConfigInfoModuleDTO.getDisplayShopWindowEntry());
            c600060NYr.LJIIJJI = eCShopConfigInfoModuleDTO.getShopWindowUrl();
            c600060NYr.LJIIL = eCShopConfigInfoModuleDTO.getShopWindowProductCount();
            c600060NYr.LJIILIIL = eCShopConfigInfoModuleDTO.getRedpacketEntrance();
            c600060NYr.LJIILJJIL = eCShopConfigInfoModuleDTO.getRedirectSchema();
            c600060NYr.LJIILL = eCShopConfigInfoModuleDTO.getMoreEntryInfo();
        } else {
            c600060NYr = null;
        }
        c0nxq.LJ = c600060NYr;
        ECShopMediaInfoModuleDTO eCShopMediaInfoModuleDTO = (ECShopMediaInfoModuleDTO) objFromJson6;
        if (eCShopMediaInfoModuleDTO != null) {
            c0nx9 = new C0NX9();
            C600670NaQ liveInfo = eCShopMediaInfoModuleDTO.getLiveInfo();
            if (liveInfo != null) {
                StoreV3LiveRoomVO.Companion.getClass();
                storeV3LiveRoomVO = new StoreV3LiveRoomVO();
                storeV3LiveRoomVO.setRoomId(liveInfo.LJIIIIZZ());
                storeV3LiveRoomVO.setTitle(liveInfo.LJIIJ());
                storeV3LiveRoomVO.setCover(liveInfo.LIZIZ());
                storeV3LiveRoomVO.setStreamData(liveInfo.LJIIIZ());
                storeV3LiveRoomVO.setEnterUrl(liveInfo.LIZJ());
                storeV3LiveRoomVO.setAnchorId(liveInfo.LIZ());
                storeV3LiveRoomVO.setPopUrl(liveInfo.LJII());
                C21002084n c21002084nLJ = liveInfo.LJ();
                if (c21002084nLJ != null) {
                    c600870Nak = new C600870Nak();
                    c600870Nak.LIZ = c21002084nLJ.LIZ();
                    c600870Nak.LIZIZ = c21002084nLJ.LIZIZ();
                } else {
                    c600870Nak = null;
                }
                storeV3LiveRoomVO.setLiveGift(c600870Nak);
                C601030Nb0 c601030Nb0LJFF = liveInfo.LJFF();
                if (c601030Nb0LJFF != null) {
                    c600850Nai = new C600850Nai();
                    c600850Nai.LIZ = c601030Nb0LJFF.LIZIZ();
                    Integer numLIZ = c601030Nb0LJFF.LIZ();
                    if (numLIZ != null) {
                        numLIZ.intValue();
                    }
                } else {
                    c600850Nai = null;
                }
                storeV3LiveRoomVO.setLiveProduct(c600850Nai);
                storeV3LiveRoomVO.setLiveType(liveInfo.LJI());
                storeV3LiveRoomVO.setHasLiveTab(liveInfo.LIZLLL());
            } else {
                storeV3LiveRoomVO = null;
            }
            c0nx9.LIZ = storeV3LiveRoomVO;
            if (storeV3LiveRoomVO != null) {
                ECUrlModel cover = storeV3LiveRoomVO.getCover();
                if (cover != null) {
                    urlList = cover.getUrlList();
                } else {
                    urlList = null;
                }
                storeV3LiveRoomVO.setCoverImageRequest(ImageExtensionsKt.LJJIII(urlList, (C1886380z4z) ProductTabFirstScreenOpt.LIZ.getValue(), Integer.valueOf(ExtensionsKt.LIZ(Integer.valueOf(LivePhotoEditExperiments.DEFAULT))), Integer.valueOf(ExtensionsKt.LIZ(Integer.valueOf(LivePhotoEditExperiments.DEFAULT))), true));
            }
            C600930Naq c600930Naq = ShopHeaderVideoVO.Companion;
            List<ShopHeaderVideoInfo> videoInfos = eCShopMediaInfoModuleDTO.getVideoInfos();
            c600930Naq.getClass();
            ShopHeaderVideoVO shopHeaderVideoVO = new ShopHeaderVideoVO();
            if (videoInfos != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(videoInfos, 10));
                for (ShopHeaderVideoInfo dto : videoInfos) {
                    ShopHeaderVideoInfoVO.Companion.getClass();
                    Intrinsics.checkNotNullParameter(dto, "dto");
                    ShopHeaderVideoInfoVO shopHeaderVideoInfoVO = new ShopHeaderVideoInfoVO();
                    shopHeaderVideoInfoVO.setAwemedata(dto.getAwemeMoule());
                    arrayList.add(shopHeaderVideoInfoVO);
                }
            } else {
                arrayList = null;
            }
            shopHeaderVideoVO.setFeedData(arrayList);
            c0nx9.LIZIZ = shopHeaderVideoVO;
            c0nx9.LIZJ = eCShopMediaInfoModuleDTO.getShowType();
        } else {
            c0nx9 = null;
        }
        c0nxq.LJI = c0nx9;
        ECShopLiveTabHomeInfoModuleDTO eCShopLiveTabHomeInfoModuleDTO = (ECShopLiveTabHomeInfoModuleDTO) objFromJson7;
        if (eCShopLiveTabHomeInfoModuleDTO != null) {
            c600810Nae = new C600810Nae();
            StringBuilder sb = StringBuilderCache.get();
            C600880Nal shopDisplayName = eCShopLiveTabHomeInfoModuleDTO.getShopDisplayName();
            if (shopDisplayName != null) {
                strLIZ = shopDisplayName.LIZ();
            } else {
                strLIZ = null;
            }
            sb.append(strLIZ);
            C600880Nal shopDisplayName2 = eCShopLiveTabHomeInfoModuleDTO.getShopDisplayName();
            if (shopDisplayName2 == null || (strLIZIZ = shopDisplayName2.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            sb.append(strLIZIZ);
            StringBuilderCache.release(sb);
            eCShopLiveTabHomeInfoModuleDTO.getShopLogo();
            c600810Nae.LIZ = eCShopLiveTabHomeInfoModuleDTO.getTagList();
            eCShopLiveTabHomeInfoModuleDTO.getTagV2List();
            eCShopLiveTabHomeInfoModuleDTO.getShopXZGInfo();
            List<ECShopSellingPointDTO> shopSellingPoint2 = eCShopLiveTabHomeInfoModuleDTO.getShopSellingPoint();
            if (shopSellingPoint2 == null) {
                shopSellingPoint2 = CollectionsKt__CollectionsKt.emptyList();
            }
            Intrinsics.checkNotNullParameter(shopSellingPoint2, "<set-?>");
            c600810Nae.LIZIZ = shopSellingPoint2;
            eCShopLiveTabHomeInfoModuleDTO.getHeaderStyleConfig();
        } else {
            c600810Nae = null;
        }
        c0nxq.LJIIIIZZ = c600810Nae;
        ECShopShareInfoModuleDTO eCShopShareInfoModuleDTO = (ECShopShareInfoModuleDTO) objFromJson9;
        if (eCShopShareInfoModuleDTO != null) {
            c600760NaZ = new C600760NaZ();
            c600760NaZ.LIZ = eCShopShareInfoModuleDTO.getIcon();
            c600760NaZ.LIZIZ = eCShopShareInfoModuleDTO.getBubbleText();
            c600760NaZ.LIZJ = eCShopShareInfoModuleDTO.getBubbleDismissTime();
            c600760NaZ.LIZLLL = eCShopShareInfoModuleDTO.getBubbleMaxShowTimes();
            c600760NaZ.LJ = eCShopShareInfoModuleDTO.getShareQrCodeStyle();
            c600760NaZ.LJFF = eCShopShareInfoModuleDTO.getAnimationStyle();
        } else {
            c600760NaZ = null;
        }
        c0nxq.LJIIIZ = c600760NaZ;
        c0nxq.LIZ = (ECAbnormalShopBasicInfo) objFromJson10;
        c0nxq.LJFF = (C0NXC) objFromJson2;
        c0nxq.LJIIJJI = module;
        c0nxq.LJII = (C0NYQ) objFromJson8;
        c0nxq.LJIIL = mapConvert2MapOrNull;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Type type = new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Si
        }.getType();
        ECShopHeadInfoBlock eCShopHeadInfoBlock = c0nxq.LJIILL;
        if (eCShopHeadInfoBlock != null && (block = eCShopHeadInfoBlock.getBlock()) != null && (moduleList = block.getModuleList()) != null) {
            for (Module module3 : moduleList) {
                try {
                    Map map = (Map) GsonHelper.get().fromJson(module3.getData(), type);
                    Map<String, String> moduleExtra = module3.getModuleExtra();
                    if (moduleExtra == null) {
                        moduleExtra = MapsKt__MapsKt.emptyMap();
                    }
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("data", map);
                    try {
                        pairArr[1] = TuplesKt.to("module_extra", moduleExtra);
                        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                        String name2 = module3.getName();
                        if (name2 == null) {
                            name2 = "";
                        }
                        if (name2.length() > 0) {
                            linkedHashMap.put(name2, mapMapOf);
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        th = th3;
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hom.ent1.ECStoreHeaderInfoBlockVO", "getSliceInfoFromResponse", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        C600460Na5 c600460Na5 = new C600460Na5();
        c600460Na5.LIZIZ = linkedHashMap;
        C600490Na8 c600490Na8 = ECStoreHeaderInfoSliceConfig.Companion;
        ECShopHeadInfoBlock eCShopHeadInfoBlock2 = c0nxq.LJIILL;
        if (eCShopHeadInfoBlock2 != null) {
            extra = eCShopHeadInfoBlock2.getExtra();
        } else {
            extra = null;
        }
        c600490Na8.getClass();
        if (extra != null && (str = extra.get("slice_configs")) != null) {
            Type type2 = new TypeToken<Map<String, ? extends ECStoreHeaderInfoSliceConfig>>() { // from class: X.0Flf
            }.getType();
            Object objEmptyMap = MapsKt__MapsKt.emptyMap();
            try {
                objFromJson13 = GsonHelper.getDefault().fromJson(str, type2);
                Intrinsics.checkNotNullExpressionValue(objFromJson13, "fromJson(...)");
            } catch (Throwable th5) {
                th = th5;
            }
            try {
                Result.m1866constructorimpl(Unit.INSTANCE);
                obj = objFromJson13;
            } catch (Throwable th6) {
                th = th6;
                objEmptyMap = objFromJson13;
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hom.sl.ECStoreHeaderInfoSliceConfig$Companion", "createConfigMapFromExtra", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                obj = objEmptyMap;
                mapEmptyMap = (Map) obj;
                c600460Na5.LIZ = mapEmptyMap;
                c0nxq.LJIILLIIL = c600460Na5;
                c0nxq.LJIIJ = (ECShopBrandHeaderStyleDto) objFromJson11;
                c0nxq.LJIILJJIL = response.getExtra();
                c0nxq.LJIILIIL = (ECShopBrandModuleInfo) objFromJson12;
                return c0nxq;
            }
            mapEmptyMap = (Map) obj;
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        c600460Na5.LIZ = mapEmptyMap;
        c0nxq.LJIILLIIL = c600460Na5;
        c0nxq.LJIIJ = (ECShopBrandHeaderStyleDto) objFromJson11;
        c0nxq.LJIILJJIL = response.getExtra();
        c0nxq.LJIILIIL = (ECShopBrandModuleInfo) objFromJson12;
        return c0nxq;
    }
}
