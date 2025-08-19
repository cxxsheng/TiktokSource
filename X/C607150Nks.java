package X;

import com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607150Nks {
    public final ECWindowViewModel LIZ;
    public final WindowHybridTabViewModel LIZIZ;
    public final C0NPE LIZJ;

    public C607150Nks(ECWindowViewModel viewModel, WindowHybridTabViewModel tabViewModel, C0NPE itemVO) {
        long j;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tabViewModel, "tabViewModel");
        Intrinsics.checkNotNullParameter(itemVO, "itemVO");
        this.LIZ = viewModel;
        this.LIZIZ = tabViewModel;
        this.LIZJ = itemVO;
        synchronized (C607540NlV.LIZ) {
            C607540NlV.LIZIZ++;
            j = C607540NlV.LIZIZ;
        }
        String.valueOf(j);
    }
}
