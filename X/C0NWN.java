package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.utils.vane.WindowVaneConfigEnum;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NWN, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0NWN {
    public final LifecycleOwner LIZ;
    public final ECWindowViewModel LIZIZ;
    public final WindowHybridTabViewModel LIZJ;

    public abstract WindowVaneConfigEnum LIZIZ();

    public abstract boolean LIZJ(WindowV2ProductItemVO windowV2ProductItemVO, String str);

    public static C0NPE LIZ(WindowV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(item, "item");
        C606080Nj9 c606080Nj9 = item.C;
        if (c606080Nj9 != null) {
            return (C0NPE) c606080Nj9.LIZ(C608240Nmd.LJJIIJ);
        }
        return null;
    }

    public C0NWN(Fragment lifecycleOwner, ECWindowViewModel viewModel, WindowHybridTabViewModel tabViewModel) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tabViewModel, "tabViewModel");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = viewModel;
        this.LIZJ = tabViewModel;
    }
}
