package com.bytedance.android.livesdk.gift.platform.core.manager;

import O.O;
import X.AbstractC1639400sed;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1641850sia;
import X.C1643010skS;
import X.C1643280skt;
import X.C1643310skw;
import X.C1643570slM;
import X.C1643770slg;
import X.C1643810slk;
import X.C1644150smI;
import X.C1644540smv;
import X.C1644670sn8;
import X.C1644710snC;
import X.C1645910sp8;
import X.C1646440spz;
import X.C1648290ssy;
import X.C1650630swk;
import X.C21127317fI;
import X.C21201217rD;
import X.C21223317um;
import X.C945060aaj;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC15980067j;
import X.InterfaceC1631540sRx;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643320skx;
import X.InterfaceC1643410sl6;
import X.InterfaceC1645930spA;
import X.InterfaceC21216417tf;
import X.InterfaceC544290LGe;
import Y.AComparatorS812S0100000_32;
import Y.AConsumerS119S0100000_32;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.resources.AssetCleanStrategy;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.gift.GiftType;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetsUtils;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.download.TTDownloadException;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.BaseGetResourceException;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.Md5InvalidException;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.NetworkException;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.UnzipException;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.WriteStorageException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class GiftManagerKt {
    public static IGift LIZIZ;
    public static IImageModel LIZJ;
    public static boolean LJFF;
    public static Subscription LJIIIIZZ;
    public static C1643810slk LJIIIZ;
    public static boolean LJIIJJI;
    public static final Gson LJIILJJIL;
    public static long LJIILL;
    public static final Map<Integer, C1643570slM> LJIILLIIL;
    public static final Map<Long, C1643570slM> LJIIZILJ;
    public static C1643570slM LJIJ;
    public static final LongSparseArray<IGift> LJIJI;
    public static final SparseArray<LongSparseArray<IGift>> LJIJJ;
    public static final List<C1644540smv> LJIJJLI;
    public static final List<C1644710snC> LJIL;
    public static C1643570slM LJJ;
    public static final LongSparseArray<IGift> LJJI;
    public static C1643570slM LJJIFFI;
    public static final LongSparseArray<IGift> LJJII;
    public static IGift LJJIII;
    public static final GiftManagerKt LIZ = new GiftManagerKt();
    public static final HashMap<Long, IGift> LIZLLL = new HashMap<>();
    public static final HashMap<Long, C1644150smI> LJ = new HashMap<>();
    public static boolean LJI = true;
    public static final HashMap<String, Long> LJII = new HashMap<>();
    public static final HashSet<Integer> LJIIJ = new HashSet<>();
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(165));
    public static final C1643010skS LJIILIIL = new InterfaceC21216417tf() { // from class: X.0skS
        @Override // X.InterfaceC21216417tf
        public final void LIZIZ(BaseGetResourceException t2) throws JSONException {
            int errorCode;
            long j;
            Intrinsics.checkNotNullParameter(t2, "t");
            try {
                JSONObject jSONObject = new JSONObject();
                int resourceType = -1;
                if (t2 instanceof NetworkException) {
                    jSONObject.put("response_code", ((NetworkException) t2).getErrorCode());
                    errorCode = 1;
                } else if (t2 instanceof WriteStorageException) {
                    errorCode = 2;
                } else if (t2 instanceof Md5InvalidException) {
                    errorCode = 3;
                } else if (t2 instanceof UnzipException) {
                    errorCode = 4;
                } else if (t2 instanceof TTDownloadException) {
                    jSONObject.put("downloader_error_code", ((TTDownloadException) t2).getErrorCode());
                    errorCode = 5;
                } else {
                    errorCode = -1;
                }
                long size = -1;
                if (t2.getResourceRequest() != null) {
                    j = t2.getResourceRequest().LIZLLL;
                } else {
                    j = -1;
                }
                GiftManagerKt.LIZ.getClass();
                IAssetsModel iAssetsModelWa = GiftManagerKt.LJIJI().Wa(t2.getId());
                if (iAssetsModelWa != null) {
                    resourceType = iAssetsModelWa.getResourceType();
                    size = iAssetsModelWa.getSize();
                }
                jSONObject.put("gift_id", t2.getId());
                jSONObject.put("gift_type", resourceType);
                jSONObject.put("size", size);
                jSONObject.put("error_code", errorCode);
                jSONObject.put("error_desc", t2.toString());
                jSONObject.put("download_assets_from", j);
                C936910aNa.LJIIJJI("hotsoon_live_gift_resource_download_rate", 1, new JSONObject(), jSONObject);
                HashMap map = new HashMap(1);
                map.put("info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("hotsoon_live_gift_resource_download_failed", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    if (t2 instanceof TTDownloadException) {
                        errorCode = ((TTDownloadException) t2).getErrorCode();
                    }
                    if (resourceType == 8) {
                        C1643000skR.LIZ(Integer.valueOf(errorCode), Long.valueOf(t2.getId()), Long.valueOf(j), t2.toString());
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.man.GiftManagerKt$mGetResourceListener$1", "ofai", "org/json/JSONException", ProfileManager.VERSION);
            }
        }

        @Override // X.InterfaceC21216417tf
        public final void LIZJ(long j, final C21215217tT c21215217tT) throws Throwable {
            long j2;
            int resourceType;
            long size;
            Object objLJFF;
            final IAssetsModel iAssetsModelWa;
            AssetCleanStrategy cleanStrategy;
            long jLongValue;
            JSONObject jSONObject = new JSONObject();
            if (c21215217tT != null) {
                j2 = c21215217tT.LIZLLL;
            } else {
                j2 = -1;
            }
            GiftManagerKt.LIZ.getClass();
            IAssetsModel iAssetsModelWa2 = GiftManagerKt.LJIJI().Wa(j);
            if (iAssetsModelWa2 != null) {
                resourceType = iAssetsModelWa2.getResourceType();
                size = iAssetsModelWa2.getSize();
            } else {
                resourceType = -1;
                size = -1;
            }
            try {
                jSONObject.put("gift_id", j);
                jSONObject.put("gift_type", resourceType);
                jSONObject.put("size", size);
                jSONObject.put("download_assets_from", j2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.man.GiftManagerKt$mGetResourceListener$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
            }
            C936910aNa.LJIIJJI("hotsoon_live_gift_resource_download_rate", 0, new JSONObject(), jSONObject);
            RxBus.LIZJ().LIZ(new C1450710nkI(j));
            HashMap map = new HashMap(1);
            map.put("resource_id", String.valueOf(j));
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF2 = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF2 != null) {
                ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("hotsoon_live_gift_resource_download_success", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                if (resourceType == 8) {
                    Long lValueOf = Long.valueOf(j);
                    Long lValueOf2 = Long.valueOf(j2);
                    JSONObject jSONObject2 = new JSONObject();
                    long jLongValue2 = 0;
                    if (lValueOf != null) {
                        jLongValue = lValueOf.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    C946760adT.LIZIZ(jSONObject2, "asset_id", Long.valueOf(jLongValue));
                    if (lValueOf2 != null) {
                        jLongValue2 = lValueOf2.longValue();
                    }
                    C946760adT.LIZIZ(jSONObject2, "download_assets_from", Long.valueOf(jLongValue2));
                    C1643000skR.LIZJ(0, C1640780sgr.LIZ("ttlive_download_befview_resource_status"), jSONObject2);
                }
                GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ != null) {
                    objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1641300shh.class);
                } else {
                    objLJFF = null;
                }
                final C1641300shh c1641300shh = (C1641300shh) objLJFF;
                if (c1641300shh != null && !C1640800sgt.LIZIZ().isEmpty() && c21215217tT != null && (iAssetsModelWa = c1641300shh.a.Wa(c21215217tT.LIZ)) != null && (cleanStrategy = iAssetsModelWa.getCleanStrategy()) != null && cleanStrategy.getCleanType() == 1) {
                    Single.create(new SingleOnSubscribe() { // from class: X.0shj
                        @Override // io.reactivex.SingleOnSubscribe
                        public final void subscribe(SingleEmitter<Object> it) {
                            String assetType;
                            int iLIZ;
                            int iLIZIZ;
                            Intrinsics.checkNotNullParameter(it, "it");
                            C1641300shh c1641300shh2 = c1641300shh;
                            HashMap<String, C944970aaa> map2 = c1641300shh2.b;
                            IAssetsModel iAssetsModel = iAssetsModelWa;
                            C21215217tT c21215217tT2 = c21215217tT;
                            synchronized (map2) {
                                AssetCleanStrategy cleanStrategy2 = iAssetsModel.getCleanStrategy();
                                if (cleanStrategy2 == null || (assetType = cleanStrategy2.getAssetType()) == null) {
                                    assetType = "";
                                }
                                String strLIZIZ = new C1642030sis().LIZIZ(c21215217tT2);
                                long jLIZ = C0PPS.LIZ(new File(strLIZIZ)) / 1024;
                                if (jLIZ > 0 && C1640800sgt.LIZIZ().get(assetType) != null) {
                                    C944970aaa c944970aaa = c1641300shh2.b.get(assetType);
                                    if (c944970aaa == null) {
                                        C1641330shk c1641330shk = C1640800sgt.LIZIZ().get(assetType);
                                        if (c1641330shk != null) {
                                            iLIZIZ = c1641330shk.LIZIZ();
                                        } else {
                                            iLIZIZ = 1;
                                        }
                                        c944970aaa = new C944970aaa(iLIZIZ);
                                    }
                                    C1641330shk c1641330shk2 = C1640800sgt.LIZIZ().get(assetType);
                                    if (c1641330shk2 != null) {
                                        iLIZ = c1641330shk2.LIZ();
                                    } else {
                                        iLIZ = 0;
                                    }
                                    c944970aaa.LIZ = iLIZ;
                                    c944970aaa.put(Long.valueOf(c21215217tT2.LIZ), new Pair(Integer.valueOf((int) jLIZ), strLIZIZ));
                                    c1641300shh2.b.put(assetType, c944970aaa);
                                    c1641300shh2.LIZ("updateCachePool");
                                    c1641300shh2.LIZIZ();
                                }
                            }
                        }
                    }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    };

    public static AssetsService LJIJI() {
        return (AssetsService) C1486800ogV.LIZ(AssetsService.class);
    }

    public static List LJIIIZ() {
        List<IGiftPage> list;
        C1643570slM c1643570slM = LJJ;
        if (c1643570slM != null && (list = c1643570slM.LIZJ) != null) {
            return new ArrayList(list);
        }
        return new ArrayList();
    }

    public static List LJIIJ() {
        List<IGiftPage> list;
        C1643570slM c1643570slM = LJJIFFI;
        if (c1643570slM != null && (list = c1643570slM.LIZJ) != null) {
            return new ArrayList(list);
        }
        return new ArrayList();
    }

    public static Map LJIIJJI() {
        if (!GiftUtilsKt.LJIJJLI()) {
            return ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).getExtraParam();
        }
        C1643810slk c1643810slk = LJIIIZ;
        if (c1643810slk != null) {
            return c1643810slk.LIZ;
        }
        return null;
    }

    public static InterfaceC1642330sjM LJIJJLI() {
        InterfaceC15980067j.LJJLIL.getClass();
        return (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
    }

    public static boolean LJJIII() {
        C1643310skw c1643310skw = (C1643310skw) C1486800ogV.LIZ(C1643310skw.class);
        if (!GiftUtilsKt.LJIJJLI()) {
            if (c1643310skw.b != null) {
                return true;
            }
            return false;
        }
        if (LIZIZ != null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final IGift LJIIL() {
        C1643310skw c1643310skw = (C1643310skw) C1486800ogV.LIZ(C1643310skw.class);
        if (!GiftUtilsKt.LJIJJLI()) {
            IGift iGiftLIZ = c1643310skw.LIZ();
            IGift iGift = c1643310skw.b;
            if (iGift != null) {
                return iGift;
            }
            return iGiftLIZ;
        }
        LIZ.getClass();
        IGift iGiftLJIILIIL = LJIILIIL();
        IGift iGift2 = LIZIZ;
        if (iGift2 != null) {
            return iGift2;
        }
        return iGiftLJIILIIL;
    }

    public static IGift LJIILIIL() {
        IRoom room;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || (room = interfaceC1642330sjM.k6()) == null) {
            return null;
        }
        return LIZLLL.get(Long.valueOf(room.getId()));
    }

    @JvmStatic
    public static final List<C1644710snC> LJIILL() {
        if (!GiftUtilsKt.LJIJJLI()) {
            return ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).LJIJI();
        }
        List<C1644710snC> list = LJIL;
        Collections.sort(list, new AComparatorS812S0100000_32((Function2) AFLambdaS445S0000000_32.get$arr$(14), 5));
        return new ArrayList(list);
    }

    public static List LJJ() {
        List<IGiftPage> listEmptyList;
        C1486800ogV.LIZ(C1643770slg.class);
        if (!GiftUtilsKt.LJIJJLI()) {
            return new ArrayList();
        }
        C1643570slM c1643570slM = LJIJ;
        if (c1643570slM != null && !Lists.isEmpty(c1643570slM.LIZJ)) {
            C1643570slM c1643570slM2 = LJIJ;
            if (c1643570slM2 == null || (listEmptyList = c1643570slM2.LIZJ) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            return new ArrayList(listEmptyList);
        }
        return new ArrayList();
    }

    public static boolean LJJII() {
        C1486800ogV.LIZ(C1643770slg.class);
        if (!GiftUtilsKt.LJIJJLI()) {
            ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).isGiftListLoaded();
        }
        List listLJIILLIIL = LJIILLIIL();
        if (listLJIILLIIL != null && !listLJIILLIIL.isEmpty()) {
            return true;
        }
        return false;
    }

    public static List LJIILLIIL() {
        int orientation;
        C1643570slM c1643570slM;
        IRoom room;
        if (!GiftUtilsKt.LJIJJLI()) {
            return ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).b().LIZ;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
            orientation = room.getOrientation();
        } else {
            orientation = 0;
        }
        if (C1648290ssy.LJIJ()) {
            c1643570slM = LJJ;
        } else if (C1648290ssy.LJIJI()) {
            c1643570slM = LJJIFFI;
        } else {
            c1643570slM = (C1643570slM) ((HashMap) LJIILLIIL).get(Integer.valueOf(orientation));
        }
        if (c1643570slM != null && !Lists.isEmpty(c1643570slM.LIZJ)) {
            return new ArrayList(c1643570slM.LIZJ);
        }
        return new ArrayList();
    }

    public static C1644150smI LJIL() {
        IRoom room;
        C1643310skw c1643310skw = (C1643310skw) C1486800ogV.LIZ(C1643310skw.class);
        if (!GiftUtilsKt.LJIJJLI()) {
            return c1643310skw.LJIIIZ();
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || (room = interfaceC1642330sjM.k6()) == null) {
            return null;
        }
        HashMap<Long, C1644150smI> map = LJ;
        if (!map.containsKey(Long.valueOf(room.getId()))) {
            return null;
        }
        return map.get(Long.valueOf(room.getId()));
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0skS] */
    static {
        if (GiftUtilsKt.LJIJJLI()) {
            LJJIIJ();
        }
        try {
            ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).initGiftResourceManager(C1621630sBy.LJI());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.man.gif2", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        InterfaceC1645930spA interfaceC1645930spALIZ = C1645910sp8.LIZ();
        if (interfaceC1645930spALIZ != null) {
            interfaceC1645930spALIZ.LIZJ(LJIILIIL);
        }
        LJIILJJIL = GsonHelper.get();
        LJIILLIIL = new HashMap();
        LJIIZILJ = new HashMap();
        LJIJI = new LongSparseArray<>();
        LJIJJ = new SparseArray<>();
        LJIJJLI = new ArrayList();
        LJIL = new ArrayList();
        LJJI = new LongSparseArray<>();
        LJJII = new LongSparseArray<>();
    }

    public static long LJIILJJIL() {
        IRoom room;
        IRoom room2;
        C1643310skw c1643310skw = (C1643310skw) C1486800ogV.LIZ(C1643310skw.class);
        if (!GiftUtilsKt.LJIJJLI()) {
            InterfaceC1642330sjM interfaceC1642330sjMLIZLLL = c1643310skw.LIZLLL();
            if (interfaceC1642330sjMLIZLLL == null || (room2 = interfaceC1642330sjMLIZLLL.k6()) == null) {
                return 0L;
            }
            long id = room2.getId();
            if (!c1643310skw.a.containsKey(Long.valueOf(id)) || c1643310skw.a.get(Long.valueOf(id)) == null) {
                return 0L;
            }
            C1644150smI c1644150smI = c1643310skw.a.get(Long.valueOf(id));
            Objects.requireNonNull(c1644150smI);
            return c1644150smI.LJFF;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || (room = interfaceC1642330sjM.k6()) == null) {
            return 0L;
        }
        long id2 = room.getId();
        HashMap<Long, C1644150smI> map = LJ;
        if (!map.containsKey(Long.valueOf(id2)) || map.get(Long.valueOf(id2)) == null) {
            return 0L;
        }
        C1644150smI c1644150smI2 = map.get(Long.valueOf(id2));
        Objects.requireNonNull(c1644150smI2);
        return c1644150smI2.LJFF;
    }

    public static void LJJIIJ() {
        if (C1646440spz.LJIIIIZZ().LJ()) {
            if (!LJFF) {
                LJFF = true;
                Single.create(new SingleOnSubscribe() { // from class: X.0sJq
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<Map<Integer, C1643570slM>> singleEmitter) throws NumberFormatException {
                        HashSet<String> hashSetLJIIJ;
                        boolean z;
                        String str;
                        Intrinsics.checkNotNullParameter(singleEmitter, "singleEmitter");
                        if (C1646440spz.LJIIIIZZ().LJFF()) {
                            hashSetLJIIJ = (HashSet) C1649330sue.LJJ.getValue(null, C1649330sue.LIZ[22]);
                            z = true;
                        } else {
                            hashSetLJIIJ = C1649330sue.LJIIJ();
                            z = false;
                        }
                        if (hashSetLJIIJ == null) {
                            hashSetLJIIJ = new HashSet<>();
                        }
                        HashMap map = new HashMap(4);
                        Iterator<String> it = hashSetLJIIJ.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            String next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            int i = Integer.parseInt(next);
                            if (z) {
                                GiftManagerKt.LIZ.getClass();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("gift_list_response_v2_");
                                sb.append(i);
                                str = (String) new PluginProperty(StringBuilderCache.release(sb), "").LIZ();
                            } else {
                                GiftManagerKt.LIZ.getClass();
                                str = (String) GiftManagerKt.LJIJJ(i).LIZ();
                            }
                            if (str != null && str.length() != 0) {
                                try {
                                    C1643570slM c1643570slM = (C1643570slM) GiftManagerKt.LJIILJJIL.fromJson(str, C1643570slM.class);
                                    if (c1643570slM != null) {
                                        map.put(Integer.valueOf(i), c1643570slM);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.man.GiftManagerKt$loadLocalV2$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                        singleEmitter.onSuccess(map);
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(188), 224), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(189), 224));
                return;
            }
            return;
        }
        Subscription subscription = LJIIIIZZ;
        if (subscription != null) {
            subscription.cancel();
        }
        Flowable.LJI(new InterfaceC544290LGe() { // from class: X.0sJr
            @Override // X.InterfaceC544290LGe
            public final void LIZ(FlowableEmitter<Map<Integer, C1643570slM>> emitter) throws NumberFormatException {
                Object objFromJson;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                HashSet<String> hashSetLJIIJ = C1649330sue.LJIIJ();
                HashMap map = new HashMap(4);
                Iterator<String> it = hashSetLJIIJ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    String next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    int i = Integer.parseInt(next);
                    GiftManagerKt.LIZ.getClass();
                    String str = (String) GiftManagerKt.LJIJJ(i).LIZ();
                    if (!StringUtils.isEmpty(str) && (objFromJson = GsonProtectorUtils.fromJson(GiftManagerKt.LJIILJJIL, str, (Class<Object>) C1643570slM.class)) != null) {
                        map.put(Integer.valueOf(i), objFromJson);
                    }
                }
                emitter.onNext(map);
                emitter.onComplete();
            }
        }, BackpressureStrategy.BUFFER).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).LJJIJIIJIL(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(186), 224), new AConsumerS119S0100000_32((Function1) AFLambdaS377S0000000_19.get$arr$(84), 224), new Action() { // from class: X.0sl1
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(187), 224));
    }

    public static PluginProperty LJIJJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gift_list_response_");
        sb.append(i);
        return new PluginProperty(StringBuilderCache.release(sb), "");
    }

    public static InterfaceC1631540sRx LJJIIZ(boolean z) {
        if (!z && !WidgetFrameworkOptHelper.LIZJ()) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            return new C945080aal();
        }
        return new C945060aaj();
    }

    public static void LJFF(Collection gifts) {
        Intrinsics.checkNotNullParameter(gifts, "gifts");
        if (!GiftUtilsKt.LJIJJLI()) {
            C1643280skt.LIZIZ(gifts);
            return;
        }
        InterfaceC1642330sjM interfaceC1642330sjMLJIJJLI = LJIJJLI();
        if (interfaceC1642330sjMLJIJJLI == null || interfaceC1642330sjMLJIJJLI.k6() == null) {
            Iterator it = gifts.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                if (LJJIFFI(((IGift) next).getId())) {
                    it.remove();
                }
            }
        }
    }

    public static void LJI(Collection collection) {
        if (!GiftUtilsKt.LJIJJLI()) {
            C1643280skt.LJ(collection);
            return;
        }
        if (collection == null) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
            if (!((IGift) next).isDisplayedOnPanel()) {
                it.remove();
            }
        }
    }

    public static List LJIIZILJ(Long l) {
        Object objLJFF;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1641850sia.class);
        } else {
            objLJFF = null;
        }
        C1641850sia c1641850sia = (C1641850sia) objLJFF;
        if (c1641850sia != null && !GiftUtilsKt.LJIJJLI()) {
            return c1641850sia.LIZIZ(l);
        }
        C1643570slM c1643570slM = (C1643570slM) ((HashMap) LJIIZILJ).get(l);
        if (c1643570slM != null && !Lists.isEmpty(c1643570slM.LIZJ)) {
            return new ArrayList(c1643570slM.LIZJ);
        }
        return new ArrayList();
    }

    @JvmStatic
    public static final GiftType LJIJ(Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() == 10) {
                return GiftType.GOLDEN_BEAN_CELL;
            }
            if (num.intValue() == 9) {
                return GiftType.FREE_CELL;
            }
            if (num.intValue() == 1) {
                return GiftType.NORMAL_GIFT;
            }
            if (num.intValue() == 5) {
                return GiftType.TASK_GIFT;
            }
            if (num.intValue() == 4) {
                return GiftType.STICKER_GIFT;
            }
            if (num.intValue() == 8) {
                return GiftType.MIDDLE_GIFT;
            }
            if (num.intValue() == 2) {
                return GiftType.SPECIAL_GIFT;
            }
            if (num.intValue() == 11) {
                return GiftType.GAME;
            }
            if (num.intValue() == 12) {
                return GiftType.BLIND_BOX;
            }
            if (num.intValue() == 13) {
                return GiftType.INTERACT_GIFT;
            }
            if (num.intValue() == 15) {
                return GiftType.MULTI_INTERACT;
            }
            return GiftType.UNKNOWN;
        }
        return GiftType.UNKNOWN;
    }

    public static void LJJI(Map map) {
        if (map != null && !map.isEmpty()) {
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                C1643570slM c1643570slM = (C1643570slM) map.get(Integer.valueOf(iIntValue));
                if (c1643570slM != null) {
                    LIZ(c1643570slM, iIntValue);
                    if (C1646440spz.LJIIIIZZ().LJ()) {
                        LIZIZ(c1643570slM, iIntValue);
                    }
                }
            }
            LJJIJLIJ((C1643570slM) ((HashMap) LJIILLIIL).get(0), false, true, 0);
        }
    }

    @JvmStatic
    public static final void LJJIIJZLJL(Long l) {
        LJIIJJI = false;
        C1643310skw c1643310skw = (C1643310skw) C1486800ogV.LIZ(C1643310skw.class);
        if (!GiftUtilsKt.LJIJJLI()) {
            if (((Boolean) C1646440spz.LJJLIIIJJI.getValue(null, C1646440spz.LIZ[61])).booleanValue()) {
                c1643310skw.d = false;
            }
            TypeIntrinsics.asMutableMap(c1643310skw.c).remove(l);
            TypeIntrinsics.asMutableMap(c1643310skw.a).remove(l);
            return;
        }
        TypeIntrinsics.asMutableMap(LIZLLL).remove(l);
        TypeIntrinsics.asMutableMap(LJ).remove(l);
    }

    public static void LJJIIZI(IGift gift) {
        IRoom room;
        Intrinsics.checkNotNullParameter(gift, "gift");
        if (LJIIJJI) {
            return;
        }
        C1643310skw c1643310skw = (C1643310skw) C1486800ogV.LIZ(C1643310skw.class);
        if (!GiftUtilsKt.LJIJJLI()) {
            c1643310skw.LJIIJ(gift);
            return;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
            LIZLLL.put(Long.valueOf(room.getId()), gift);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJIJIIJI(int r5) {
        /*
            boolean r0 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt.LJIJJLI()
            r3 = r5
            if (r0 != 0) goto Lb
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo.LJI(r3)
            return
        Lb:
            X.067i r0 = X.InterfaceC15980067j.LJJLIL
            r0.getClass()
            X.07bQ r1 = X.C15979067i.LIZ()
            java.lang.Class<X.0sjM> r0 = X.InterfaceC1642330sjM.class
            X.0frc r0 = X.C1486800ogV.LJ(r1, r0)
            X.0sjM r0 = (X.InterfaceC1642330sjM) r0
            if (r0 == 0) goto L44
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = r0.k6()
            if (r1 == 0) goto L45
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r1.getOwner()
            if (r0 == 0) goto L45
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r1.getOwner()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r5 = r0.getSecUid()
        L35:
            if (r1 == 0) goto L41
            long r1 = r1.getId()
        L3b:
            r0 = 0
            r4 = 0
            LJJIJIIJIL(r0, r1, r3, r4, r5)
            return
        L41:
            r1 = 0
            goto L3b
        L44:
            r1 = 0
        L45:
            java.lang.String r5 = ""
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LJJIJIIJI(int):void");
    }

    public static void LIZLLL(Collection gifts) {
        C1643570slM c1643570slM;
        List<IGiftPage> list;
        Intrinsics.checkNotNullParameter(gifts, "gifts");
        if (C1648290ssy.LJIJ() && LJJ != null) {
            Iterator it = gifts.iterator();
            ArrayList arrayList = new ArrayList();
            if (C1648290ssy.LJIJ() && (c1643570slM = LJJ) != null && (list = c1643570slM.LIZJ) != null) {
                for (IGiftPage iGiftPage : list) {
                    if (iGiftPage.getGifts() != null) {
                        for (IGift iGift : iGiftPage.getGifts()) {
                            Intrinsics.checkNotNullExpressionValue(iGift, "next(...)");
                            IGift iGift2 = iGift;
                            if (iGift2.isDisplayedOnPanel()) {
                                arrayList.add(Long.valueOf(iGift2.getId()));
                            }
                        }
                    }
                }
            }
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                if (!arrayList.contains(Long.valueOf(((IGift) next).getId()))) {
                    it.remove();
                }
            }
        }
    }

    public static void LJ(Collection gifts) {
        C1643570slM c1643570slM;
        List<IGiftPage> list;
        Intrinsics.checkNotNullParameter(gifts, "gifts");
        if (C1648290ssy.LJIJI() && LJJIFFI != null) {
            Iterator it = gifts.iterator();
            ArrayList arrayList = new ArrayList();
            if (C1648290ssy.LJIJI() && (c1643570slM = LJJIFFI) != null && (list = c1643570slM.LIZJ) != null) {
                for (IGiftPage iGiftPage : list) {
                    if (iGiftPage.getGifts() != null) {
                        for (IGift iGift : iGiftPage.getGifts()) {
                            Intrinsics.checkNotNullExpressionValue(iGift, "next(...)");
                            IGift iGift2 = iGift;
                            if (iGift2.isDisplayedOnPanel()) {
                                arrayList.add(Long.valueOf(iGift2.getId()));
                            }
                        }
                    }
                }
            }
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                if (!arrayList.contains(Long.valueOf(((IGift) next).getId()))) {
                    it.remove();
                }
            }
        }
    }

    public static boolean LJJIFFI(long j) {
        if (!GiftUtilsKt.LJIJJLI()) {
            IGift iGiftLJIIIIZZ = LJIIIIZZ(j, null);
            if (iGiftLJIIIIZZ != null) {
                if (iGiftLJIIIIZZ.getType() == 2 || iGiftLJIIIIZZ.getType() == 8 || iGiftLJIIIIZZ.getType() == 11 || iGiftLJIIIIZZ.getType() == 13) {
                    Iterator<Long> it = iGiftLJIIIIZZ.getAssetIds().iterator();
                    while (it.hasNext()) {
                        long jLongValue = it.next().longValue();
                        if (((AssetsService) C1486800ogV.LIZ(AssetsService.class)).V9(jLongValue)) {
                            IAssetsModel iAssetsModelWa = ((AssetsService) C1486800ogV.LIZ(AssetsService.class)).Wa(jLongValue);
                            if (iAssetsModelWa != null && iAssetsModelWa.getResourceType() == 8) {
                                return true;
                            }
                        } else {
                            return false;
                        }
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        IGift iGiftLJIIIIZZ2 = LJIIIIZZ(j, null);
        if (iGiftLJIIIIZZ2 == null) {
            return false;
        }
        if (iGiftLJIIIIZZ2.getType() != 2 && iGiftLJIIIIZZ2.getType() != 8 && iGiftLJIIIIZZ2.getType() != 11 && iGiftLJIIIIZZ2.getType() != 13) {
            return false;
        }
        Iterator<Long> it2 = iGiftLJIIIIZZ2.getAssetIds().iterator();
        while (it2.hasNext()) {
            long jLongValue2 = it2.next().longValue();
            if (!LJIJI().V9(jLongValue2)) {
                break;
            }
            IAssetsModel iAssetsModelWa2 = LJIJI().Wa(jLongValue2);
            if (iAssetsModelWa2 != null && iAssetsModelWa2.getResourceType() == 8) {
                return true;
            }
        }
        return false;
    }

    public static void LIZIZ(C1643570slM c1643570slM, int i) {
        ((HashMap) LJIILLIIL).put(Integer.valueOf(i), c1643570slM);
        LJIJ = c1643570slM;
        LJIJI.clear();
        ArrayList arrayList = new ArrayList();
        Iterator it = LJJ().iterator();
        while (it.hasNext()) {
            arrayList.addAll(((IGiftPage) it.next()).getGifts());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            IGift iGift = (IGift) it2.next();
            LJIJI.append(iGift.getId(), iGift);
        }
    }

    public static void LJJIJ(boolean z, IGift gift) {
        IRoom room;
        Intrinsics.checkNotNullParameter(gift, "gift");
        LJIIJJI = z;
        C1643310skw c1643310skw = (C1643310skw) C1486800ogV.LIZ(C1643310skw.class);
        if (!GiftUtilsKt.LJIJJLI()) {
            c1643310skw.d = z;
            c1643310skw.LJIIJ(gift);
            return;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
            LIZLLL.put(Long.valueOf(room.getId()), gift);
        }
    }

    public static void LIZ(C1643570slM c1643570slM, int i) {
        if (c1643570slM == null) {
            return;
        }
        ((HashMap) LJIILLIIL).put(Integer.valueOf(i), c1643570slM);
        SparseArray<LongSparseArray<IGift>> sparseArray = LJIJJ;
        LongSparseArray<IGift> longSparseArray = sparseArray.get(i);
        if (longSparseArray != null) {
            longSparseArray.clear();
        } else {
            longSparseArray = new LongSparseArray<>();
            sparseArray.append(i, longSparseArray);
        }
        ArrayList arrayList = new ArrayList();
        List<IGiftPage> list = c1643570slM.LIZJ;
        if (list != null) {
            Iterator<IGiftPage> it = list.iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().getGifts());
            }
        }
        LJII.clear();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            IGift iGift = (IGift) it2.next();
            longSparseArray.append(iGift.getId(), iGift);
            if (!Lists.isEmpty(iGift.getTriggerWords())) {
                Iterator<String> it3 = iGift.getTriggerWords().iterator();
                while (it3.hasNext()) {
                    LJII.put(it3.next(), Long.valueOf(iGift.getId()));
                }
            }
        }
    }

    @JvmStatic
    public static final IGift LJIIIIZZ(long j, Integer num) {
        int orientation;
        IRoom room;
        GiftContext giftContextLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl1;
        IGift iGift = null;
        if (j <= 0) {
            return null;
        }
        C1486800ogV.LIZ(C1643770slg.class);
        if (!GiftUtilsKt.LJIJJLI()) {
            return ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).h1(j, num);
        }
        if (C1644670sn8.LIZIZ() != null && (giftContextLIZIZ = C1644670sn8.LIZIZ()) != null && (interfaceC1162204ZtKl1 = giftContextLIZIZ.Kl1()) != null && interfaceC1162204ZtKl1.getValue().booleanValue()) {
            try {
                return LJIJI.get(j);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.man.gif2", "fingibid", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (C1648290ssy.LJIJ()) {
            try {
                return LJJI.get(j);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.gi.pla.co.man.gif2", "fingibid", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        if (C1648290ssy.LJIJI()) {
            try {
                return LJJII.get(j);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.li.gi.pla.co.man.gif2", "fingibid", "java/lang/Exception", ProfileManager.VERSION);
                C21223317um.LIZ("GiftManager", O.C("findGiftById LongSparseArray exception: ", e3.getMessage()));
            }
        }
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
            orientation = room.getOrientation();
        } else {
            orientation = 0;
        }
        LongSparseArray<IGift> longSparseArray = LJIJJ.get(orientation);
        if (longSparseArray == null) {
            GiftManagerKt giftManagerKt = LIZ;
            IGift iGift2 = LJJIII;
            if (iGift2 == null || iGift2.getId() != j) {
                return null;
            }
            return LJJIII;
        }
        try {
            IGift iGift3 = longSparseArray.get(j);
            if (iGift3 == null) {
                GiftManagerKt giftManagerKt2 = LIZ;
                IGift iGift4 = LJJIII;
                if (iGift4 == null || iGift4.getId() != j) {
                    return null;
                }
                iGift = LJJIII;
                return iGift;
            }
            return iGift3;
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.gi.pla.co.man.gif2", "fingibid", "java/lang/Exception", ProfileManager.VERSION);
            C21223317um.LIZ("GiftManager", O.C("findGiftById LongSparseArray exception: ", e4.getMessage()));
            return iGift;
        }
    }

    public static int LJII(Collection collection, boolean z) {
        List<Long> notSupportGiftId;
        List<Long> optionalAssetIds;
        List<Long> notSupportGiftId2;
        if (!GiftUtilsKt.LJIJJLI()) {
            return C1643280skt.LJFF(collection, z, null);
        }
        if (collection == null) {
            return 0;
        }
        C1646440spz.LJIILL();
        InterfaceC1643410sl6 interfaceC1643410sl6LJIIIIZZ = C21201217rD.LJIIIIZZ();
        Iterator it = collection.iterator();
        boolean zLIZIZ = AssetsUtils.LIZIZ(z);
        C21127317fI c21127317fI = (C21127317fI) C1486800ogV.LIZ(C21127317fI.class);
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
            IGift iGift = (IGift) next;
            if (iGift.getId() == 998) {
                it.remove();
            } else if (zLIZIZ) {
                iGift.setFreeDisplay(true);
            } else {
                int resourceType = -1;
                if (iGift.getType() == 2 || iGift.getType() == 8 || iGift.getType() == 11 || iGift.getType() == 13 || iGift.getType() == 15) {
                    if (!iGift.isDisplayedOnPanel()) {
                        it.remove();
                    } else {
                        List<Long> assetIds = iGift.getAssetIds();
                        Iterator<Long> it2 = assetIds.iterator();
                        while (it2.hasNext()) {
                            long jLongValue = it2.next().longValue();
                            if (iGift.getOptionalAssetIds() == null || (optionalAssetIds = iGift.getOptionalAssetIds()) == null || !optionalAssetIds.contains(Long.valueOf(jLongValue))) {
                                if (!LJIJI().V9(jLongValue)) {
                                    if (interfaceC1643410sl6LJIIIIZZ.getEnable()) {
                                        IAssetsModel iAssetsModelWa = LJIJI().Wa(iGift.getPrimaryEffectId());
                                        if (iAssetsModelWa != null) {
                                            resourceType = iAssetsModelWa.getResourceType();
                                        }
                                        if (interfaceC1643410sl6LJIIIIZZ.getNotSupportGiftType().contains(Integer.valueOf(iGift.getType())) || interfaceC1643410sl6LJIIIIZZ.getNotSupportAssetType().contains(Integer.valueOf(resourceType)) || ((notSupportGiftId = interfaceC1643410sl6LJIIIIZZ.getNotSupportGiftId()) != null && notSupportGiftId.contains(Long.valueOf(iGift.getId())))) {
                                            Iterator<Long> it3 = assetIds.iterator();
                                            while (it3.hasNext()) {
                                                long jLongValue2 = it3.next().longValue();
                                                String strUi = LJIJI().Ui(jLongValue2);
                                                if (strUi != null) {
                                                    c21127317fI.LJIILIIL(jLongValue2, strUi, true);
                                                }
                                            }
                                        } else {
                                            iGift.setFreeDisplay(true);
                                        }
                                    }
                                    it.remove();
                                    i++;
                                }
                            }
                        }
                    }
                }
                if (iGift.getType() == 4 && z && iGift.getGiftSource() != 1 && !LJIJI().V9(iGift.getPrimaryEffectId())) {
                    if (interfaceC1643410sl6LJIIIIZZ.getEnable()) {
                        IAssetsModel iAssetsModelWa2 = LJIJI().Wa(iGift.getPrimaryEffectId());
                        if (iAssetsModelWa2 != null) {
                            resourceType = iAssetsModelWa2.getResourceType();
                        }
                        if (interfaceC1643410sl6LJIIIIZZ.getNotSupportGiftType().contains(Integer.valueOf(iGift.getType())) || interfaceC1643410sl6LJIIIIZZ.getNotSupportAssetType().contains(Integer.valueOf(resourceType)) || ((notSupportGiftId2 = interfaceC1643410sl6LJIIIIZZ.getNotSupportGiftId()) != null && notSupportGiftId2.contains(Long.valueOf(iGift.getId())))) {
                            i++;
                            it.remove();
                        }
                    } else {
                        i++;
                        it.remove();
                    }
                }
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIJLIJ(X.C1643570slM r7, boolean r8, boolean r9, int r10) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LJJIJLIJ(X.0slM, boolean, boolean, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJIJIIJIL(X.AbstractC1639400sed r15, long r16, int r18, boolean r19, java.lang.String r20) {
        /*
            r14 = 0
            boolean r0 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt.LJIJJLI()
            r11 = r19
            r10 = r18
            r5 = r16
            r4 = r15
            if (r0 != 0) goto L51
            com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt r0 = com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LIZ
            r0.getClass()
            X.0sjM r0 = LJIJJLI()
            if (r0 == 0) goto L4d
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r3 = r0.k6()
            if (r3 == 0) goto L4e
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r3.getOwner()
            if (r0 == 0) goto L4e
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r3.getOwner()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r7 = r0.getSecUid()
        L30:
            if (r3 == 0) goto L4a
            long r1 = r3.getId()
        L36:
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L48
            if (r3 == 0) goto L48
            int r8 = r3.getRoomLayout()
        L40:
            r2 = r4
            r3 = r5
            r5 = r10
            r6 = r11
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo.LJII(r2, r3, r5, r6, r7, r8)
            return
        L48:
            r8 = 0
            goto L40
        L4a:
            r1 = 0
            goto L36
        L4d:
            r3 = 0
        L4e:
            java.lang.String r7 = ""
            goto L30
        L51:
            com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt r0 = com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LIZ
            r9 = 1
            r0.getClass()
            r12 = r20
            r7 = r5
            r13 = r12
            LJJIJIL(r4, r5, r7, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LJJIJIIJIL(X.0sed, long, int, boolean, java.lang.String):void");
    }

    public static void LJJIJIL(AbstractC1639400sed abstractC1639400sed, long j, long j2, int i, int i2, boolean z, String str, String str2, IEpisode iEpisode) {
        LJJIJL(abstractC1639400sed, j, j2, i, i2, z, str, str2, iEpisode, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(final X.C1643570slM r9, long r10, boolean r12, long r13, final X.AbstractC1639400sed r15, long r16, boolean r18, java.lang.String r19, int r20, int r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LIZJ(X.0slM, long, boolean, long, X.0sed, long, boolean, java.lang.String, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0119 A[Catch: all -> 0x023b, TRY_LEAVE, TryCatch #4 {all -> 0x023b, blocks: (B:50:0x0100, B:52:0x0119), top: B:113:0x0100 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016a A[Catch: all -> 0x023d, TryCatch #6 {all -> 0x023d, blocks: (B:58:0x0134, B:60:0x013c, B:61:0x016a, B:63:0x0170, B:65:0x0176, B:67:0x017c, B:69:0x0184, B:71:0x018a, B:73:0x0190, B:74:0x0194, B:76:0x019b), top: B:117:0x0134 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ee A[Catch: all -> 0x0239, TryCatch #3 {all -> 0x0239, blocks: (B:78:0x01b9, B:81:0x01cc, B:84:0x01d5, B:86:0x01ee, B:87:0x020a, B:77:0x01a0), top: B:111:0x01a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0238  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIJL(X.AbstractC1639400sed r33, final long r34, final long r36, final int r38, final int r39, final boolean r40, java.lang.String r41, java.lang.String r42, com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode r43, long r44) {
        /*
            Method dump skipped, instructions count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LJJIJL(X.0sed, long, long, int, int, boolean, java.lang.String, java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode, long):void");
    }
}
