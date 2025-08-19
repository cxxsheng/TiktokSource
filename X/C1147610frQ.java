package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0frQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147610frQ {
    @JvmStatic
    public static C1147150fqg LIZ(FragmentActivity fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C1147150fqg) ViewModelProviders.of(fragment, new ViewModelProvider.Factory() { // from class: X.0ggr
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
                return new C1147150fqg();
            }
        }).get(C1147150fqg.class);
    }
}
