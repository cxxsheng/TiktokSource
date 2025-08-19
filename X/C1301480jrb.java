package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0jrb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301480jrb {
    public static C1402880mV9 LIZ(final Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.isAdded() && !fragment.isDetached()) {
            return (C1402880mV9) ViewModelProviders.of(fragment, new ViewModelProvider.Factory() { // from class: X.0jra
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
                    FragmentActivity activity = fragment.getActivity();
                    if (activity != null && (!activity.isDestroyed())) {
                        return new C1402880mV9(C1300080jpL.LIZ(activity).a);
                    }
                    C1402880mV9 c1402880mV9 = new C1402880mV9(new C1403090mVU());
                    Intrinsics.checkNotNull(c1402880mV9, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.closefriends.moment3.feed.viewmodel.MomentFeedViewModel.Companion.get.<no name provided>.create");
                    return c1402880mV9;
                }
            }).get(C1402880mV9.class);
        }
        return new C1402880mV9(new C1403090mVU());
    }
}
