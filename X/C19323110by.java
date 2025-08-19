package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.10by, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19323110by<VM extends ViewModel> implements Lazy<VM> {
    public final KClass<VM> a;
    public final Function0<String> b;
    public final Function0<ViewModelStore> c;
    public final Function0<ViewModelProvider.Factory> d;
    public final Function1<VM, Unit> e;
    public VM f;
    public boolean g;

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        if (this.f != null) {
            return true;
        }
        return false;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        VM vm = this.f;
        if (vm == null) {
            vm = (VM) new ViewModelProvider(this.c.invoke(), this.d.invoke(), C389440F8p.LIZIZ).get(this.b.invoke(), JvmClassMappingKt.getJavaClass((KClass) this.a));
            this.f = vm;
        }
        if (!this.g) {
            this.g = true;
            Function1<VM, Unit> function1 = this.e;
            if (function1 != null) {
                function1.invoke(vm);
            }
        }
        return vm;
    }

    public C19323110by(KClass viewModelClass, ALambdaS869S0100000_38 keyFactory, ALambdaS869S0100000_38 storeProducer, ALambdaS869S0100000_38 factoryProducer, Function1 function1) {
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(keyFactory, "keyFactory");
        Intrinsics.checkNotNullParameter(storeProducer, "storeProducer");
        Intrinsics.checkNotNullParameter(factoryProducer, "factoryProducer");
        this.a = viewModelClass;
        this.b = keyFactory;
        this.c = storeProducer;
        this.d = factoryProducer;
        this.e = function1;
    }
}
