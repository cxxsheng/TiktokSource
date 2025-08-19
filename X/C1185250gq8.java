package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185250gq8 extends ViewModelProvider.NewInstanceFactory {
    public final C0ZHL a;

    public C1185250gq8(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        this.a = moduleContext;
    }

    @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(C1193520h3T.class)) {
            return new C1193520h3T(this.a);
        }
        return (T) super.create(modelClass);
    }
}
