package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0jpQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1300130jpQ {
    @JvmStatic
    public static AnonymousClass1470 LIZ(final Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (AnonymousClass1470) C1669240tQl.LIZIZ(fragment, fragment, new ViewModelProvider.Factory(fragment) { // from class: X.0jp9
            public final LifecycleOwner a;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            {
                Intrinsics.checkNotNullParameter(fragment, "lifecycleOwner");
                this.a = fragment;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new AnonymousClass1470(this.a);
            }
        }).get("feed_share_view_model", AnonymousClass1470.class);
    }
}
