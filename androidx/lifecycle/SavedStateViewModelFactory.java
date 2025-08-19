package androidx.lifecycle;

import X.C0XDA;
import X.C187R;
import X.C1ATC;
import X.C2181691AJw;
import X.C2181701AJx;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes42.dex */
public final class SavedStateViewModelFactory extends ViewModelProvider.OnRequeryFactory implements ViewModelProvider.Factory {
    public final Application a;
    public final ViewModelProvider.AndroidViewModelFactory b;
    public final Bundle c;
    public final Lifecycle d;
    public final SavedStateRegistry e;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    public SavedStateViewModelFactory() {
        this.b = new ViewModelProvider.AndroidViewModelFactory();
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return (T) create(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.ViewModelProvider.OnRequeryFactory
    public final void onRequery(ViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (this.d != null) {
            SavedStateRegistry savedStateRegistry = this.e;
            Intrinsics.checkNotNull(savedStateRegistry);
            Lifecycle lifecycle = this.d;
            Intrinsics.checkNotNull(lifecycle);
            C2181691AJw.LIZ(viewModel, savedStateRegistry, lifecycle);
        }
    }

    public final <T extends ViewModel> T create(String key, Class<T> modelClass) throws NoSuchMethodException, SecurityException {
        Constructor constructorLIZ;
        T t2;
        Application application;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Lifecycle lifecycle = this.d;
        if (lifecycle != null) {
            boolean zIsAssignableFrom = AndroidViewModel.class.isAssignableFrom(modelClass);
            if (zIsAssignableFrom && this.a != null) {
                constructorLIZ = C187R.LIZ(modelClass, C187R.LIZ);
            } else {
                constructorLIZ = C187R.LIZ(modelClass, C187R.LIZIZ);
            }
            if (constructorLIZ == null) {
                if (this.a != null) {
                    return (T) this.b.create(modelClass);
                }
                ViewModelProvider.NewInstanceFactory.Companion.getClass();
                if (ViewModelProvider.NewInstanceFactory._instance == null) {
                    ViewModelProvider.NewInstanceFactory._instance = new ViewModelProvider.NewInstanceFactory();
                }
                ViewModelProvider.NewInstanceFactory newInstanceFactory = ViewModelProvider.NewInstanceFactory._instance;
                Intrinsics.checkNotNull(newInstanceFactory);
                return (T) newInstanceFactory.create(modelClass);
            }
            SavedStateRegistry savedStateRegistry = this.e;
            Intrinsics.checkNotNull(savedStateRegistry);
            C2181701AJx c2181701AJxLIZIZ = C2181691AJw.LIZIZ(savedStateRegistry, lifecycle, key, this.c);
            if (zIsAssignableFrom && (application = this.a) != null) {
                Intrinsics.checkNotNull(application);
                t2 = (T) C187R.LIZIZ(modelClass, constructorLIZ, application, c2181701AJxLIZIZ.b);
            } else {
                t2 = (T) C187R.LIZIZ(modelClass, constructorLIZ, c2181701AJxLIZIZ.b);
            }
            t2.addCloseable("androidx.lifecycle.savedstate.vm.tag", c2181701AJxLIZIZ);
            return t2;
        }
        throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass, CreationExtras extras) throws SecurityException {
        Constructor constructorLIZ;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        String str = (String) extras.LIZ(ViewModelProvider.NewInstanceFactory.VIEW_MODEL_KEY);
        if (str != null) {
            if (extras.LIZ(C1ATC.LIZ) != null && extras.LIZ(C1ATC.LIZIZ) != null) {
                Object objLIZ = extras.LIZ(ViewModelProvider.AndroidViewModelFactory.c);
                boolean zIsAssignableFrom = AndroidViewModel.class.isAssignableFrom(modelClass);
                if (zIsAssignableFrom && objLIZ != null) {
                    constructorLIZ = C187R.LIZ(modelClass, C187R.LIZ);
                } else {
                    constructorLIZ = C187R.LIZ(modelClass, C187R.LIZIZ);
                }
                if (constructorLIZ == null) {
                    return (T) this.b.create(modelClass, extras);
                }
                if (zIsAssignableFrom && objLIZ != null) {
                    return (T) C187R.LIZIZ(modelClass, constructorLIZ, objLIZ, C1ATC.LIZ(extras));
                }
                return (T) C187R.LIZIZ(modelClass, constructorLIZ, C1ATC.LIZ(extras));
            }
            if (this.d != null) {
                return (T) create(str, modelClass);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    public SavedStateViewModelFactory(Application application, SavedStateRegistryOwner owner, Bundle bundle) {
        ViewModelProvider.AndroidViewModelFactory androidViewModelFactory;
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.e = owner.getSavedStateRegistry();
        this.d = owner.getLifecycle();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            androidViewModelFactory = C0XDA.LIZ(application);
        } else {
            androidViewModelFactory = new ViewModelProvider.AndroidViewModelFactory();
        }
        this.b = androidViewModelFactory;
    }
}
