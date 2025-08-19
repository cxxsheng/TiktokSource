package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0M0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565630M0g {
    @JvmStatic
    public static AbstractC21647719h2 LIZ(final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (AbstractC21647719h2) ViewModelProviders.of(activity, new ViewModelProvider.Factory() { // from class: X.0M0h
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
                return new C2209361BSh(C2209211BRs.LIZ(activity));
            }
        }).get(AbstractC21647719h2.class);
    }
}
