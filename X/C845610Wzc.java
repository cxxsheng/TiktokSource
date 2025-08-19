package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0Wzc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845610Wzc<VM extends ViewModel> implements Lazy<VM> {
    public final KClass<VM> a;
    public final Function0<String> b;
    public final Function0<LifecycleOwner> c;
    public final Function0<ViewModelProvider.Factory> d;
    public VM e;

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
            ViewModelProvider.Factory factoryInvoke = this.d.invoke();
            if (this.b != null) {
                vm = (VM) new C817020Vub(factoryInvoke).LIZ(this.c.invoke().getLifecycle(), this.b.invoke(), JvmClassMappingKt.getJavaClass((KClass) this.a));
            } else {
                C817020Vub c817020Vub = new C817020Vub(factoryInvoke);
                Lifecycle lifecycle = this.c.invoke().getLifecycle();
                Class javaClass = JvmClassMappingKt.getJavaClass((KClass) this.a);
                String canonicalName = javaClass.getCanonicalName();
                if (canonicalName != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("androidx.lifecycle.ViewModelProvider.DefaultKey:");
                    sb.append(canonicalName);
                    vm = (VM) c817020Vub.LIZ(lifecycle, StringBuilderCache.release(sb), javaClass);
                } else {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
            }
            this.e = vm;
        }
        return vm;
    }

    public C845610Wzc(KClass viewModelClass, Function0 function0, ALambdaS851S0100000_20 lifecycleProducer, Function0 factoryProducer) {
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(lifecycleProducer, "lifecycleProducer");
        Intrinsics.checkNotNullParameter(factoryProducer, "factoryProducer");
        this.a = viewModelClass;
        this.b = function0;
        this.c = lifecycleProducer;
        this.d = factoryProducer;
    }
}
