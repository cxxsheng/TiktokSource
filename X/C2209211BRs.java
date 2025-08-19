package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.1BRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209211BRs {
    @JvmStatic
    public static C2209221BRt LIZ(final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C2209221BRt c2209221BRt = (C2209221BRt) new ViewModelProvider(activity, new ViewModelProvider.Factory() { // from class: X.0Lze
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
                return new C2209221BRt(activity);
            }
        }).get(C2209221BRt.class);
        if (!Intrinsics.areEqual(c2209221BRt.a, activity)) {
            c2209221BRt.a = activity;
            c2209221BRt.g = new C2209381BSj(c2209221BRt.e, c2209221BRt.b, activity);
        }
        return c2209221BRt;
    }
}
