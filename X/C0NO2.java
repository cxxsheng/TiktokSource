package X;

import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.ec.store.product.ProductTabFirstScreenOpt;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.api.TabStyle;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeTabResponseTabkit;
import com.bytedance.android.shopping.store.hybridproduct.extension.ShopHybridDataTransformer;
import com.bytedance.android.shopping.store.hybridproduct.extension.ShopHybridHolderCreatorSource;
import com.bytedance.android.shopping.store.hybridproduct.extension.ShopHybridTabExtKt;
import com.bytedance.android.shopping.store.hybridproduct.holder.creator.ECShopHybridHolderFactory;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.tabkit.model.TabKitModelHelper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0NO2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NO2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C598120NRf c598120NRf, ECStoreParam eCStoreParam) {
        List<ECHybridListSectionDTO> sections;
        if (eCStoreParam == null) {
            return;
        }
        int type = C0NU4.LIZJ(c598120NRf.LJI, c598120NRf.LJJIIJ).getType();
        ECHybridListDTO eCHybridListDTO = c598120NRf.LJJIJIIJI;
        if (eCHybridListDTO != null && (sections = eCHybridListDTO.getSections()) != null) {
            for (ECHybridListSectionDTO eCHybridListSectionDTO : sections) {
                C597080NNf.LIZIZ(eCHybridListSectionDTO, type);
                C597080NNf.LIZJ(eCHybridListSectionDTO, type);
            }
        }
        ECHybridListDTO eCHybridListDTO2 = c598120NRf.LJJIJIIJI;
        if (eCHybridListDTO2 != null) {
            ECHybridListDTO.Companion.getClass();
            ECHybridListVO eCHybridListVOLIZLLL = ECHybridListDTO.Companion.LIZLLL(eCHybridListDTO2, false, null);
            ArrayList<ECHybridListSectionVO> sections2 = eCHybridListVOLIZLLL.getSections();
            if (sections2 != null) {
                Iterator<ECHybridListSectionVO> it = sections2.iterator();
                while (it.hasNext()) {
                    ECHybridListSectionVO next = it.next();
                    ArrayList<ECHybridListItemVO> items = next.getItems();
                    if (items != null) {
                        Iterator<ECHybridListItemVO> it2 = items.iterator();
                        while (it2.hasNext()) {
                            ECHybridListItemVO next2 = it2.next();
                            ShopHybridTabExtKt.LIZJ(next2, next);
                            ShopHybridTabExtKt.LIZIZ(next2, (C1886380z4z) ProductTabFirstScreenOpt.LIZ.getValue());
                        }
                    }
                }
            }
            c598120NRf.LJJIJIIJIL = eCHybridListVOLIZLLL;
        }
    }

    public static void LIZ(ECStoreHomeTabResponseTabkit response, ECStoreParam eCStoreParam) {
        C0NO0 c0no0;
        Object next;
        Object next2;
        ArrayList arrayList;
        C0NO0 c0no02;
        Intrinsics.checkNotNullParameter(response, "response");
        synchronized (ShopHybridHolderCreatorSource.LIZ) {
            c0no0 = null;
            if (!ShopHybridHolderCreatorSource.LIZIZ) {
                Map mapLIZ = ShopHybridHolderCreatorSource.LIZ(ECShopHybridHolderFactory.LIZ);
                ArrayList arrayList2 = new ArrayList();
                for (Map.Entry entry : ((LinkedHashMap) mapLIZ).entrySet()) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    Function5 function5 = (Function5) entry.getValue();
                    C596770NMa c596770NMa = ShopHybridDataTransformer.LIZ.get(Integer.valueOf(iIntValue));
                    if (c596770NMa != null) {
                        arrayList2.add(new C0NMR(iIntValue, c596770NMa.LIZ, c596770NMa.LIZIZ, function5));
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    C0NMR c0nmr = (C0NMR) it.next();
                    Function2 function2 = c0nmr.LIZJ;
                    Intrinsics.checkNotNull(function2, "null cannot be cast to non-null type kotlin.Function2<kotlin.Any, kotlin.String?, com.bytedance.android.shopping.store.hybridproduct.extension.ShopHybridItemVO>");
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2);
                    C596460NKv c596460NKv = new C596460NKv(c0nmr.LIZIZ, function2);
                    ECHybridListEngine.Companion companion = ECHybridListEngine.Companion;
                    int i = c0nmr.LIZ;
                    companion.getClass();
                    ECHybridListEngine.LJIJJLI.put(Integer.valueOf(i), c596460NKv);
                }
                ShopHybridHolderCreatorSource.LIZIZ = true;
            }
        }
        C603490Ney tabkitResponse = response.getTabkitResponse();
        if (tabkitResponse != null) {
            TabKitModelHelper.LJI(tabkitResponse, null);
        }
        if (eCStoreParam != null) {
            if (response.getStatusCode() != 0) {
                C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCStoreParam.getLifecycleMonitorId()));
                if (c599500NWnLIZ != null) {
                    c599500NWnLIZ.LJI(null, response);
                }
                c0no02 = new C0NO0(response.getStatusCode(), null);
            } else {
                C598100NRd c598100NRdLIZ = C598090NRc.LIZ(response);
                C599500NWn c599500NWnLIZ2 = C0NVU.LIZ(Long.valueOf(eCStoreParam.getLifecycleMonitorId()));
                if (c599500NWnLIZ2 != null) {
                    c599500NWnLIZ2.LJJJIL(eCStoreParam, c598100NRdLIZ, response);
                }
                eCStoreParam.setTempId(c598100NRdLIZ.LIZLLL);
                eCStoreParam.setTabPerfLogExtra(c598100NRdLIZ.LJ);
                List<C598120NRf> list = c598100NRdLIZ.LIZIZ;
                if (list == null) {
                    c0no02 = new C0NO0(response.getStatusCode(), null);
                } else {
                    TabEnum[] tabEnumArrValues = TabEnum.values();
                    HashSet hashSet = new HashSet();
                    for (TabEnum tabEnum : tabEnumArrValues) {
                        hashSet.add(Integer.valueOf(tabEnum.getType()));
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : list) {
                        C598120NRf c598120NRf = (C598120NRf) obj;
                        if (hashSet.contains(Integer.valueOf(c598120NRf.LIZLLL)) || c598120NRf.LJ() || c598120NRf.LJI()) {
                            arrayList3.add(obj);
                        }
                    }
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        C598120NRf c598120NRf2 = (C598120NRf) it2.next();
                        List<C598120NRf> list2 = c598120NRf2.LIZIZ;
                        if (list2 != null && !list2.isEmpty()) {
                            List<C598120NRf> list3 = c598120NRf2.LIZIZ;
                            if (list3 != null) {
                                arrayList = new ArrayList();
                                for (Object obj2 : list3) {
                                    C598120NRf c598120NRf3 = (C598120NRf) obj2;
                                    if (hashSet.contains(Integer.valueOf(c598120NRf3.LIZLLL)) || c598120NRf3.LJ() || c598120NRf3.LJI()) {
                                        arrayList.add(obj2);
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                            c598120NRf2.LIZIZ = arrayList;
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        C598120NRf c598120NRf4 = (C598120NRf) it3.next();
                        List<C598120NRf> list4 = c598120NRf4.LIZIZ;
                        if (list4 != null && (!list4.isEmpty())) {
                            arrayList4.addAll(list4);
                        } else {
                            arrayList4.add(c598120NRf4);
                        }
                    }
                    Iterator it4 = arrayList4.iterator();
                    while (it4.hasNext()) {
                        C598120NRf c598120NRf5 = (C598120NRf) it4.next();
                        if (c598120NRf5.LIZLLL == TabEnum.BIGSALE_TAB.getType()) {
                            Map<Integer, TabStyle> tabStyles = eCStoreParam.getTabStyles();
                            Integer numValueOf = Integer.valueOf(c598120NRf5.LIZLLL);
                            TabStyle tabStyle = new TabStyle();
                            tabStyle.setTemplateId(c598120NRf5.LJIJJLI);
                            tabStyles.put(numValueOf, tabStyle);
                        }
                        if (c598120NRf5.LIZLLL == TabEnum.SELECTION_TAB.getType()) {
                            Map<Integer, TabStyle> tabStyles2 = eCStoreParam.getTabStyles();
                            Integer numValueOf2 = Integer.valueOf(c598120NRf5.LIZLLL);
                            TabStyle tabStyle2 = new TabStyle();
                            tabStyle2.setTemplateId(c598120NRf5.LJIJJLI);
                            tabStyles2.put(numValueOf2, tabStyle2);
                        }
                        if (c598120NRf5.LJIIIIZZ()) {
                            eCStoreParam.getProductBasicRequestParam().setCursor(c598120NRf5.LJIIZILJ);
                        }
                    }
                    Iterator it5 = arrayList3.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            next = it5.next();
                            if (((C598120NRf) next).LJIIIIZZ()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C598120NRf c598120NRf6 = (C598120NRf) next;
                    if (c598120NRf6 != null) {
                        LIZIZ(c598120NRf6, eCStoreParam);
                    }
                    Iterator it6 = arrayList3.iterator();
                    while (it6.hasNext()) {
                        List<C598120NRf> list5 = ((C598120NRf) it6.next()).LIZIZ;
                        if (list5 != null) {
                            Iterator<T> it7 = list5.iterator();
                            while (true) {
                                if (it7.hasNext()) {
                                    next2 = it7.next();
                                    if (((C598120NRf) next2).LJIIIIZZ()) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            C598120NRf c598120NRf7 = (C598120NRf) next2;
                            if (c598120NRf7 != null) {
                                LIZIZ(c598120NRf7, eCStoreParam);
                            }
                        }
                    }
                    c598100NRdLIZ.LIZIZ = arrayList3;
                    c0no0 = new C0NO0(response.getStatusCode(), c598100NRdLIZ);
                }
            }
            c0no0 = c0no02;
        }
        response.setTabDataWrapper(c0no0);
    }
}
