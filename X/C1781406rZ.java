package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.06rZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1781406rZ {
    public final ViewModelProvider LIZ;

    public final <T extends C1627510sLS> T LIZ(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        ViewModel viewModel = this.LIZ.get(cls);
        Intrinsics.checkNotNullExpressionValue(viewModel, "provider[cls]");
        return (T) viewModel;
    }

    public C1781406rZ(FragmentActivity owner, final Function1<? super Class<?>, ? extends Object> function1) {
        ViewModelProvider viewModelProviderOf;
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (function1 == null) {
            viewModelProviderOf = ViewModelProviders.of(owner);
            Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "{\n            ViewModelP…iders.of(owner)\n        }");
        } else {
            viewModelProviderOf = ViewModelProviders.of(owner, new ViewModelProvider.Factory(function1) { // from class: X.06rY
                public final Function1<Class<?>, Object> a;

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(function1, "func");
                    this.a = function1;
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    Object objInvoke = this.a.invoke(modelClass);
                    Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type T of com.bytedance.live.datacontext.FunctionalFactory.create");
                    return (T) objInvoke;
                }
            });
            Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "{\n            ViewModelP…)\n            )\n        }");
        }
        this.LIZ = viewModelProviderOf;
    }

    public C1781406rZ(Fragment owner, final Function1<? super Class<?>, ? extends Object> function1) {
        ViewModelProvider viewModelProviderOf;
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (function1 == null) {
            viewModelProviderOf = ViewModelProviders.of(owner);
            Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "{\n            ViewModelP…iders.of(owner)\n        }");
        } else {
            viewModelProviderOf = ViewModelProviders.of(owner, new ViewModelProvider.Factory(function1) { // from class: X.06rY
                public final Function1<Class<?>, Object> a;

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(function1, "func");
                    this.a = function1;
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    Object objInvoke = this.a.invoke(modelClass);
                    Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type T of com.bytedance.live.datacontext.FunctionalFactory.create");
                    return (T) objInvoke;
                }
            });
            Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "{\n            ViewModelP…)\n            )\n        }");
        }
        this.LIZ = viewModelProviderOf;
    }
}
