package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.dito.AwemeDitoReporter;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import com.ss.android.ugc.aweme.poidetail.container.plugin.AbsBizDitoPlugin;
import com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider;
import com.ss.android.ugc.aweme.trade.goods.biz.common.frame.FrameInfo;
import com.ss.android.ugc.aweme.trade.goods.biz.delivery.plugin.GoodsDetailPrefetchDataPlugin;
import com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment;
import com.ss.android.ugc.aweme.trade.goods.container.impl.DefaultPreloadManagerProvider;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16OP, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16OP {
    public static final C16OP LIZ = new C16OP();
    public static final Map<String, C16OO> LIZIZ = new LinkedHashMap();
    public static final C16OL LIZJ = new C16OL();

    static {
        LIZIZ(PoiBizCode.DELIVER.bizCode, new C16OL() { // from class: X.16OM
            @Override // X.C16OL, X.C16OO
            public final C16MR LLLLLLJ() {
                return new DefaultCachePageProvider() { // from class: X.16Ny
                    public static final List<String> LIZIZ;

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider
                    public final List<String> LJIIIIZZ() {
                        List<String> list = LIZIZ;
                        if (list == null) {
                            return CollectionsKt__CollectionsKt.emptyList();
                        }
                        return list;
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider
                    public final long LJIIIZ() {
                        C20808216Nx c20808216Nx = C20807716Ns.LIZ;
                        return C20807716Ns.LIZ.LIZIZ();
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider
                    public final List<Map<String, String>> LJIIJ() {
                        C966690b9c c966690b9c = C966710b9e.LIZ;
                        return C966710b9e.LIZ.LIZ();
                    }

                    static {
                        List<String> list;
                        List listFilterNotNull;
                        C20808216Nx c20808216Nx = C20807716Ns.LIZ;
                        String[] strArrLIZ = C20807716Ns.LIZ.LIZ();
                        if (strArrLIZ != null && (listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(strArrLIZ)) != null) {
                            list = CollectionsKt___CollectionsKt.toList(listFilterNotNull);
                        } else {
                            list = null;
                        }
                        LIZIZ = list;
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider
                    public final List<String> LJIIJJI() {
                        C966690b9c c966690b9c = C966710b9e.LIZ;
                        List<String> listLIZIZ = C966710b9e.LIZ.LIZIZ();
                        if (listLIZIZ != null && (!listLIZIZ.isEmpty())) {
                            return listLIZIZ;
                        }
                        List<String> list = C1003490c6y.LIZIZ;
                        return C1003490c6y.LIZIZ;
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider, X.C16MR
                    public final boolean LIZIZ(DetailEnterPage detailEnterPage) {
                        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                        return C20807716Ns.LIZIZ();
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider, X.C16MR
                    public final boolean LIZLLL(InterfaceC1918100zu9 context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (C20807516Nq.LIZ() || ((C20807716Ns.LIZ() || C20807716Ns.LIZIZ()) && super.LIZLLL(context))) {
                            return true;
                        }
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider, X.C16MR
                    public final C16O9 LJI(InterfaceC1918100zu9 context) {
                        String str;
                        String str2;
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (C20807516Nq.LIZ()) {
                            Map<String, String> map = context.getInfo().b1;
                            if (map != null) {
                                str = (String) ((LinkedHashMap) map).get("activity_id");
                            } else {
                                str = null;
                            }
                            Map<String, String> map2 = context.getInfo().b1;
                            if (map2 != null) {
                                str2 = (String) ((LinkedHashMap) map2).get("poi_id");
                            } else {
                                str2 = null;
                            }
                            ConcurrentHashMap<InterfaceC1913610zmu, ConcurrentLinkedQueue<C16O1>> concurrentHashMap = C16W5.LIZ;
                            if (str2 == null) {
                                str2 = "";
                            }
                            if (str == null) {
                                str = "";
                            }
                            C16O1 c16o1LIZJ = C16W5.LIZJ(new C20322514Xc(str2, str, PoiBizCode.DELIVER.bizCode), new C20808416Nz((Integer) 1, "delivery_shelf", 4), AwemeDitoReporter.LIZ);
                            if (c16o1LIZJ == null) {
                                return null;
                            }
                            return new C16O9(c16o1LIZJ.LIZ, true, null, 4);
                        }
                        if (!C20807716Ns.LIZ() && !C20807716Ns.LIZIZ()) {
                            return null;
                        }
                        return super.LJI(context);
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider, X.C16MR
                    public final void LJFF(GoodsDetailBizContainerFragment context, DitoPage ditoPage) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (C20807716Ns.LIZ()) {
                            super.LJFF(context, ditoPage);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider, X.C16MR
                    public final DitoPage LIZ(String activityId, DetailEnterPage detailEnterPage, Map<String, String> params) {
                        Intrinsics.checkNotNullParameter(activityId, "activityId");
                        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (!C20807716Ns.LIZ() && !C20807716Ns.LIZIZ()) {
                            return null;
                        }
                        return super.LIZ(activityId, detailEnterPage, params);
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider, X.C16MR
                    public final void LJ(String activityId, DetailEnterPage detailEnterPage, Map<String, String> params, DitoPage ditoPage) {
                        Intrinsics.checkNotNullParameter(activityId, "activityId");
                        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (C20807716Ns.LIZIZ() || C20807716Ns.LIZ()) {
                            super.LJ(activityId, detailEnterPage, params, ditoPage);
                        }
                    }
                };
            }

            @Override // X.C16OL, X.C16OO
            public final C16PL k3() {
                return new C16O3() { // from class: X.16O0
                    @Override // X.C16O3, X.C16PL
                    public final List<AbsBizDitoPlugin> LIZIZ(InterfaceC1918100zu9 context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        ArrayList arrayList = new ArrayList();
                        if (C20807516Nq.LIZ()) {
                            arrayList.add(new GoodsDetailPrefetchDataPlugin());
                        }
                        return arrayList;
                    }
                };
            }

            @Override // X.C16OL, X.C16OO
            public final InterfaceC20806616Nh U() {
                if (ABManager.getInstance().getIntValue(true, "life_gd_preset_lynx_height_delivery", 31744, 0) == 1) {
                    return new C20806116Nc() { // from class: X.0zuA
                        {
                            PoiBizCode poiBizCode = PoiBizCode.DELIVER;
                        }

                        @Override // X.C20806116Nc
                        public final boolean LIZJ(String nodeTag) {
                            Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
                            C1918150zuE c1918150zuE = C1918150zuE.LIZ;
                            c1918150zuE.getClass();
                            C1918120zuB c1918120zuB = C1918150zuE.LIZIZ;
                            if (c1918120zuB.LIZ() == 1) {
                                c1918150zuE.getClass();
                                List<String> listLIZJ = c1918120zuB.LIZJ();
                                if (listLIZJ == null) {
                                    return false;
                                }
                                return listLIZJ.contains(nodeTag);
                            }
                            c1918150zuE.getClass();
                            if (c1918120zuB.LIZ() != 2) {
                                return false;
                            }
                            c1918150zuE.getClass();
                            List<String> listLIZIZ = c1918120zuB.LIZIZ();
                            if (listLIZIZ == null || listLIZIZ.isEmpty()) {
                                return true;
                            }
                            c1918150zuE.getClass();
                            return !c1918120zuB.LIZIZ().contains(nodeTag);
                        }
                    };
                }
                return new C20806516Ng();
            }

            @Override // X.C16OL, X.C16OO
            public final InterfaceC20811916Pi E3() {
                C966720b9f c966720b9fLIZLLL;
                String[] strArrLIZ;
                List list;
                String[] strArr = C16PJ.LIZ;
                ABManager aBManager = ABManager.getInstance();
                C1490560omZ c1490560omZ = C1490570oma.LIZ;
                C1490560omZ c1490560omZ2 = (C1490560omZ) aBManager.getValueSafely(true, "deliver_goods_detail_preload_ab", 31744, C1490560omZ.class, c1490560omZ);
                boolean zLIZIZ = false;
                if (c1490560omZ2 != null && c1490560omZ2.LIZ()) {
                    List listFilterNotNull = null;
                    C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                    if (c16pi != null && (c966720b9fLIZLLL = c16pi.LIZLLL()) != null && (strArrLIZ = c966720b9fLIZLLL.LIZ()) != null && (list = ArraysKt___ArraysKt.toList(strArrLIZ)) != null) {
                        listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
                    }
                    C1490560omZ c1490560omZ3 = (C1490560omZ) ABManager.getInstance().getValueSafely(true, "deliver_goods_detail_preload_ab", 31744, C1490560omZ.class, c1490560omZ);
                    if (c1490560omZ3 != null) {
                        zLIZIZ = c1490560omZ3.LIZIZ();
                    }
                    return new DefaultPreloadManagerProvider(new C1918070zu6(0, 0, listFilterNotNull, zLIZIZ, false, null, null, 231));
                }
                return super.E3();
            }
        });
        LIZIZ(PoiBizCode.TRIP.bizCode, new C16OL() { // from class: X.16OQ
            public static final C20806316Ne b = new C20806116Nc() { // from class: X.16Ne
                {
                    PoiBizCode poiBizCode = PoiBizCode.TRIP;
                }

                @Override // X.C20806116Nc, X.InterfaceC20806616Nh
                public final void LJIJJ() {
                    super.LJIJJ();
                    ALog.d("TripFrameInfoProvider", "store");
                }

                @Override // X.C20806116Nc, X.InterfaceC20806616Nh
                public final void init() {
                    super.init();
                    ALog.d("TripFrameInfoProvider", "init");
                }

                @Override // X.C20806116Nc
                public final boolean LIZJ(String nodeTag) {
                    Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
                    C966760b9j c966760b9j = C966610b9U.LIZ;
                    C966670b9a c966670b9a = C966610b9U.LIZJ;
                    if (!c966670b9a.LIZIZ.isEmpty()) {
                        return c966670b9a.LIZIZ.contains(nodeTag);
                    }
                    return !c966670b9a.LIZJ.contains(nodeTag);
                }

                @Override // X.C20806116Nc, X.InterfaceC20806616Nh
                public final FrameInfo LIZ(BaseDitoModel<?> baseDitoModel, InterfaceC20812616Pp provider) {
                    String str;
                    Integer numLIZIZ;
                    Intrinsics.checkNotNullParameter(provider, "provider");
                    if (baseDitoModel == null || (str = baseDitoModel.LIZIZ.LIZIZ) == null) {
                        str = "";
                    }
                    HashMap<String, String> mapLIZ = provider.LIZ();
                    FrameInfo frameInfoLIZ = super.LIZ(baseDitoModel, provider);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get: ");
                    sb.append(LIZLLL(str, mapLIZ));
                    sb.append(' ');
                    Integer numLIZ = null;
                    if (frameInfoLIZ != null) {
                        numLIZIZ = frameInfoLIZ.LIZIZ();
                    } else {
                        numLIZIZ = null;
                    }
                    sb.append(numLIZIZ);
                    sb.append(' ');
                    if (frameInfoLIZ != null) {
                        numLIZ = frameInfoLIZ.LIZ();
                    }
                    sb.append(numLIZ);
                    ALog.d("TripFrameInfoProvider", StringBuilderCache.release(sb));
                    return frameInfoLIZ;
                }

                @Override // X.C20806116Nc
                public final String LIZLLL(String nodeTag, HashMap<String, String> params) {
                    Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
                    Intrinsics.checkNotNullParameter(params, "params");
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(nodeTag);
                    String str = params.get("biz_code");
                    if (str != null && str.length() != 0) {
                        arrayList.add(str);
                    }
                    String str2 = params.get("industry_biz_type");
                    if (str2 != null && str2.length() != 0) {
                        arrayList.add(str2);
                    }
                    return CollectionsKt___CollectionsKt.joinToString$default(arrayList, "_", null, null, 0, null, null, 62, null);
                }

                @Override // X.C20806116Nc, X.InterfaceC20806616Nh
                public final void LIZIZ(BaseDitoModel<?> baseDitoModel, InterfaceC20812616Pp provider, int i, int i2) {
                    String str;
                    Intrinsics.checkNotNullParameter(provider, "provider");
                    super.LIZIZ(baseDitoModel, provider, i, i2);
                    if (baseDitoModel == null || (str = baseDitoModel.LIZIZ.LIZIZ) == null) {
                        str = "";
                    }
                    HashMap<String, String> mapLIZ = provider.LIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("set: ");
                    sb.append(LIZLLL(str, mapLIZ));
                    sb.append(' ');
                    sb.append(i);
                    sb.append(' ');
                    sb.append(i2);
                    ALog.d("TripFrameInfoProvider", StringBuilderCache.release(sb));
                }
            };
            public static final C20806516Ng c = new C20806516Ng();
            public final C966780b9l a = new DefaultCachePageProvider() { // from class: X.0b9l
                public final List<String> LIZIZ;

                @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider
                public final List<String> LJIIIIZZ() {
                    return this.LIZIZ;
                }

                @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider
                public final List<Map<String, String>> LJIIJ() {
                    C966760b9j c966760b9j = C966610b9U.LIZ;
                    return C966610b9U.LIZIZ.LJII;
                }

                @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider
                public final List<String> LJIIJJI() {
                    C966760b9j c966760b9j = C966610b9U.LIZ;
                    List<String> list = C966610b9U.LIZIZ.LJI;
                    if (list == null) {
                        return C1003490c6y.LIZIZ;
                    }
                    return list;
                }

                {
                    ArrayList arrayList = new ArrayList();
                    C966760b9j c966760b9j = C966610b9U.LIZ;
                    arrayList.addAll(C966610b9U.LIZIZ.LJ);
                    this.LIZIZ = arrayList;
                }

                @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider
                public final long LJIIIZ() {
                    C966760b9j c966760b9j = C966610b9U.LIZ;
                    if (C966610b9U.LIZIZ.LJFF == null) {
                        return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
                    }
                    return r0.intValue() * 1000;
                }

                @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider, X.C16MR
                public final boolean LIZLLL(InterfaceC1918100zu9 context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    C966760b9j c966760b9j = C966610b9U.LIZ;
                    return C966610b9U.LIZIZ.LIZ;
                }

                @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider, X.C16MR
                public final boolean LIZIZ(DetailEnterPage detailEnterPage) {
                    Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                    int i = C966790b9m.LIZ[detailEnterPage.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                return false;
                            }
                            C966760b9j c966760b9j = C966610b9U.LIZ;
                            return C966610b9U.LIZIZ.LIZLLL;
                        }
                        C966760b9j c966760b9j2 = C966610b9U.LIZ;
                        return C966610b9U.LIZIZ.LIZJ;
                    }
                    C966760b9j c966760b9j3 = C966610b9U.LIZ;
                    return C966610b9U.LIZIZ.LIZIZ;
                }

                @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider, X.C16MR
                public final void LJFF(GoodsDetailBizContainerFragment context, DitoPage ditoPage) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (!LIZIZ(DetailEnterPage.GOODSDETAIL)) {
                        return;
                    }
                    super.LJFF(context, ditoPage);
                }
            };

            @Override // X.C16OL, X.C16OO
            public final C16MR LLLLLLJ() {
                return this.a;
            }

            @Override // X.C16OL, X.C16OO
            public final InterfaceC20806616Nh U() {
                C966760b9j c966760b9j = C966610b9U.LIZ;
                if (C966610b9U.LIZJ.LIZ) {
                    return b;
                }
                return c;
            }

            @Override // X.C16OL, X.C16OO
            public final InterfaceC20811916Pi E3() {
                List listFilterNotNull;
                List list;
                String[] strArr;
                List list2;
                List listFilterNotNull2;
                List<String> list3 = C966520b9L.LIZ;
                C966760b9j c966760b9j = C966610b9U.LIZ;
                if (c966760b9j.LIZJ) {
                    C20809216Oh c20809216Oh = C20809516Ok.LIZ;
                    List<String> listLIZIZ = c20809216Oh.LIZIZ();
                    ArrayList arrayList = null;
                    if (listLIZIZ == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLIZIZ)) == null) {
                        String[] strArr2 = c966760b9j.LIZLLL;
                        if (strArr2 != null && (list = ArraysKt___ArraysKt.toList(strArr2)) != null) {
                            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
                        } else {
                            listFilterNotNull = null;
                        }
                    }
                    List<String> listLIZJ = c20809216Oh.LIZJ();
                    if ((listLIZJ != null && (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(listLIZJ)) != null) || ((strArr = c966760b9j.LJ) != null && (list2 = ArraysKt___ArraysKt.toList(strArr)) != null && (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(list2)) != null)) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull2, 10));
                        Iterator it = listFilterNotNull2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new C965400b7X((String) it.next()));
                        }
                    }
                    C16OV.LIZ.getClass();
                    C16P6 c16p6 = C16OV.LIZIZ;
                    Boolean boolLIZ = c16p6.LIZ();
                    Boolean boolLIZ2 = C20809516Ok.LIZ.LIZ();
                    if (boolLIZ2 == null) {
                        boolLIZ2 = c16p6.LIZLLL();
                    }
                    return new DefaultPreloadManagerProvider(new C1918070zu6(0, 0, listFilterNotNull, true, C966610b9U.LIZ.LIZ, arrayList, new C16P6(boolLIZ, boolLIZ2, c16p6.LIZJ(), c16p6.LIZIZ(), c16p6.LJ()), 7));
                }
                return super.E3();
            }
        });
        LIZIZ(PoiBizCode.FOOD.bizCode, new C16OL() { // from class: X.16OR
            @Override // X.C16OL, X.C16OO
            public final C16MR LLLLLLJ() {
                return new DefaultCachePageProvider() { // from class: X.16OZ
                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider
                    public final List<Map<String, String>> LJIIJ() {
                        String[] strArr = C16PJ.LIZ;
                        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                        if (c16pi == null) {
                            return null;
                        }
                        return c16pi.LIZIZ();
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider
                    public final List<String> LJIIIIZZ() {
                        String[] strArrLJIILLIIL;
                        List<String> listFilterNotNull;
                        String[] strArr = C16PJ.LIZ;
                        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                        if (c16pi != null && (strArrLJIILLIIL = c16pi.LJIILLIIL()) != null && (listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(strArrLJIILLIIL)) != null && (!listFilterNotNull.isEmpty())) {
                            return listFilterNotNull;
                        }
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"mainInfoGroup", "grouponDetail", "bookingInfoRuleCard"});
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider
                    public final long LJIIIZ() {
                        Integer numLJIIZILJ;
                        String[] strArr = C16PJ.LIZ;
                        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                        if (c16pi != null && (numLJIIZILJ = c16pi.LJIIZILJ()) != null) {
                            return numLJIIZILJ.intValue() * 1000;
                        }
                        return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider
                    public final List<String> LJIIJJI() {
                        String[] strArrLJIILL;
                        List list;
                        List<String> listFilterNotNull;
                        String[] strArr = C16PJ.LIZ;
                        List<String> list2 = null;
                        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                        if (c16pi != null && (strArrLJIILL = c16pi.LJIILL()) != null && (list = ArraysKt___ArraysKt.toList(strArrLJIILL)) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null) {
                            if (!listFilterNotNull.isEmpty()) {
                                list2 = listFilterNotNull;
                            }
                            List<String> list3 = list2;
                            if (list3 != null) {
                                return list3;
                            }
                        }
                        return C1003490c6y.LIZIZ;
                    }

                    public final boolean LJIILJJIL() {
                        boolean zBooleanValue;
                        Boolean boolLJJJJLI;
                        String[] strArr = C16PJ.LIZ;
                        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                        if (c16pi != null && (boolLJJJJLI = c16pi.LJJJJLI()) != null) {
                            zBooleanValue = boolLJJJJLI.booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        if (zBooleanValue && ABManager.getInstance().getIntValue(true, "gd_render_by_cache_food", 31744, 0) == 1) {
                            return true;
                        }
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider, X.C16MR
                    public final boolean LIZLLL(InterfaceC1918100zu9 context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (!LJIILJJIL()) {
                            return false;
                        }
                        if (!super.LIZLLL(context) && C13IZ.LIZ == null) {
                            return false;
                        }
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider, X.C16MR
                    public final boolean LIZIZ(DetailEnterPage detailEnterPage) {
                        Boolean boolLJJJJ;
                        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                        if (LJIILJJIL()) {
                            String[] strArr = C16PJ.LIZ;
                            C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                            if (c16pi == null || (boolLJJJJ = c16pi.LJJJJ()) == null || boolLJJJJ.booleanValue()) {
                                if (detailEnterPage == DetailEnterPage.LIVE) {
                                    if (ABManager.getInstance().getIntValue(true, "gd_precache_at_live_food", 31744, 0) == 1) {
                                        return true;
                                    }
                                } else if (detailEnterPage == DetailEnterPage.POI && C13IZ.LIZ != null) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                };
            }

            @Override // X.C16OL, X.C16OO
            public final InterfaceC20806616Nh U() {
                if (ABManager.getInstance().getIntValue(true, "gd_preset_lynx_height_food", 31744, 0) == 1) {
                    return new C20806116Nc() { // from class: X.0zuD
                        {
                            PoiBizCode poiBizCode = PoiBizCode.FOOD;
                        }

                        @Override // X.C20806116Nc
                        public final boolean LIZJ(String nodeTag) {
                            List<String> listLJJJJL;
                            Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
                            String[] strArr = C16PJ.LIZ;
                            C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                            if (c16pi == null || (listLJJJJL = c16pi.LJJJJL()) == null) {
                                listLJJJJL = C16PJ.LJII;
                            }
                            return !listLJJJJL.contains(nodeTag);
                        }
                    };
                }
                return new C20806516Ng();
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0038 A[PHI: r1
              0x0038: PHI (r1v3 java.util.List) = (r1v1 java.util.List), (r1v6 java.util.List) binds: [B:25:0x0076, B:15:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.C16OL, X.C16OO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.InterfaceC20811916Pi E3() {
                /*
                    r16 = this;
                    r4 = 0
                    X.16Oh r3 = X.C20809416Oj.LIZ
                    java.util.List r0 = r3.LIZIZ()
                    r9 = 0
                    if (r0 == 0) goto L7b
                    java.util.List r6 = kotlin.collections.CollectionsKt.filterNotNull(r0)
                Le:
                    java.lang.String r2 = "poi_trade_setting"
                    if (r6 != 0) goto L2c
                    java.lang.String[] r0 = X.C16PJ.LIZ
                    com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
                    java.lang.Class<X.16PI> r0 = X.C16PI.class
                    java.lang.Object r0 = r1.getValueSafely(r2, r0, r9)
                    X.16PI r0 = (X.C16PI) r0
                    if (r0 == 0) goto L79
                    java.lang.String[] r0 = r0.LJIJ()
                    if (r0 == 0) goto L79
                    java.util.List r6 = kotlin.collections.ArraysKt.filterNotNull(r0)
                L2c:
                    java.util.List r0 = r3.LIZJ()
                    if (r0 == 0) goto L5c
                    java.util.List r1 = kotlin.collections.CollectionsKt.filterNotNull(r0)
                    if (r1 == 0) goto L5c
                L38:
                    java.util.ArrayList r9 = new java.util.ArrayList
                    r0 = 10
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
                    r9.<init>(r0)
                    java.util.Iterator r2 = r1.iterator()
                L47:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L7d
                    java.lang.Object r1 = r2.next()
                    java.lang.String r1 = (java.lang.String) r1
                    X.0b7X r0 = new X.0b7X
                    r0.<init>(r1)
                    r9.add(r0)
                    goto L47
                L5c:
                    java.lang.String[] r0 = X.C16PJ.LIZ
                    com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
                    java.lang.Class<X.16PI> r0 = X.C16PI.class
                    java.lang.Object r0 = r1.getValueSafely(r2, r0, r9)
                    X.16PI r0 = (X.C16PI) r0
                    if (r0 == 0) goto L7d
                    java.lang.String[] r0 = r0.LJIJI()
                    if (r0 == 0) goto L7d
                    java.util.List r1 = kotlin.collections.ArraysKt.filterNotNull(r0)
                    if (r1 == 0) goto L7d
                    goto L38
                L79:
                    r6 = r9
                    goto L2c
                L7b:
                    r6 = r9
                    goto Le
                L7d:
                    X.16OU r0 = X.C16OU.LIZ
                    r0.getClass()
                    X.16P6 r1 = X.C16OU.LIZIZ
                    X.16P6 r10 = new X.16P6
                    java.lang.Boolean r11 = r1.LIZ()
                    X.16Oh r0 = X.C20809416Oj.LIZ
                    java.lang.Boolean r12 = r0.LIZ()
                    if (r12 != 0) goto L96
                    java.lang.Boolean r12 = r1.LIZLLL()
                L96:
                    java.lang.Integer r13 = r1.LIZJ()
                    java.lang.Boolean r14 = r1.LIZIZ()
                    java.lang.Boolean r15 = java.lang.Boolean.FALSE
                    r10.<init>(r11, r12, r13, r14, r15)
                    r11 = 55
                    X.0zu6 r3 = new X.0zu6
                    r5 = r4
                    r7 = r4
                    r8 = r4
                    r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
                    com.ss.android.ugc.aweme.trade.goods.container.impl.DefaultPreloadManagerProvider r0 = new com.ss.android.ugc.aweme.trade.goods.container.impl.DefaultPreloadManagerProvider
                    r0.<init>(r3)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C16OR.E3():X.16Pi");
            }
        });
        LIZIZ(PoiBizCode.GENERAL.bizCode, new C16OL() { // from class: X.16OS
            @Override // X.C16OL, X.C16OO
            public final C16MR LLLLLLJ() {
                return new DefaultCachePageProvider() { // from class: X.16OY
                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider
                    public final List<String> LJIIIIZZ() {
                        List<String> listLIZLLL;
                        C16OX c16ox = C16OW.LIZ;
                        C20808716Oc c20808716OcLIZ = C16OW.LIZ.LIZ();
                        if (c20808716OcLIZ == null || (listLIZLLL = c20808716OcLIZ.LIZLLL()) == null) {
                            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"mainInfoGroup", "grouponDetail", "bookingInfoRuleCard"});
                        }
                        return listLIZLLL;
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider
                    public final long LJIIIZ() {
                        Integer numLJFF;
                        C16OX c16ox = C16OW.LIZ;
                        C20808716Oc c20808716OcLIZ = C16OW.LIZ.LIZ();
                        if (c20808716OcLIZ != null && (numLJFF = c20808716OcLIZ.LJFF()) != null) {
                            return numLJFF.intValue() * 1000;
                        }
                        return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider
                    public final List<Map<String, String>> LJIIJ() {
                        C16OX c16ox = C16OW.LIZ;
                        C20808716Oc c20808716OcLIZ = C16OW.LIZ.LIZ();
                        if (c20808716OcLIZ != null) {
                            return c20808716OcLIZ.LIZ();
                        }
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider
                    public final List<String> LJIIJJI() {
                        List<String> listLJ;
                        C16OX c16ox = C16OW.LIZ;
                        C20808716Oc c20808716OcLIZ = C16OW.LIZ.LIZ();
                        if (c20808716OcLIZ == null || (listLJ = c20808716OcLIZ.LJ()) == null) {
                            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"activity_id", "detail_enter_page", "biz_code"});
                        }
                        return listLJ;
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider, X.C16MR
                    public final boolean LIZIZ(DetailEnterPage detailEnterPage) {
                        Boolean boolLIZJ;
                        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                        if (ABManager.getInstance().getIntValue(true, "general_cache_strategy_enable", 31744, 0) == 1) {
                            C20808716Oc c20808716OcLIZ = C16OW.LIZ.LIZ();
                            if ((c20808716OcLIZ == null || (boolLIZJ = c20808716OcLIZ.LIZJ()) == null || boolLIZJ.booleanValue()) && detailEnterPage == DetailEnterPage.POI && C13IZ.LIZ != null) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider, X.C16MR
                    public final boolean LIZLLL(InterfaceC1918100zu9 context) {
                        boolean zBooleanValue;
                        Boolean boolLIZIZ;
                        Intrinsics.checkNotNullParameter(context, "context");
                        C20808716Oc c20808716OcLIZ = C16OW.LIZ.LIZ();
                        if (c20808716OcLIZ != null && (boolLIZIZ = c20808716OcLIZ.LIZIZ()) != null) {
                            zBooleanValue = boolLIZIZ.booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        if (zBooleanValue && ABManager.getInstance().getIntValue(true, "general_cache_strategy_enable", 31744, 0) == 1 && super.LIZLLL(context)) {
                            return true;
                        }
                        return false;
                    }
                };
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00a3  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00b8  */
            @Override // X.C16OL, X.C16OO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.InterfaceC20811916Pi E3() {
                /*
                    r12 = this;
                    X.16OX r0 = X.C16OW.LIZ
                    com.bytedance.ies.abmock.ABManager r1 = com.bytedance.ies.abmock.ABManager.getInstance()
                    r2 = 1
                    java.lang.String r0 = "comprehensive_product_detail_split_ab"
                    r3 = 31744(0x7c00, float:4.4483E-41)
                    r5 = 0
                    int r0 = r1.getIntValue(r2, r0, r3, r5)
                    if (r0 != r2) goto L73
                    com.bytedance.ies.abmock.ABManager r1 = com.bytedance.ies.abmock.ABManager.getInstance()
                    java.lang.String r0 = "comprehensive_goods_detail_preload_ab"
                    int r0 = r1.getIntValue(r2, r0, r3, r5)
                    if (r0 != r2) goto L73
                    X.16OX r0 = X.C16OW.LIZ
                    X.0b9r r0 = r0.LIZIZ()
                    if (r0 == 0) goto L73
                    java.lang.Boolean r0 = r0.LIZ()
                    if (r0 == 0) goto L73
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto L73
                    r4 = 1
                L33:
                    X.16Oh r0 = X.C20809116Og.LIZ
                    java.util.List r0 = r0.LIZJ()
                    r6 = 0
                    if (r0 == 0) goto L66
                    java.util.List r1 = kotlin.collections.CollectionsKt.filterNotNull(r0)
                L40:
                    if (r1 == 0) goto L75
                    java.util.ArrayList r9 = new java.util.ArrayList
                    r0 = 10
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
                    r9.<init>(r0)
                    java.util.Iterator r3 = r1.iterator()
                L51:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L76
                    java.lang.Object r1 = r3.next()
                    java.lang.String r1 = (java.lang.String) r1
                    X.0b7X r0 = new X.0b7X
                    r0.<init>(r1)
                    r9.add(r0)
                    goto L51
                L66:
                    X.16OX r0 = X.C16OW.LIZ
                    X.0b9r r0 = r0.LIZIZ()
                    if (r0 == 0) goto L75
                    java.util.List r1 = r0.LIZJ()
                    goto L40
                L73:
                    r4 = 0
                    goto L33
                L75:
                    r9 = r6
                L76:
                    if (r4 != 0) goto L82
                    if (r9 == 0) goto Lc7
                    boolean r0 = r9.isEmpty()
                    r0 = r0 ^ 1
                    if (r0 != r2) goto Lc7
                L82:
                    com.ss.android.ugc.aweme.trade.goods.container.impl.DefaultPreloadManagerProvider r1 = new com.ss.android.ugc.aweme.trade.goods.container.impl.DefaultPreloadManagerProvider
                    if (r4 == 0) goto L92
                    X.16Oh r0 = X.C20809116Og.LIZ
                    java.util.List r0 = r0.LIZIZ()
                    if (r0 == 0) goto Lba
                    java.util.List r6 = kotlin.collections.CollectionsKt.filterNotNull(r0)
                L92:
                    boolean r0 = X.C3213016i.LIZ()
                    if (r0 != 0) goto Lb8
                    if (r2 != 0) goto Lb8
                    r4 = 0
                L9b:
                    boolean r0 = X.C3213016i.LIZ()
                    if (r0 != 0) goto La3
                    if (r2 == 0) goto La4
                La3:
                    r5 = 4
                La4:
                    X.16OT r0 = X.C16OT.LIZ
                    r0.getClass()
                    X.16P6 r10 = X.C16OT.LIZIZ
                    X.0zu6 r3 = new X.0zu6
                    r7 = 0
                    r11 = 49
                    r8 = r7
                    r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
                    r1.<init>(r3)
                    return r1
                Lb8:
                    r4 = 6
                    goto L9b
                Lba:
                    X.16OX r0 = X.C16OW.LIZ
                    X.0b9r r0 = r0.LIZIZ()
                    if (r0 == 0) goto L92
                    java.util.List r6 = r0.LIZIZ()
                    goto L92
                Lc7:
                    r2 = 0
                    goto L82
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C16OS.E3():X.16Pi");
            }
        });
    }

    public final C16OO LIZ(String str) {
        if (str != null) {
            C16OO c16oo = (C16OO) ((LinkedHashMap) LIZIZ).get(str);
            if (c16oo == null) {
                return LIZJ;
            }
            return c16oo;
        }
        return LIZJ;
    }

    public static void LIZIZ(String bizCode, C16OL bizAbilityProvider) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(bizAbilityProvider, "bizAbilityProvider");
        LIZIZ.put(bizCode, bizAbilityProvider);
    }
}
