package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.1Dff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2265841Dff {
    public static C2265911Dfm LIZ(final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C2265911Dfm) new ViewModelProvider(activity, new ViewModelProvider.Factory(activity) { // from class: X.1Dfg
            public final FragmentActivity a;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.a = activity;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new C2265911Dfm(new C2265871Dfi(this.a));
            }
        }).get(C2265911Dfm.class);
    }

    @JvmStatic
    public static void LIZIZ(FragmentActivity fragmentActivity, C1681970tlI splitStatus) {
        Intrinsics.checkNotNullParameter(splitStatus, "splitStatus");
        if (fragmentActivity == null) {
            C109X.LIZIZ("MultiScreenControllerVM", "setSplitStatus error : context is NULL");
        } else {
            LIZ(fragmentActivity).Zp0(splitStatus);
        }
    }
}
