package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.ss.android.ugc.aweme.following.ui.viewmodel.OtherFollowingRelationViewModel;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.111C, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C111C implements ViewModelProvider.Factory {
    public final C194765111s a;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    public C111C(C194765111s param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (Intrinsics.areEqual(modelClass, SelfFollowingRelationViewModel.class)) {
            return new SelfFollowingRelationViewModel(this.a);
        }
        if (Intrinsics.areEqual(modelClass, OtherFollowingRelationViewModel.class)) {
            return new OtherFollowingRelationViewModel(this.a);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
