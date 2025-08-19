package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import kotlin.Lazy;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0DXC, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DXC<VM extends ViewModel> implements Lazy<VM> {
    public final KClass<VM> a;
    public final Function0<ViewModelStore> b;
    public final Function0<ViewModelProvider.Factory> c;
    public VM d;

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        VM vm = this.d;
        if (vm == null) {
            VM vm2 = (VM) new ViewModelProvider(this.b.invoke(), this.c.invoke(), C389440F8p.LIZIZ).get(JvmClassMappingKt.getJavaClass((KClass) this.a));
            this.d = vm2;
            return vm2;
        }
        return vm;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0DXC(KClass<VM> viewModelClass, Function0<? extends ViewModelStore> storeProducer, Function0<? extends ViewModelProvider.Factory> factoryProducer) {
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(storeProducer, "storeProducer");
        Intrinsics.checkNotNullParameter(factoryProducer, "factoryProducer");
        this.a = viewModelClass;
        this.b = storeProducer;
        this.c = factoryProducer;
    }
}
