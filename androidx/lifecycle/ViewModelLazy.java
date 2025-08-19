package androidx.lifecycle;

import X.C851710XMo;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public final class ViewModelLazy<VM extends ViewModel> implements Lazy<VM> {
    public final KClass<VM> a;
    public final Function0<ViewModelStore> b;
    public final Function0<ViewModelProvider.Factory> c;
    public final Function0<CreationExtras> d;
    public VM e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewModelLazy(KClass<VM> viewModelClass, Function0<? extends ViewModelStore> storeProducer, Function0<? extends ViewModelProvider.Factory> factoryProducer) {
        this(viewModelClass, storeProducer, factoryProducer, 0);
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(storeProducer, "storeProducer");
        Intrinsics.checkNotNullParameter(factoryProducer, "factoryProducer");
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        if (this.e != null) {
            return true;
        }
        return false;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        VM vm = this.e;
        if (vm == null) {
            ViewModelStore viewModelStoreInvoke = this.b.invoke();
            ViewModelProvider.Factory factoryInvoke = this.c.invoke();
            CreationExtras creationExtrasInvoke = this.d.invoke();
            ViewModelProvider.Companion.getClass();
            VM vm2 = (VM) C851710XMo.LIZ(viewModelStoreInvoke, factoryInvoke, creationExtrasInvoke).get(this.a);
            this.e = vm2;
            return vm2;
        }
        return vm;
    }

    public /* synthetic */ ViewModelLazy(KClass kClass, Function0 function0, Function0 function02, int i) {
        this(kClass, (Function0<? extends ViewModelStore>) function0, (Function0<? extends ViewModelProvider.Factory>) function02, AFLambdaS304S0000000_8.get$arr$(61));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewModelLazy(KClass<VM> viewModelClass, Function0<? extends ViewModelStore> storeProducer, Function0<? extends ViewModelProvider.Factory> factoryProducer, Function0<? extends CreationExtras> extrasProducer) {
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(storeProducer, "storeProducer");
        Intrinsics.checkNotNullParameter(factoryProducer, "factoryProducer");
        Intrinsics.checkNotNullParameter(extrasProducer, "extrasProducer");
        this.a = viewModelClass;
        this.b = storeProducer;
        this.c = factoryProducer;
        this.d = extrasProducer;
    }
}
