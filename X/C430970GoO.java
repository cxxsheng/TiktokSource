package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0GoO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430970GoO implements ViewModelProvider.Factory {
    public final CommonPanelParams a;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    public C430970GoO(CommonPanelParams commonPanelParams) {
        Intrinsics.checkNotNullParameter(commonPanelParams, "commonPanelParams");
        this.a = commonPanelParams;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new C430450GnY(this.a);
    }
}
