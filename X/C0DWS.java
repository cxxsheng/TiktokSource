package X;

import androidx.lifecycle.JediViewHolderProxyViewModelStore;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DWS, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DWS {
    public static final /* synthetic */ int LIZJ = 0;
    public final ViewModelProvider.Factory LIZ;
    public final JediViewHolderProxyViewModelStore LIZIZ;

    public C0DWS(ViewModelProvider.Factory factory, JediViewHolderProxyViewModelStore store) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(store, "store");
        this.LIZ = factory;
        this.LIZIZ = store;
    }

    public final <VM extends ViewModel> VM LIZ(String key, Class<VM> clazz) {
        VM viewModel;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        JediViewHolderProxyViewModelStore jediViewHolderProxyViewModelStore = this.LIZIZ;
        jediViewHolderProxyViewModelStore.getClass();
        VM vm = (VM) ((HashMap) jediViewHolderProxyViewModelStore.LIZ.getValue()).get(key);
        if (clazz.isInstance(vm)) {
            Intrinsics.checkNotNull(vm, "null cannot be cast to non-null type VM of com.bytedance.jedi.ext.adapter.JediViewHolderViewModelProvider.get$lambda$0");
            return vm;
        }
        synchronized (clazz) {
            viewModel = (VM) this.LIZ.create(clazz);
        }
        JediViewHolderProxyViewModelStore jediViewHolderProxyViewModelStore2 = this.LIZIZ;
        jediViewHolderProxyViewModelStore2.getClass();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ViewModel viewModel2 = (ViewModel) ((HashMap) jediViewHolderProxyViewModelStore2.LIZ.getValue()).put(key, viewModel);
        if (viewModel2 != null) {
            viewModel2.onCleared();
        }
        return viewModel;
    }
}
