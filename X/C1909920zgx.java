package X;

import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zgx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909920zgx implements InterfaceC1909750zgg {
    public static final C1909920zgx LIZ = new C1909920zgx();

    @Override // X.InterfaceC1909750zgg
    public final void LIZ(DitoViewModel ditoViewModel, C1910320zhb ditoTreeNode) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(ditoTreeNode, "ditoTreeNode");
    }

    @Override // X.InterfaceC1909750zgg
    public final boolean LIZIZ(DitoViewModel viewModel) {
        DitoPageInfo ditoPageInfoLIZIZ;
        Map<String, Object> data;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (viewModel.LJIIJ().LJIIZILJ || (ditoPageInfoLIZIZ = DitoExtUtilsKt.LIZIZ(viewModel)) == null || (data = ditoPageInfoLIZIZ.getData()) == null) {
            return false;
        }
        return Intrinsics.areEqual(data.get("_dito_enable_load_strategy"), Boolean.TRUE);
    }
}
