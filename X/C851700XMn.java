package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0XMn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851700XMn {
    public final ViewModelStore LIZ;
    public final ViewModelProvider.Factory LIZIZ;
    public final CreationExtras LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.lifecycle.ViewModelProvider$Factory, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.lifecycle.ViewModelProvider$Factory] */
    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.lifecycle.ViewModelProvider$Factory] */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.lifecycle.ViewModel] */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.lifecycle.ViewModel] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, kotlin.reflect.KClass] */
    public final ViewModel LIZ(String key, KClass modelClass) {
        ViewModel viewModelCreate;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(key, "key");
        ViewModel viewModel = this.LIZ.get(key);
        if (modelClass.isInstance(viewModel)) {
            Object obj = this.LIZIZ;
            if (obj instanceof ViewModelProvider.OnRequeryFactory) {
                Intrinsics.checkNotNull(viewModel);
                ((ViewModelProvider.OnRequeryFactory) obj).onRequery(viewModel);
            }
            Intrinsics.checkNotNull(viewModel, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
            return viewModel;
        }
        C389430F8o c389430F8o = new C389430F8o(this.LIZJ);
        c389430F8o.LIZIZ(C0XDH.LIZ, key);
        ?? factory = this.LIZIZ;
        Intrinsics.checkNotNullParameter(factory, "factory");
        try {
            try {
                factory = factory.create(modelClass, c389430F8o);
                viewModelCreate = factory;
            } catch (AbstractMethodError unused) {
                viewModelCreate = factory.create(JvmClassMappingKt.getJavaClass((KClass) modelClass));
            }
        } catch (AbstractMethodError unused2) {
            factory = factory.create(JvmClassMappingKt.getJavaClass((KClass) modelClass), c389430F8o);
            viewModelCreate = factory;
        }
        this.LIZ.put(key, viewModelCreate);
        return viewModelCreate;
    }

    public C851700XMn(ViewModelStore store, ViewModelProvider.Factory factory, CreationExtras extras) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.LIZ = store;
        this.LIZIZ = factory;
        this.LIZJ = extras;
    }
}
