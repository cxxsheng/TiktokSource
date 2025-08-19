package X;

import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zi0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1910570zi0 {
    public <T> T LIZ(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (Intrinsics.areEqual(clazz, AbstractC1913470zmg.class)) {
            t2 = (T) new AbstractC1913470zmg() { // from class: X.0ziB
            };
        } else if (Intrinsics.areEqual(clazz, InterfaceC1916400zrP.class)) {
            t2 = (T) new C1910700ziD() { // from class: X.0ziC
            };
        } else if (Intrinsics.areEqual(clazz, InterfaceC1910370zhg.class)) {
            t2 = (T) Dito.LJIIIIZZ.getValue();
        } else if (Intrinsics.areEqual(clazz, InterfaceC1910640zi7.class)) {
            t2 = (T) new InterfaceC1910640zi7() { // from class: X.0zi4
                @Override // X.InterfaceC1910640zi7
                public final String LIZIZ(DitoViewModel viewModel, BaseDitoModel baseDitoModel, BaseDitoView ditoView) {
                    Object objLJFF;
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    Intrinsics.checkNotNullParameter(ditoView, "ditoView");
                    if (baseDitoModel != null) {
                        objLJFF = C1912220zkf.LJFF(baseDitoModel, "preset_size_cache", new ALambdaS279S0300000_4(baseDitoModel, (BaseDitoModel<?>) viewModel, (DitoViewModel) ditoView, (BaseDitoView<?>) 1));
                    } else {
                        objLJFF = null;
                    }
                    return (String) objLJFF;
                }

                @Override // X.InterfaceC1910640zi7
                public final boolean LIZ(DitoViewModel viewModel, BaseDitoModel baseDitoModel, BaseDitoView ditoView) {
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    Intrinsics.checkNotNullParameter(ditoView, "ditoView");
                    if (baseDitoModel != null) {
                        return Intrinsics.areEqual(C1912220zkf.LJFF(baseDitoModel, "enable_preset_size_cache", new ALambdaS311S0300000_37(viewModel, (DitoViewModel) baseDitoModel, (BaseDitoModel<?>) ditoView, (BaseDitoView<?>) 13)), Boolean.TRUE);
                    }
                    return false;
                }
            };
        } else if (Intrinsics.areEqual(clazz, InterfaceC1909700zgb.class)) {
            t2 = (T) new InterfaceC1909700zgb() { // from class: X.0zgw
                @Override // X.InterfaceC1909700zgb
                public final boolean LIZIZ(DitoViewModel viewModel) {
                    DitoPageInfo ditoPageInfoLIZ;
                    Map<String, Object> data;
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    if (viewModel.LJIIL().LJIIZILJ || (ditoPageInfoLIZ = C1912220zkf.LIZ(viewModel)) == null || (data = ditoPageInfoLIZ.getData()) == null) {
                        return false;
                    }
                    return Intrinsics.areEqual(data.get("_dito_enable_load_strategy"), Boolean.TRUE);
                }

                @Override // X.InterfaceC1909700zgb
                public final void LIZ(DitoViewModel ditoViewModel, C1910330zhc ditoTreeNode) {
                    Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
                    Intrinsics.checkNotNullParameter(ditoTreeNode, "ditoTreeNode");
                    ditoViewModel.a.wW(ditoTreeNode);
                }
            };
        } else if (Intrinsics.areEqual(clazz, InterfaceC1911290zjA.class)) {
            t2 = (T) new InterfaceC1911290zjA() { // from class: X.0ziA
                @Override // X.InterfaceC1911290zjA
                public final boolean LIZ() {
                    return false;
                }
            };
        } else {
            if (Intrinsics.areEqual(clazz, InterfaceC1905240zZP.class)) {
                t2 = (T) new InterfaceC1905240zZP() { // from class: X.0zZO
                    @Override // X.InterfaceC1905240zZP
                    public final C1905250zZQ LIZ(DitoViewModel viewModel) {
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new C1905250zZQ(null, null, null);
                    }
                };
            }
            return null;
        }
        if (t2 != null) {
            return t2;
        }
        return null;
    }
}
