package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.utils.vane.WindowVaneConfigEnum;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NWL, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NWL extends C0NWN {
    @Override // X.C0NWN
    public final WindowVaneConfigEnum LIZIZ() {
        return WindowVaneConfigEnum.SEARCH_VANE;
    }

    @Override // X.C0NWN
    public final boolean LIZJ(WindowV2ProductItemVO itemVO, String categoryId) {
        Intrinsics.checkNotNullParameter(itemVO, "itemVO");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        C0NPE c0npeLIZ = C0NWN.LIZ(itemVO);
        if (c0npeLIZ == null) {
            return false;
        }
        WindowHybridTabViewModel windowHybridTabViewModel = this.LIZJ;
        C605410Ni4<Function2<C0NPE, Integer, Boolean>> dataKey = WindowHybridTabViewModel.z;
        windowHybridTabViewModel.getClass();
        Intrinsics.checkNotNullParameter(dataKey, "dataKey");
        Function2 function2 = (Function2) windowHybridTabViewModel.l.LIZ(dataKey);
        if (function2 == null || ((Boolean) function2.invoke(c0npeLIZ, Integer.valueOf(ECSettingKeys.getEC_WINDOW_DYNAMIC_INSERT_CARD_GAP()))).booleanValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NWL(Fragment lifecycleOwner, ECWindowViewModel viewModel, WindowHybridTabViewModel tabViewModel) {
        super(lifecycleOwner, viewModel, tabViewModel);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tabViewModel, "tabViewModel");
    }
}
