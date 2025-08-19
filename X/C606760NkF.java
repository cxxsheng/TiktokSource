package X;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.window.base.utils.WindowForceDoFrameMessage;
import com.bytedance.android.window.shop.home.tab.common.TabTypeRequestParamKey;
import com.bytedance.android.window.shop.home.tab.common.WindowTabRequestParamKey;
import com.bytedance.android.window.shop.repository.api.WindowProductTabRequestParamDeprecated;
import com.bytedance.android.window.shop.repository.api.WindowTabRequestParam;
import com.bytedance.android.window.shop.repository.dto.WindowTabDataListResponseDTODeprecated;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowDataSourceConfig;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowVODataType;
import com.bytedance.android.window.shop.repository.tab.datasource.impl.BaseShopWindowDataSource;
import com.bytedance.android.window.shop.repository.tab.datasource.mapping.WindowDataMapper;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606760NkF extends AbstractC606730NkC<TabTypeRequestParamKey> {
    @Override // X.AbstractC606730NkC
    public final BaseShopWindowDataSource LIZJ(WindowTabRequestParamKey windowTabRequestParamKey) {
        TabTypeRequestParamKey key = (TabTypeRequestParamKey) windowTabRequestParamKey;
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<Integer, C606820NkL> concurrentHashMap = C606820NkL.LIZIZ;
        final C606820NkL type = C606890NkS.LIZ(key.getTabType());
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, C606820NkL.LIZJ)) {
            return new BaseShopWindowDataSource<WindowProductTabRequestParamDeprecated, C607120Nkp>() { // from class: X.0NkX
                public boolean LJFF;
                public ShopWindowVODataType LJI;
                public ShopWindowVODataType LJII;
                public int LJIIIIZZ;

                {
                    ConcurrentHashMap<Integer, C606820NkL> concurrentHashMap2 = C606820NkL.LIZIZ;
                    C606820NkL c606820NkL = C606820NkL.LIZJ;
                    new C607120Nkp();
                    ShopWindowVODataType shopWindowVODataType = ShopWindowVODataType.PIN;
                    this.LJI = shopWindowVODataType;
                    this.LJII = shopWindowVODataType;
                }

                @Override // com.bytedance.android.window.shop.repository.tab.datasource.impl.BaseShopWindowDataSource
                public final void LJFF(InterfaceC607050Nki interfaceC607050Nki, WindowTabDataListResponseDTODeprecated windowTabDataListResponseDTO) {
                    WindowProductTabRequestParamDeprecated reqParam = (WindowProductTabRequestParamDeprecated) interfaceC607050Nki;
                    Intrinsics.checkNotNullParameter(reqParam, "reqParam");
                    Intrinsics.checkNotNullParameter(windowTabDataListResponseDTO, "windowTabDataListResponseDTO");
                    super.LJFF(reqParam, windowTabDataListResponseDTO);
                    List<C0NRB> sortType = windowTabDataListResponseDTO.getSortType();
                    Object obj = null;
                    if (sortType != null) {
                        Iterator<T> it = sortType.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((C0NRB) next).LJFF()) {
                                obj = next;
                                break;
                            }
                        }
                        C0NRB c0nrb = (C0NRB) obj;
                        if (c0nrb != null) {
                            reqParam.setSort(Integer.valueOf(c0nrb.LIZJ()));
                            reqParam.setSortType(Long.valueOf(c0nrb.LIZLLL()));
                        }
                    }
                }

                @Override // com.bytedance.android.window.shop.repository.tab.datasource.impl.BaseShopWindowDataSource
                public final void LIZ(WindowTabDataListResponseDTODeprecated dto, List<C0NPE> voList, InterfaceC607170Nku callback) {
                    C607080Nkl extensionCardControl;
                    C607670Nli c607670Nli;
                    C608850Nnc c608850Nnc;
                    C606080Nj9 c606080Nj9;
                    C607700Nll c607700Nll;
                    C611590Ns2 c611590Ns2;
                    C606080Nj9 c606080Nj92;
                    C0NPE c607320Nl9;
                    List<C0NRB> sortType;
                    Intrinsics.checkNotNullParameter(dto, "dto");
                    Intrinsics.checkNotNullParameter(voList, "voList");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if (((WindowTabRequestParam) this.LIZIZ.LIZIZ()).getPageNum() == 0) {
                        if (((C607120Nkp) this.LIZIZ).LJ) {
                            C606960NkZ topCards = dto.getTopCards();
                            if (topCards != null && topCards.LIZJ() != null) {
                                Map<Integer, C595980NIz> map = WindowDataMapper.LIZ;
                                C0NJY c0njyLJ = WindowDataMapper.LJ(dto.getTopCards(), dto.getTopCards().LIZJ().intValue());
                                if (c0njyLJ != null) {
                                    callback.LLIILZL(new C606180NjJ(CollectionsKt__CollectionsJVMKt.listOf(c0njyLJ), this.LIZ, (ECHybridListVO) null, 12), ShopWindowVODataType.NORMAL);
                                }
                            }
                            int stickyArea = dto.getStickyArea();
                            if (stickyArea != 0) {
                                if (stickyArea != 1) {
                                    if (stickyArea != 2) {
                                        if (stickyArea == 3) {
                                            this.LJFF = true;
                                            this.LJI = ShopWindowVODataType.NORMAL;
                                            this.LJII = ShopWindowVODataType.PIN;
                                        }
                                    } else {
                                        this.LJFF = true;
                                        this.LJI = ShopWindowVODataType.PIN;
                                        this.LJII = ShopWindowVODataType.NORMAL;
                                    }
                                } else {
                                    this.LJFF = true;
                                    ShopWindowVODataType shopWindowVODataType = ShopWindowVODataType.PIN;
                                    this.LJI = shopWindowVODataType;
                                    this.LJII = shopWindowVODataType;
                                }
                            } else {
                                this.LJFF = false;
                                this.LJII = ShopWindowVODataType.PIN;
                            }
                            if (this.LJFF) {
                                C606390Nje c606390NjeLIZ = C607230Nl0.LIZ(dto.getSelectCategoryId(), dto.categories());
                                if (c606390NjeLIZ != null) {
                                    callback.LLIILZL(new C606180NjJ(CollectionsKt__CollectionsJVMKt.listOf(c606390NjeLIZ), this.LIZ, (ECHybridListVO) null, 12), this.LJI);
                                }
                            }
                            if ((dto.getHasMore() || BaseShopWindowDataSource.LIZLLL(dto)) && (sortType = dto.getSortType()) != null) {
                                WindowLayoutType windowLayoutType = ((C607120Nkp) this.LIZIZ).LIZLLL;
                                if (windowLayoutType == null) {
                                    if (dto.getLayout() == -1) {
                                        windowLayoutType = C606980Nkb.LIZ;
                                    } else {
                                        int layout = dto.getLayout();
                                        windowLayoutType = WindowLayoutType.SINGLECOLUMN;
                                        if (layout != windowLayoutType.getType()) {
                                            windowLayoutType = WindowLayoutType.DOUBLECOLUMN;
                                        }
                                    }
                                }
                                C606850NkO c606850NkO = C606840NkN.f1880m;
                                List<C606860NkP> filterType = dto.getFilterType();
                                c606850NkO.getClass();
                                callback.LLIILZL(new C606180NjJ(CollectionsKt__CollectionsJVMKt.listOf(C606850NkO.LIZ(sortType, windowLayoutType, filterType)), this.LIZ, (ECHybridListVO) null, 12), this.LJII);
                            }
                        }
                        if (!dto.getHasMore() && !BaseShopWindowDataSource.LIZLLL(dto)) {
                            C0NPE[] c0npeArr = new C0NPE[1];
                            String targetCategory = ((WindowProductTabRequestParamDeprecated) this.LIZIZ.LIZIZ()).getTargetCategory();
                            if (targetCategory != null && !StringsKt__StringsKt.isBlank(targetCategory) && !Intrinsics.areEqual(targetCategory, GeckoXAdapter.INVALID_BUCKET_ID)) {
                                c607320Nl9 = new C607330NlA();
                            } else {
                                c607320Nl9 = new C607320Nl9();
                            }
                            c0npeArr[0] = c607320Nl9;
                            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c0npeArr);
                            List<Object> tabs = dto.getTabs();
                            if (tabs != null && tabs.size() == 1) {
                                callback.LLIILZL(new C606180NjJ(CollectionsKt__CollectionsJVMKt.listOf(new C596290NKe(C357840Dtj.LIZIZ(12))), this.LIZ, (ECHybridListVO) null, 12), ShopWindowVODataType.PIN);
                            }
                            Iterator<T> it = voList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (((C0NPE) next).a == 102) {
                                    if (next != null) {
                                        listMutableListOf.add(0, next);
                                        voList.remove(next);
                                    }
                                }
                            }
                            callback.LLIILZL(new C606180NjJ(listMutableListOf, this.LIZ, (ECHybridListVO) null, 12), ShopWindowVODataType.NORMAL);
                        }
                    }
                    if (((WindowTabRequestParam) this.LIZIZ.LIZIZ()).getPageNum() == 0) {
                        this.LJIIIIZZ = 0;
                    }
                    for (C0NPE c0npe : voList) {
                        if ((c0npe instanceof C607700Nll) && (c607700Nll = (C607700Nll) c0npe) != null && (c611590Ns2 = c607700Nll.j) != null && (c606080Nj92 = c611590Ns2.C) != null) {
                            int iIntValue = this.LJIIIIZZ + 1;
                            this.LJIIIIZZ = iIntValue;
                            C605410Ni4<Integer> c605410Ni4 = C608240Nmd.LJJIII;
                            Integer num = c0npe.c;
                            if (num != null) {
                                iIntValue = num.intValue();
                            }
                            c606080Nj92.LIZIZ(c605410Ni4, Integer.valueOf(iIntValue));
                        }
                        if ((c0npe instanceof C607670Nli) && (c607670Nli = (C607670Nli) c0npe) != null && (c608850Nnc = c607670Nli.j) != null && (c606080Nj9 = c608850Nnc.C) != null) {
                            int iIntValue2 = this.LJIIIIZZ + 1;
                            this.LJIIIIZZ = iIntValue2;
                            C605410Ni4<Integer> c605410Ni42 = C608240Nmd.LJJIII;
                            Integer num2 = c0npe.c;
                            if (num2 != null) {
                                iIntValue2 = num2.intValue();
                            }
                            c606080Nj9.LIZIZ(c605410Ni42, Integer.valueOf(iIntValue2));
                        }
                    }
                    if (!voList.isEmpty()) {
                        callback.LLIILZL(new C606180NjJ(voList, this.LIZ, (ECHybridListVO) null, 12), ShopWindowVODataType.NORMAL);
                    }
                    if (!dto.getHasMore() && ((extensionCardControl = dto.getExtensionCardControl()) == null || extensionCardControl.LIZ() == null)) {
                        callback.LJJIIZ(this);
                    } else if (((WindowTabRequestParam) this.LIZIZ.LIZIZ()).getPageNum() == 0 && C02Y9.LIZ()) {
                        WindowForceDoFrameMessage.LIZ();
                    }
                }
            };
        }
        if (Intrinsics.areEqual(type, C606820NkL.LJ)) {
            return new BaseShopWindowDataSource<InterfaceC607050Nki, C607250Nl2>() { // from class: X.0NkY
                public int LJFF;

                {
                    ConcurrentHashMap<Integer, C606820NkL> concurrentHashMap2 = C606820NkL.LIZIZ;
                    C606820NkL c606820NkL = C606820NkL.LJ;
                    new C607250Nl2();
                }

                /* JADX WARN: Removed duplicated region for block: B:127:0x01ed  */
                /* JADX WARN: Removed duplicated region for block: B:130:0x01fd  */
                /* JADX WARN: Removed duplicated region for block: B:141:0x021e  */
                @Override // com.bytedance.android.window.shop.repository.tab.datasource.impl.BaseShopWindowDataSource
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(com.bytedance.android.window.shop.repository.dto.WindowTabDataListResponseDTODeprecated r10, java.util.List<X.C0NPE> r11, X.InterfaceC607170Nku r12) {
                    /*
                        Method dump skipped, instructions count: 677
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C606950NkY.LIZ(com.bytedance.android.window.shop.repository.dto.WindowTabDataListResponseDTODeprecated, java.util.List, X.0Nku):void");
                }
            };
        }
        if (Intrinsics.areEqual(type, C606820NkL.LIZLLL)) {
            return new BaseShopWindowDataSource<InterfaceC607050Nki, C607250Nl2>() { // from class: X.0NkU
                {
                    ConcurrentHashMap<Integer, C606820NkL> concurrentHashMap2 = C606820NkL.LIZIZ;
                    C606820NkL c606820NkL = C606820NkL.LIZLLL;
                    new C607250Nl2();
                }
            };
        }
        if (Intrinsics.areEqual(type, C606820NkL.LJFF)) {
            return new BaseShopWindowDataSource<InterfaceC607050Nki, C607250Nl2>() { // from class: X.0NkV
                {
                    ConcurrentHashMap<Integer, C606820NkL> concurrentHashMap2 = C606820NkL.LIZIZ;
                    C606820NkL c606820NkL = C606820NkL.LJFF;
                    new C607250Nl2();
                }

                @Override // com.bytedance.android.window.shop.repository.tab.datasource.impl.BaseShopWindowDataSource
                public final void LIZ(WindowTabDataListResponseDTODeprecated dto, List<C0NPE> voList, InterfaceC607170Nku callback) {
                    C607670Nli c607670Nli;
                    C608850Nnc c608850Nnc;
                    C606080Nj9 c606080Nj9;
                    int iIntValue;
                    Intrinsics.checkNotNullParameter(dto, "dto");
                    Intrinsics.checkNotNullParameter(voList, "voList");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    ((InterfaceC607050Nki) this.LIZIZ.LIZIZ()).getPageNum();
                    for (C0NPE c0npe : voList) {
                        if ((c0npe instanceof C607670Nli) && (c607670Nli = (C607670Nli) c0npe) != null && (c608850Nnc = c607670Nli.j) != null && (c606080Nj9 = c608850Nnc.C) != null) {
                            C605410Ni4<Integer> c605410Ni4 = C608240Nmd.LJJIII;
                            Integer num = c0npe.c;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = this.LJ;
                            }
                            c606080Nj9.LIZIZ(c605410Ni4, Integer.valueOf(iIntValue));
                        }
                    }
                    super.LIZ(dto, voList, callback);
                }
            };
        }
        return new BaseShopWindowDataSource<InterfaceC607050Nki, C607250Nl2>(type) { // from class: X.0Nkq
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(type, new C607250Nl2());
                Intrinsics.checkNotNullParameter(type, "type");
            }
        };
    }

    @Override // X.AbstractC606730NkC
    public final void LJI(BaseShopWindowDataSource<? extends InterfaceC607050Nki, ? extends ShopWindowDataSourceConfig<? extends InterfaceC607050Nki>> dataSource, WindowTabDataListResponseDTODeprecated windowTabDataListResponseDTODeprecated, WindowLayoutType windowLayoutType) {
        C607120Nkp c607120Nkp;
        Integer tabType;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        C606820NkL c606820NkLLIZ = null;
        if (windowTabDataListResponseDTODeprecated != null && (tabType = windowTabDataListResponseDTODeprecated.getTabType()) != null) {
            ConcurrentHashMap<Integer, C606820NkL> concurrentHashMap = C606820NkL.LIZIZ;
            c606820NkLLIZ = C606890NkS.LIZ(tabType.intValue());
        }
        if (Intrinsics.areEqual(dataSource.LIZ, c606820NkLLIZ)) {
            C c = dataSource.LIZIZ;
            c.LIZIZ = windowTabDataListResponseDTODeprecated;
            if (c606820NkLLIZ.LIZ == 100 && (c instanceof C607120Nkp) && (c607120Nkp = (C607120Nkp) c) != null) {
                c607120Nkp.LIZLLL = windowLayoutType;
            }
        }
    }
}
