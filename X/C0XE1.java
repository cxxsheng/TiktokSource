package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0XE1, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XE1 implements ViewModelProvider.Factory {
    public final Application a;
    public final ViewModelProvider.Factory b;
    public final ViewModelStore c;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (Intrinsics.areEqual(modelClass, C817040Vud.class)) {
            return new C817040Vud(this.a, this.c);
        }
        ViewModelProvider.Factory factoryLIZ = this.b;
        if (factoryLIZ == null) {
            factoryLIZ = C0XDA.LIZ(this.a);
        }
        return (T) factoryLIZ.create(modelClass);
    }

    public C0XE1(Application application, ViewModelProvider.Factory factory, ViewModelStore viewModelStore, int i) {
        factory = (i & 2) != 0 ? null : factory;
        viewModelStore = (i & 4) != 0 ? null : viewModelStore;
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = application;
        this.b = factory;
        this.c = viewModelStore;
    }
}
