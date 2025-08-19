package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0jlg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297810jlg {
    @JvmStatic
    public static void LIZIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1297800jlf c1297800jlfLIZ = LIZ(activity);
        if (c1297800jlfLIZ != null) {
            c1297800jlfLIZ.b.setValue(Boolean.TRUE);
        }
    }

    @JvmStatic
    public static C1297800jlf LIZ(Activity activity) {
        final FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!(activity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity) == null) {
            return null;
        }
        return (C1297800jlf) ViewModelProviders.of(fragmentActivity, new ViewModelProvider.Factory(fragmentActivity) { // from class: X.0jp6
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
                Intrinsics.checkNotNullParameter(fragmentActivity, "lifecycleOwner");
                this.a = fragmentActivity;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new C1297800jlf(this.a);
            }
        }).get("MatchShareViewModel", C1297800jlf.class);
    }
}
