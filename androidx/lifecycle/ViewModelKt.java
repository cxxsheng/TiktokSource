package androidx.lifecycle;

import X.C1G1O;
import X.C1G1P;
import kotlin.NotImplementedError;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes47.dex */
public final class ViewModelKt {
    public static final C1G1P LIZ = new C1G1P();

    public static final CoroutineScope getViewModelScope(ViewModel viewModel) {
        C1G1O c1g1o;
        CoroutineContext immediate;
        Intrinsics.checkNotNullParameter(viewModel, "<this>");
        synchronized (LIZ) {
            c1g1o = (C1G1O) viewModel.getCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (c1g1o == null) {
                try {
                    try {
                        immediate = Dispatchers.getMain().getImmediate();
                    } catch (NotImplementedError unused) {
                        immediate = EmptyCoroutineContext.INSTANCE;
                    }
                } catch (IllegalStateException unused2) {
                    immediate = EmptyCoroutineContext.INSTANCE;
                }
                c1g1o = new C1G1O(immediate.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
                viewModel.addCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", c1g1o);
            }
        }
        return c1g1o;
    }
}
