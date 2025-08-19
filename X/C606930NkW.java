package X;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ec.window.base.utils.WindowForceDoFrameMessage;
import com.bytedance.android.window.shop.repository.api.WindowProductTabRequestParam;
import com.bytedance.android.window.shop.repository.api.WindowTabRequestParam;
import com.bytedance.android.window.shop.repository.dto.WindowTabDataListResponseDTODeprecated;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowVODataType;
import com.bytedance.android.window.shop.repository.tab.datasource.impl.BaseShopWindowDataSource;
import com.bytedance.android.window.shop.repository.tab.datasource.mapping.WindowDataMapper;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NkW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606930NkW extends BaseShopWindowDataSource<WindowProductTabRequestParam, C607210Nky> {
    public final String LJFF;
    public final ShopWindowVODataType LJI;
    public int LJII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C606930NkW(String str, C606820NkL shopWindowContentType) {
        super(shopWindowContentType, new C607210Nky());
        Intrinsics.checkNotNullParameter(shopWindowContentType, "shopWindowContentType");
        this.LJFF = str;
        ((WindowProductTabRequestParam) this.LIZIZ.LIZIZ()).setTargetCategory(str);
        this.LJI = ShopWindowVODataType.PIN;
    }

    @Override // com.bytedance.android.window.shop.repository.tab.datasource.impl.BaseShopWindowDataSource
    public final void LJFF(InterfaceC607050Nki interfaceC607050Nki, WindowTabDataListResponseDTODeprecated windowTabDataListResponseDTO) {
        WindowProductTabRequestParam reqParam = (WindowProductTabRequestParam) interfaceC607050Nki;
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
        C606080Nj9 c606080Nj9;
        int iIntValue;
        C607670Nli c607670Nli;
        C608850Nnc c608850Nnc;
        C606080Nj9 c606080Nj92;
        AbstractC611300NrZ abstractC611300NrZ;
        WindowV2ProductItemVO windowV2ProductItemVO;
        C606080Nj9 c606080Nj93;
        C607700Nll c607700Nll;
        C611590Ns2 c611590Ns2;
        C606080Nj9 c606080Nj94;
        C0NPE c607320Nl9;
        List<C0NRB> sortType;
        WindowLayoutType windowLayoutType;
        Intrinsics.checkNotNullParameter(dto, "dto");
        Intrinsics.checkNotNullParameter(voList, "voList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        WindowDynamicViewCache.a.LJ(dto.getDynamicViews());
        if (((WindowTabRequestParam) this.LIZIZ.LIZIZ()).getPageNum() == 0) {
            if (((C607210Nky) this.LIZIZ).LIZLLL) {
                C606960NkZ topCards = dto.getTopCards();
                if (topCards != null && topCards.LIZJ() != null) {
                    Map<Integer, C595980NIz> map = WindowDataMapper.LIZ;
                    C0NJY c0njyLJ = WindowDataMapper.LJ(dto.getTopCards(), dto.getTopCards().LIZJ().intValue());
                    if (c0njyLJ != null) {
                        callback.LLIILZL(new C606180NjJ(CollectionsKt__CollectionsJVMKt.listOf(c0njyLJ), this.LIZ, (ECHybridListVO) null, 12), ShopWindowVODataType.NORMAL);
                    }
                }
                List<C610750Nqg> subCategorys = dto.getSubCategorys();
                if (subCategorys != null) {
                    C606970Nka c606970NkaLIZ = C607180Nkv.LIZ(dto.getSelectSubCategory(), subCategorys);
                    if (c606970NkaLIZ == null) {
                        return;
                    } else {
                        callback.LLIILZL(new C606180NjJ(CollectionsKt__CollectionsJVMKt.listOf(c606970NkaLIZ), this.LIZ, (ECHybridListVO) null, 12), ShopWindowVODataType.NORMAL);
                    }
                }
                if ((dto.getHasMore() || BaseShopWindowDataSource.LIZLLL(dto)) && (sortType = dto.getSortType()) != null) {
                    if (dto.getLayout() == -1) {
                        windowLayoutType = C606980Nkb.LIZ;
                    } else {
                        int layout = dto.getLayout();
                        windowLayoutType = WindowLayoutType.SINGLECOLUMN;
                        if (layout != windowLayoutType.getType()) {
                            windowLayoutType = WindowLayoutType.DOUBLECOLUMN;
                        }
                    }
                    C606850NkO c606850NkO = C606840NkN.f1880m;
                    List<C606860NkP> filterType = dto.getFilterType();
                    c606850NkO.getClass();
                    callback.LLIILZL(new C606180NjJ(CollectionsKt__CollectionsJVMKt.listOf(C606850NkO.LIZ(sortType, windowLayoutType, filterType)), this.LIZ, (ECHybridListVO) null, 12), this.LJI);
                }
            }
            if (!dto.getHasMore() && !BaseShopWindowDataSource.LIZLLL(dto) && !dto.getHideEmptyStatus()) {
                C0NPE[] c0npeArr = new C0NPE[1];
                String targetCategory = ((WindowProductTabRequestParam) this.LIZIZ.LIZIZ()).getTargetCategory();
                if (targetCategory != null && !StringsKt__StringsKt.isBlank(targetCategory) && !Intrinsics.areEqual(targetCategory, GeckoXAdapter.INVALID_BUCKET_ID) && this.LIZ.LIZ == 100) {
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
            this.LJII = 0;
        }
        for (C0NPE c0npe : voList) {
            if ((c0npe instanceof C607700Nll) && (c607700Nll = (C607700Nll) c0npe) != null && (c611590Ns2 = c607700Nll.j) != null && (c606080Nj94 = c611590Ns2.C) != null) {
                int iIntValue2 = this.LJII + 1;
                this.LJII = iIntValue2;
                C605410Ni4<Integer> c605410Ni4 = C608240Nmd.LJJIII;
                Integer num = c0npe.c;
                if (num != null) {
                    iIntValue2 = num.intValue();
                }
                c606080Nj94.LIZIZ(c605410Ni4, Integer.valueOf(iIntValue2));
            } else if ((c0npe instanceof AbstractC611300NrZ) && (abstractC611300NrZ = (AbstractC611300NrZ) c0npe) != null && (windowV2ProductItemVO = abstractC611300NrZ.k) != null && (c606080Nj93 = windowV2ProductItemVO.C) != null) {
                int iIntValue3 = this.LJII + 1;
                this.LJII = iIntValue3;
                C605410Ni4<Integer> c605410Ni42 = C608240Nmd.LJJIII;
                Integer num2 = c0npe.c;
                if (num2 != null) {
                    iIntValue3 = num2.intValue();
                }
                c606080Nj93.LIZIZ(c605410Ni42, Integer.valueOf(iIntValue3));
            } else if ((c0npe instanceof C607670Nli) && (c607670Nli = (C607670Nli) c0npe) != null && (c608850Nnc = c607670Nli.j) != null && (c606080Nj92 = c608850Nnc.C) != null) {
                C605410Ni4<Integer> c605410Ni43 = C608240Nmd.LJJIII;
                if (c606080Nj92.LIZ(c605410Ni43) == null) {
                    int iIntValue4 = this.LJ + 1;
                    this.LJ = iIntValue4;
                    Integer num3 = c0npe.c;
                    if (num3 != null) {
                        iIntValue4 = num3.intValue();
                    }
                    c606080Nj92.LIZIZ(c605410Ni43, Integer.valueOf(iIntValue4));
                }
            } else {
                WindowV2ProductItemVO windowV2ProductItemVOLIZIZ = c0npe.LIZIZ();
                if (windowV2ProductItemVOLIZIZ != null && (c606080Nj9 = windowV2ProductItemVOLIZIZ.C) != null) {
                    C605410Ni4<Integer> c605410Ni44 = C608240Nmd.LJJIII;
                    if (c606080Nj9.LIZ(c605410Ni44) == null) {
                        this.LJII++;
                        Integer num4 = c0npe.c;
                        if (num4 != null) {
                            iIntValue = num4.intValue();
                        } else {
                            iIntValue = this.LJ;
                        }
                        c606080Nj9.LIZIZ(c605410Ni44, Integer.valueOf(iIntValue));
                    }
                }
            }
        }
        if (!voList.isEmpty()) {
            callback.LLJILLL(dto, (InterfaceC607050Nki) this.LIZIZ.LIZIZ());
            callback.LLIILZL(new C606180NjJ(voList, this.LIZ, (ECHybridListVO) null, 12), ShopWindowVODataType.NORMAL);
        }
        if (dto.getHasMore() || ((extensionCardControl = dto.getExtensionCardControl()) != null && extensionCardControl.LIZIZ())) {
            if (((WindowTabRequestParam) this.LIZIZ.LIZIZ()).getPageNum() == 0 && C597630NPi.LJFF() == 1) {
                WindowForceDoFrameMessage.LIZ();
                return;
            }
            return;
        }
        callback.LJJIIZ(this);
    }
}
