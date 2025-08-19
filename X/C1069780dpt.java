package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.ss.android.ugc.aweme.closefriends.dialog.vm.CFSelectPanelCombineViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0dpt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069780dpt {
    public static CFSelectPanelCombineViewModel LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.isAdded() && !fragment.isDetached()) {
            return (CFSelectPanelCombineViewModel) ViewModelProviders.of(fragment, new ViewModelProvider.Factory() { // from class: X.0dps
                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    return new CFSelectPanelCombineViewModel();
                }
            }).get(CFSelectPanelCombineViewModel.class);
        }
        return null;
    }
}
