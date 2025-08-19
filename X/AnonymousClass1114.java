package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.ss.android.ugc.aweme.following.ui.viewmodel.OtherFollowerRelationViewModel;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.1114, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1114 implements ViewModelProvider.Factory {
    public final C194765111s a;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    public AnonymousClass1114(C194765111s param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (Intrinsics.areEqual(modelClass, SelfFollowerRelationViewModel.class)) {
            return new SelfFollowerRelationViewModel(this.a);
        }
        if (Intrinsics.areEqual(modelClass, OtherFollowerRelationViewModel.class)) {
            return new OtherFollowerRelationViewModel(this.a);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
