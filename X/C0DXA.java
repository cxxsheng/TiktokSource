package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import kotlin.Lazy;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0DXA, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DXA {
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0DXB] */
    public static final C0DXB LIZ(Fragment fragment, final KClass viewModelClass, final ALambdaS838S0100000_7 storeProducer, final Function0 factoryProducer) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(storeProducer, "storeProducer");
        Intrinsics.checkNotNullParameter(factoryProducer, "factoryProducer");
        return new Lazy<VM>(viewModelClass, storeProducer, factoryProducer) { // from class: X.0DXB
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

            {
                Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
                Intrinsics.checkNotNullParameter(storeProducer, "storeProducer");
                Intrinsics.checkNotNullParameter(factoryProducer, "factoryProducer");
                this.a = viewModelClass;
                this.b = storeProducer;
                this.c = factoryProducer;
            }
        };
    }
}
