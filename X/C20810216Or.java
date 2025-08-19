package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.common.reporter.DitoCommonReporter;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.pdp.container.impl.DefaultPreloadManagerProvider;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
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

/* renamed from: X.16Or, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20810216Or {
    public static final C20810216Or LIZ = new C20810216Or();
    public static final Map<String, InterfaceC20810416Ot> LIZIZ = new LinkedHashMap();
    public static final C20809816On LIZJ = new C20809816On();

    static {
        LIZIZ(PoiBizCode.DELIVER.bizCode, new C20809816On() { // from class: X.16Oq
            @Override // X.C20809816On, X.InterfaceC20810416Ot
            public final C16MP LLLLLLJ() {
                return new DefaultCachePageProvider() { // from class: X.16Nu
                    public static final List<String> LIZIZ;

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider
                    public final List<String> LJIIIIZZ() {
                        List<String> list = LIZIZ;
                        if (list == null) {
                            return CollectionsKt__CollectionsKt.emptyList();
                        }
                        return list;
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider
                    public final long LJIIIZ() {
                        C20808116Nw c20808116Nw = C20807616Nr.LIZ;
                        return C20807616Nr.LIZ.LIZIZ();
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider
                    public final List<Map<String, String>> LJIIJ() {
                        C966680b9b c966680b9b = C966700b9d.LIZ;
                        return C966700b9d.LIZ.LIZ();
                    }

                    static {
                        List<String> list;
                        List listFilterNotNull;
                        C20808116Nw c20808116Nw = C20807616Nr.LIZ;
                        String[] strArrLIZ = C20807616Nr.LIZ.LIZ();
                        if (strArrLIZ != null && (listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(strArrLIZ)) != null) {
                            list = CollectionsKt___CollectionsKt.toList(listFilterNotNull);
                        } else {
                            list = null;
                        }
                        LIZIZ = list;
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider
                    public final List<String> LJIIJJI() {
                        C966680b9b c966680b9b = C966700b9d.LIZ;
                        List<String> listLIZIZ = C966700b9d.LIZ.LIZIZ();
                        if (listLIZIZ != null && (!listLIZIZ.isEmpty())) {
                            return listLIZIZ;
                        }
                        List<String> list = C1003500c6z.LIZIZ;
                        return C1003500c6z.LIZIZ;
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider, X.C16MP
                    public final boolean LIZIZ(DetailEnterPage detailEnterPage) {
                        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                        return C20807616Nr.LIZIZ();
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider, X.C16MP
                    public final boolean LJFF(InterfaceC1916910zsE context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (C20807216Nn.LIZ() || ((C20807616Nr.LIZ() || C20807616Nr.LIZIZ()) && super.LJFF(context))) {
                            return true;
                        }
                        return false;
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider, X.C16MP
                    public final C16O8 LIZLLL(InterfaceC1916910zsE context) {
                        String str;
                        String str2;
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (C20807216Nn.LIZ()) {
                            Map<String, String> map = context.getInfo().g1;
                            if (map != null) {
                                str = (String) ((LinkedHashMap) map).get("activity_id");
                            } else {
                                str = null;
                            }
                            Map<String, String> map2 = context.getInfo().g1;
                            if (map2 != null) {
                                str2 = (String) ((LinkedHashMap) map2).get("poi_id");
                            } else {
                                str2 = null;
                            }
                            ConcurrentHashMap<InterfaceC1913620zmv, ConcurrentLinkedQueue<C16O2>> concurrentHashMap = C16W6.LIZ;
                            if (str2 == null) {
                                str2 = "";
                            }
                            if (str == null) {
                                str = "";
                            }
                            C16O2 c16o2LIZJ = C16W6.LIZJ(new C20322414Xb(str2, str, PoiBizCode.DELIVER.bizCode), new C20808016Nv((Integer) 1, "delivery_shelf", 0L, 12), DitoCommonReporter.LIZ);
                            if (c16o2LIZJ == null) {
                                return null;
                            }
                            return new C16O8(c16o2LIZJ.LIZ, true, null, null, 12);
                        }
                        if (!C20807616Nr.LIZ() && !C20807616Nr.LIZIZ()) {
                            return null;
                        }
                        return super.LIZLLL(context);
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider, X.C16MP
                    public final void LJI(GoodsDetailBizContainerFragment context, DitoPage ditoPage) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (C20807616Nr.LIZ()) {
                            super.LJI(context, ditoPage);
                        }
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider, X.C16MP
                    public final DitoPage LIZ(String activityId, DetailEnterPage detailEnterPage, Map<String, String> params) {
                        Intrinsics.checkNotNullParameter(activityId, "activityId");
                        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (!C20807616Nr.LIZ() && !C20807616Nr.LIZIZ()) {
                            return null;
                        }
                        return super.LIZ(activityId, detailEnterPage, params);
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider, X.C16MP
                    public final void LJ(String activityId, DetailEnterPage detailEnterPage, Map<String, String> params, DitoPage ditoPage, Map<String, String> map) {
                        Intrinsics.checkNotNullParameter(activityId, "activityId");
                        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (C20807616Nr.LIZIZ() || C20807616Nr.LIZ()) {
                            super.LJ(activityId, detailEnterPage, params, ditoPage, map);
                        }
                    }
                };
            }

            @Override // X.C20809816On, X.InterfaceC20810416Ot
            public final C16PT k3() {
                return new C20810816Ox() { // from class: X.16Os
                    @Override // X.C20810816Ox, X.C16PT
                    public final List<AbsDitoPlugin> LIZIZ(InterfaceC1916910zsE context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        ArrayList arrayList = new ArrayList();
                        List<AbsDitoPlugin> listLIZ = HostServiceUtilsKt.LJJJZ().LIZ(null, PoiBizCode.DELIVER);
                        if (listLIZ != null) {
                            arrayList.addAll(listLIZ);
                        }
                        return arrayList;
                    }
                };
            }

            @Override // X.C20809816On, X.InterfaceC20810416Ot
            public final InterfaceC1918250zuO U() {
                Integer num = (Integer) HostServiceUtilsKt.LJIJJ().LIZJ("life_gd_preset_lynx_height_delivery", Integer.TYPE, 1);
                if (num != null && num.intValue() == 1) {
                    return new C1918200zuJ() { // from class: X.0zuG
                        {
                            PoiBizCode poiBizCode = PoiBizCode.DELIVER;
                        }

                        @Override // X.C1918200zuJ
                        public final boolean LIZJ(String nodeTag) {
                            Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
                            C1918130zuC c1918130zuC = C1918160zuF.LIZ;
                            C1918130zuC c1918130zuC2 = C1918160zuF.LIZ;
                            if (c1918130zuC2.LIZ() == 1) {
                                List<String> listLIZJ = c1918130zuC2.LIZJ();
                                if (listLIZJ == null) {
                                    return false;
                                }
                                return listLIZJ.contains(nodeTag);
                            }
                            if (c1918130zuC2.LIZ() != 2) {
                                return false;
                            }
                            List<String> listLIZIZ = c1918130zuC2.LIZIZ();
                            if (listLIZIZ == null || listLIZIZ.isEmpty()) {
                                return true;
                            }
                            return !c1918130zuC2.LIZIZ().contains(nodeTag);
                        }
                    };
                }
                return new C1918240zuN();
            }

            @Override // X.C20809816On, X.InterfaceC20810416Ot
            public final InterfaceC20811816Ph E3() {
                C966720b9f c966720b9fLIZLLL;
                String[] strArrLIZ;
                List list;
                C16PI c16pi = C16PK.LIZ;
                InterfaceC1494020os9 interfaceC1494020os9LJIJJ = HostServiceUtilsKt.LJIJJ();
                C1490550omY c1490550omY = C1490480omR.LIZ;
                C1490550omY c1490550omY2 = (C1490550omY) interfaceC1494020os9LJIJJ.LIZJ("deliver_goods_detail_preload_ab", C1490550omY.class, c1490550omY);
                boolean zLIZJ = false;
                if (c1490550omY2 != null && c1490550omY2.LIZ()) {
                    C16PI c16pi2 = C16PK.LIZ;
                    List listFilterNotNull = null;
                    if (c16pi2 != null && (c966720b9fLIZLLL = c16pi2.LIZLLL()) != null && (strArrLIZ = c966720b9fLIZLLL.LIZ()) != null && (list = ArraysKt___ArraysKt.toList(strArrLIZ)) != null) {
                        listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
                    }
                    C1490550omY c1490550omY3 = (C1490550omY) HostServiceUtilsKt.LJIJJ().LIZJ("deliver_goods_detail_preload_ab", C1490550omY.class, c1490550omY);
                    if (c1490550omY3 != null) {
                        zLIZJ = c1490550omY3.LIZJ();
                    }
                    return new DefaultPreloadManagerProvider(new C1916880zsB(0, listFilterNotNull, zLIZJ, false, null, null, 231));
                }
                return super.E3();
            }
        });
        LIZIZ(PoiBizCode.TRIP.bizCode, new C20809816On() { // from class: X.16Op
            public static final C1918240zuN b = new C1918240zuN();
            public final C966770b9k a = new DefaultCachePageProvider() { // from class: X.0b9k
                public final List<String> LIZIZ;

                @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider
                public final List<String> LJIIIIZZ() {
                    return this.LIZIZ;
                }

                @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider
                public final List<Map<String, String>> LJIIJ() {
                    C966750b9i c966750b9i = C966620b9V.LIZ;
                    return C966620b9V.LIZIZ.LJII;
                }

                @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider
                public final List<String> LJIIJJI() {
                    C966750b9i c966750b9i = C966620b9V.LIZ;
                    List<String> list = C966620b9V.LIZIZ.LJI;
                    if (list == null) {
                        return C1003500c6z.LIZIZ;
                    }
                    return list;
                }

                {
                    ArrayList arrayList = new ArrayList();
                    C966750b9i c966750b9i = C966620b9V.LIZ;
                    arrayList.addAll(C966620b9V.LIZIZ.LJ);
                    this.LIZIZ = arrayList;
                }

                @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider
                public final long LJIIIZ() {
                    C966750b9i c966750b9i = C966620b9V.LIZ;
                    if (C966620b9V.LIZIZ.LJFF == null) {
                        return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
                    }
                    return r0.intValue() * 1000;
                }

                @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider, X.C16MP
                public final boolean LJFF(InterfaceC1916910zsE context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    C966750b9i c966750b9i = C966620b9V.LIZ;
                    return C966620b9V.LIZIZ.LIZ;
                }

                @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider, X.C16MP
                public final boolean LIZIZ(DetailEnterPage detailEnterPage) {
                    Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                    int i = C966800b9n.LIZ[detailEnterPage.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    return true;
                                }
                                return false;
                            }
                            C966750b9i c966750b9i = C966620b9V.LIZ;
                            return C966620b9V.LIZIZ.LIZLLL;
                        }
                        C966750b9i c966750b9i2 = C966620b9V.LIZ;
                        return C966620b9V.LIZIZ.LIZJ;
                    }
                    C966750b9i c966750b9i3 = C966620b9V.LIZ;
                    return C966620b9V.LIZIZ.LIZIZ;
                }

                @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider, X.C16MP
                public final void LJI(GoodsDetailBizContainerFragment context, DitoPage ditoPage) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (!LIZIZ(DetailEnterPage.GOODSDETAIL)) {
                        return;
                    }
                    super.LJI(context, ditoPage);
                }
            };

            @Override // X.C20809816On, X.InterfaceC20810416Ot
            public final C16MP LLLLLLJ() {
                return this.a;
            }

            @Override // X.C20809816On, X.InterfaceC20810416Ot
            public final InterfaceC1918250zuO U() {
                return b;
            }

            @Override // X.C20809816On, X.InterfaceC20810416Ot
            public final InterfaceC20811816Ph E3() {
                List listFilterNotNull;
                List list;
                String[] strArr;
                List list2;
                List listFilterNotNull2;
                List<String> list3 = C966590b9S.LIZ;
                C966750b9i c966750b9i = C966620b9V.LIZ;
                if (c966750b9i.LIZJ) {
                    int iLIZ = C966820b9p.LIZ();
                    C20809316Oi c20809316Oi = C20811016Oz.LIZ;
                    List<String> listLIZIZ = c20809316Oi.LIZIZ();
                    ArrayList arrayList = null;
                    if (listLIZIZ == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLIZIZ)) == null) {
                        String[] strArr2 = c966750b9i.LIZLLL;
                        if (strArr2 != null && (list = ArraysKt___ArraysKt.toList(strArr2)) != null) {
                            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
                        } else {
                            listFilterNotNull = null;
                        }
                    }
                    List<String> listLIZJ = c20809316Oi.LIZJ();
                    if ((listLIZJ != null && (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(listLIZJ)) != null) || ((strArr = c966750b9i.LJ) != null && (list2 = ArraysKt___ArraysKt.toList(strArr)) != null && (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(list2)) != null)) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull2, 10));
                        Iterator it = listFilterNotNull2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new C965390b7W((String) it.next()));
                        }
                    }
                    C16P5 c16p5 = C20810716Ow.LIZ;
                    Boolean boolLIZ = c16p5.LIZ();
                    Boolean boolLIZ2 = C20811016Oz.LIZ.LIZ();
                    if (boolLIZ2 == null) {
                        boolLIZ2 = c16p5.LIZLLL();
                    }
                    return new DefaultPreloadManagerProvider(new C1916880zsB(iLIZ, listFilterNotNull, true, C966620b9V.LIZ.LIZ, arrayList, new C16P5(boolLIZ, boolLIZ2, c16p5.LIZJ(), c16p5.LIZIZ(), c16p5.LJ()), 5));
                }
                return super.E3();
            }
        });
        LIZIZ(PoiBizCode.FOOD.bizCode, new C20809816On() { // from class: X.16Oo
            @Override // X.C20809816On, X.InterfaceC20810416Ot
            public final C16MP LLLLLLJ() {
                return new DefaultCachePageProvider() { // from class: X.16Oa
                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider
                    public final List<Map<String, String>> LJIIJ() {
                        C16PI c16pi = C16PK.LIZ;
                        C16PI c16pi2 = C16PK.LIZ;
                        if (c16pi2 != null) {
                            return c16pi2.LIZIZ();
                        }
                        return null;
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider
                    public final long LJIIIZ() {
                        Integer numLJIIZILJ;
                        C16PI c16pi = C16PK.LIZ;
                        C16PI c16pi2 = C16PK.LIZ;
                        if (c16pi2 != null && (numLJIIZILJ = c16pi2.LJIIZILJ()) != null) {
                            return numLJIIZILJ.intValue() * 1000;
                        }
                        return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider
                    public final List<String> LJIIIIZZ() {
                        String[] strArrLJIILLIIL;
                        List<String> listFilterNotNull;
                        C16PI c16pi = C16PK.LIZ;
                        C16PI c16pi2 = C16PK.LIZ;
                        if (c16pi2 != null && (strArrLJIILLIIL = c16pi2.LJIILLIIL()) != null && (listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(strArrLJIILLIIL)) != null && (!listFilterNotNull.isEmpty())) {
                            return listFilterNotNull;
                        }
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"nativeHeadImage", "mainInfoGroup", "grouponDetail", "bookingInfoRuleCard", "grouponDetailGroup", "card_wrapper_top", "groupon_detail_title", "groupon_detail_common_content", "groupon_detail_image_header", "groupon_detail_common_content_reverse", "card_wrapper_bottom"});
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider
                    public final List<String> LJIIJJI() {
                        String[] strArrLJIILL;
                        List list;
                        List<String> listFilterNotNull;
                        C16PI c16pi = C16PK.LIZ;
                        C16PI c16pi2 = C16PK.LIZ;
                        List<String> list2 = null;
                        if (c16pi2 != null && (strArrLJIILL = c16pi2.LJIILL()) != null && (list = ArraysKt___ArraysKt.toList(strArrLJIILL)) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null) {
                            if (!listFilterNotNull.isEmpty()) {
                                list2 = listFilterNotNull;
                            }
                            List<String> list3 = list2;
                            if (list3 != null) {
                                return list3;
                            }
                        }
                        return C1003500c6z.LIZIZ;
                    }

                    public final boolean LJIILJJIL() {
                        boolean zBooleanValue;
                        Integer num;
                        Boolean boolLJJJJLI;
                        C16PI c16pi = C16PK.LIZ;
                        if (c16pi != null && (boolLJJJJLI = c16pi.LJJJJLI()) != null) {
                            zBooleanValue = boolLJJJJLI.booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        if (zBooleanValue && (num = (Integer) HostServiceUtilsKt.LJIJJ().LIZJ("gd_render_by_cache_food", Integer.TYPE, 0)) != null && num.intValue() == 1) {
                            return true;
                        }
                        return false;
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider, X.C16MP
                    public final boolean LJFF(InterfaceC1916910zsE context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (LJIILJJIL()) {
                            if (super.LJFF(context) || HostServiceUtilsKt.LJIILJJIL().LIZ()) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider, X.C16MP
                    public final boolean LIZIZ(DetailEnterPage detailEnterPage) {
                        C16PI c16pi;
                        Boolean boolLJJJJ;
                        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                        if (LJIILJJIL() && ((c16pi = C16PK.LIZ) == null || (boolLJJJJ = c16pi.LJJJJ()) == null || boolLJJJJ.booleanValue())) {
                            if (detailEnterPage == DetailEnterPage.LIVE) {
                                Integer num = (Integer) HostServiceUtilsKt.LJIJJ().LIZJ("gd_precache_at_live_food", Integer.TYPE, 0);
                                if (num != null && num.intValue() == 1) {
                                    return true;
                                }
                            } else if (detailEnterPage == DetailEnterPage.POI) {
                                if (HostServiceUtilsKt.LJIILJJIL().LIZ()) {
                                    return true;
                                }
                            } else if (detailEnterPage == DetailEnterPage.SEARCH) {
                                return true;
                            }
                        }
                        return false;
                    }
                };
            }

            @Override // X.C20809816On, X.InterfaceC20810416Ot
            public final InterfaceC1918250zuO U() {
                Integer num = (Integer) HostServiceUtilsKt.LJIJJ().LIZJ("gd_preset_lynx_height_food", Integer.TYPE, 0);
                if (num != null && num.intValue() == 1) {
                    return new C1918200zuJ() { // from class: X.0zuH
                        {
                            PoiBizCode poiBizCode = PoiBizCode.FOOD;
                        }

                        @Override // X.C1918200zuJ
                        public final boolean LIZJ(String nodeTag) {
                            List<String> listLJJJJL;
                            Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
                            C16PI c16pi = C16PK.LIZ;
                            if (c16pi == null || (listLJJJJL = c16pi.LJJJJL()) == null) {
                                listLJJJJL = C16PK.LJII;
                            }
                            return !listLJJJJL.contains(nodeTag);
                        }
                    };
                }
                return new C1918240zuN();
            }

            @Override // X.C20809816On, X.InterfaceC20810416Ot
            public final InterfaceC20811816Ph E3() {
                List listFilterNotNull;
                String[] strArrLJIJ;
                C16PI c16pi;
                String[] strArrLJIJI;
                List listFilterNotNull2;
                int iLIZ = C966820b9p.LIZ();
                C20809316Oi c20809316Oi = C20810916Oy.LIZ;
                List<String> listLIZIZ = c20809316Oi.LIZIZ();
                ArrayList arrayList = null;
                if (listLIZIZ == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLIZIZ)) == null) {
                    C16PI c16pi2 = C16PK.LIZ;
                    if (c16pi2 != null && (strArrLJIJ = c16pi2.LJIJ()) != null) {
                        listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(strArrLJIJ);
                    } else {
                        listFilterNotNull = null;
                    }
                }
                List<String> listLIZJ = c20809316Oi.LIZJ();
                if ((listLIZJ != null && (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(listLIZJ)) != null) || ((c16pi = C16PK.LIZ) != null && (strArrLJIJI = c16pi.LJIJI()) != null && (listFilterNotNull2 = ArraysKt___ArraysKt.filterNotNull(strArrLJIJI)) != null)) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull2, 10));
                    Iterator it = listFilterNotNull2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C965390b7W((String) it.next()));
                    }
                }
                C16P5 c16p5 = C20810616Ov.LIZ;
                Boolean boolLIZ = c16p5.LIZ();
                Boolean boolLIZ2 = C20810916Oy.LIZ.LIZ();
                if (boolLIZ2 == null) {
                    boolLIZ2 = c16p5.LIZLLL();
                }
                return new DefaultPreloadManagerProvider(new C1916880zsB(iLIZ, listFilterNotNull, false, false, arrayList, new C16P5(boolLIZ, boolLIZ2, c16p5.LIZJ(), c16p5.LIZIZ(), Boolean.FALSE), 53));
            }
        });
        LIZIZ(PoiBizCode.GENERAL.bizCode, new C20809816On() { // from class: X.16Om
            @Override // X.C20809816On, X.InterfaceC20810416Ot
            public final C16MP LLLLLLJ() {
                return new DefaultCachePageProvider() { // from class: X.16Ob
                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider
                    public final long LJIIIZ() {
                        Integer numLJFF;
                        C20808916Oe c20808916Oe = C20809016Of.LIZ;
                        C20808816Od c20808816OdLIZ = C20809016Of.LIZ.LIZ();
                        if (c20808816OdLIZ != null && (numLJFF = c20808816OdLIZ.LJFF()) != null) {
                            return numLJFF.intValue() * 1000;
                        }
                        return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider
                    public final List<Map<String, String>> LJIIJ() {
                        C20808916Oe c20808916Oe = C20809016Of.LIZ;
                        C20808816Od c20808816OdLIZ = C20809016Of.LIZ.LIZ();
                        if (c20808816OdLIZ != null) {
                            return c20808816OdLIZ.LIZ();
                        }
                        return null;
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider
                    public final List<String> LJIIJJI() {
                        List<String> listLJ;
                        C20808916Oe c20808916Oe = C20809016Of.LIZ;
                        C20808816Od c20808816OdLIZ = C20809016Of.LIZ.LIZ();
                        if (c20808816OdLIZ == null || (listLJ = c20808816OdLIZ.LJ()) == null) {
                            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"activity_id", "detail_enter_page", "biz_code"});
                        }
                        return listLJ;
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider
                    public final List<String> LJIIIIZZ() {
                        List<String> listLIZLLL;
                        C20808916Oe c20808916Oe = C20809016Of.LIZ;
                        C20808816Od c20808816OdLIZ = C20809016Of.LIZ.LIZ();
                        if (c20808816OdLIZ == null || (listLIZLLL = c20808816OdLIZ.LIZLLL()) == null) {
                            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"nativeHeadImage", "mainInfoGroup", "grouponDetail", "bookingInfoRuleCard", "grouponDetailGroup", "card_wrapper_top", "groupon_detail_title", "groupon_detail_common_content", "groupon_detail_image_header", "groupon_detail_common_content_reverse", "card_wrapper_bottom"});
                        }
                        return listLIZLLL;
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider, X.C16MP
                    public final boolean LIZIZ(DetailEnterPage detailEnterPage) {
                        C20808816Od c20808816OdLIZ;
                        Boolean boolLIZJ;
                        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                        if (C966580b9R.LIZ() && ((c20808816OdLIZ = C20809016Of.LIZ.LIZ()) == null || (boolLIZJ = c20808816OdLIZ.LIZJ()) == null || boolLIZJ.booleanValue())) {
                            if (detailEnterPage == DetailEnterPage.POI) {
                                if (HostServiceUtilsKt.LJIILJJIL().LIZ()) {
                                    return true;
                                }
                            } else if (detailEnterPage == DetailEnterPage.SEARCH) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider, X.C16MP
                    public final boolean LJFF(InterfaceC1916910zsE context) {
                        Boolean boolLIZIZ;
                        Intrinsics.checkNotNullParameter(context, "context");
                        C20808816Od c20808816OdLIZ = C20809016Of.LIZ.LIZ();
                        if ((c20808816OdLIZ == null || (boolLIZIZ = c20808816OdLIZ.LIZIZ()) == null || boolLIZIZ.booleanValue()) && C966580b9R.LIZ() && super.LJFF(context)) {
                            return true;
                        }
                        return false;
                    }
                };
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
            @Override // X.C20809816On, X.InterfaceC20810416Ot
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.InterfaceC20811816Ph E3() {
                /*
                    r13 = this;
                    X.16Oe r0 = X.C20809016Of.LIZ
                    X.0os9 r1 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJIJJ()
                    java.lang.Class r5 = java.lang.Integer.TYPE
                    r4 = 0
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
                    java.lang.String r0 = "comprehensive_product_detail_split_ab"
                    java.lang.Object r0 = r1.LIZJ(r0, r5, r3)
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    r2 = 1
                    if (r0 == 0) goto L47
                    int r0 = r0.intValue()
                    if (r0 != r2) goto L47
                    X.0os9 r1 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJIJJ()
                    java.lang.String r0 = "comprehensive_goods_detail_preload_ab"
                    java.lang.Object r0 = r1.LIZJ(r0, r5, r3)
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    if (r0 == 0) goto L47
                    int r0 = r0.intValue()
                    if (r0 != r2) goto L47
                    X.16Oe r0 = X.C20809016Of.LIZ
                    X.0b9q r0 = r0.LIZIZ()
                    if (r0 == 0) goto L47
                    java.lang.Boolean r0 = r0.LIZ()
                    if (r0 == 0) goto L47
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto L47
                    r4 = 1
                L47:
                    X.16Oi r0 = X.C20809616Ol.LIZ
                    java.util.List r0 = r0.LIZJ()
                    r7 = 0
                    if (r0 == 0) goto L7a
                    java.util.List r1 = kotlin.collections.CollectionsKt.filterNotNull(r0)
                L54:
                    if (r1 == 0) goto L87
                    java.util.ArrayList r10 = new java.util.ArrayList
                    r0 = 10
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
                    r10.<init>(r0)
                    java.util.Iterator r2 = r1.iterator()
                L65:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L88
                    java.lang.Object r1 = r2.next()
                    java.lang.String r1 = (java.lang.String) r1
                    X.0b7W r0 = new X.0b7W
                    r0.<init>(r1)
                    r10.add(r0)
                    goto L65
                L7a:
                    X.16Oe r0 = X.C20809016Of.LIZ
                    X.0b9q r0 = r0.LIZIZ()
                    if (r0 == 0) goto L87
                    java.util.List r1 = r0.LIZJ()
                    goto L54
                L87:
                    r10 = r7
                L88:
                    com.bytedance.locallife.pdp.container.impl.DefaultPreloadManagerProvider r1 = new com.bytedance.locallife.pdp.container.impl.DefaultPreloadManagerProvider
                    X.0zsB r5 = new X.0zsB
                    int r6 = X.C966820b9p.LIZ()
                    if (r4 == 0) goto L9e
                    X.16Oi r0 = X.C20809616Ol.LIZ
                    java.util.List r0 = r0.LIZIZ()
                    if (r0 == 0) goto Lab
                    java.util.List r7 = kotlin.collections.CollectionsKt.filterNotNull(r0)
                L9e:
                    r8 = 0
                    X.16P5 r11 = X.C20810516Ou.LIZ
                    r12 = 53
                    r9 = r8
                    r5.<init>(r6, r7, r8, r9, r10, r11, r12)
                    r1.<init>(r5)
                    return r1
                Lab:
                    X.16Oe r0 = X.C20809016Of.LIZ
                    X.0b9q r0 = r0.LIZIZ()
                    if (r0 == 0) goto L9e
                    java.util.List r7 = r0.LIZIZ()
                    goto L9e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20809716Om.E3():X.16Ph");
            }
        });
    }

    public final InterfaceC20810416Ot LIZ(String str) {
        if (str != null) {
            InterfaceC20810416Ot interfaceC20810416Ot = (InterfaceC20810416Ot) ((LinkedHashMap) LIZIZ).get(str);
            if (interfaceC20810416Ot == null) {
                return LIZJ;
            }
            return interfaceC20810416Ot;
        }
        return LIZJ;
    }

    public static void LIZIZ(String bizCode, C20809816On bizAbilityProvider) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(bizAbilityProvider, "bizAbilityProvider");
        LIZIZ.put(bizCode, bizAbilityProvider);
    }
}
