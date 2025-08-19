package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0jpF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1300020jpF {
    @JvmStatic
    public static C1300030jpG LIZ(final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1300030jpG) ViewModelProviders.of(activity, new ViewModelProvider.Factory(activity) { // from class: X.0jpE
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
                Intrinsics.checkNotNullParameter(activity, "lifecycleOwner");
                this.a = activity;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new C1300030jpG(this.a);
            }
        }).get("feed_share_activity_view_model", C1300030jpG.class);
    }
}
