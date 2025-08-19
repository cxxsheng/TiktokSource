package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0jpg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1300290jpg {
    public static C1306120jz5 LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C1306120jz5) new ViewModelProvider(fragment, new ViewModelProvider.Factory() { // from class: X.0jpf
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
                return new C1306120jz5();
            }
        }).get(C1306120jz5.class);
    }
}
