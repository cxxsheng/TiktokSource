package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.06rc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1781706rc implements ViewModelProvider.Factory {
    public final /* synthetic */ Function0<ViewModel> a;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1781706rc(Function0<? extends ViewModel> function0) {
        this.a = function0;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        ViewModel viewModelInvoke = this.a.invoke();
        Intrinsics.checkNotNull(viewModelInvoke, "null cannot be cast to non-null type T of com.bytedance.ies.ugc.aweme.classroom.utils.lifecycle.ViewModelFactory.of.<no name provided>.create");
        return (T) viewModelInvoke;
    }
}
