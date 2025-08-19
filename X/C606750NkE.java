package X;

import com.bytedance.android.window.shop.home.tab.common.CategoryRequestParamKey;
import com.bytedance.android.window.shop.home.tab.common.WindowTabRequestParamKey;
import com.bytedance.android.window.shop.repository.dto.WindowTabDataListResponseDTODeprecated;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowDataSourceConfig;
import com.bytedance.android.window.shop.repository.tab.datasource.impl.BaseShopWindowDataSource;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NkE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606750NkE extends AbstractC606730NkC<CategoryRequestParamKey> {
    @Override // X.AbstractC606730NkC
    public final BaseShopWindowDataSource LIZJ(WindowTabRequestParamKey windowTabRequestParamKey) {
        CategoryRequestParamKey key = (CategoryRequestParamKey) windowTabRequestParamKey;
        Intrinsics.checkNotNullParameter(key, "key");
        Integer tabType = key.getTabType();
        if (tabType != null && tabType.intValue() == 500) {
            return new C606930NkW(key.getCategoryId(), C606820NkL.LJI);
        }
        return new C606930NkW(key.getCategoryId(), C606820NkL.LIZJ);
    }

    @Override // X.AbstractC606730NkC
    public final void LJI(BaseShopWindowDataSource<? extends InterfaceC607050Nki, ? extends ShopWindowDataSourceConfig<? extends InterfaceC607050Nki>> dataSource, WindowTabDataListResponseDTODeprecated windowTabDataListResponseDTODeprecated, WindowLayoutType windowLayoutType) {
        String str;
        C607120Nkp c607120Nkp;
        C606930NkW c606930NkW;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        String selectCategoryId = null;
        if ((dataSource instanceof C606930NkW) && (c606930NkW = (C606930NkW) dataSource) != null) {
            str = c606930NkW.LJFF;
        } else {
            str = null;
        }
        if (windowTabDataListResponseDTODeprecated != null) {
            selectCategoryId = windowTabDataListResponseDTODeprecated.getSelectCategoryId();
        }
        if (Intrinsics.areEqual(str, selectCategoryId)) {
            dataSource.LIZIZ.LIZIZ = windowTabDataListResponseDTODeprecated;
        }
        C c = dataSource.LIZIZ;
        if ((c instanceof C607120Nkp) && (c607120Nkp = (C607120Nkp) c) != null) {
            c607120Nkp.LIZLLL = windowLayoutType;
        }
    }
}
