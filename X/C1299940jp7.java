package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0jp7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299940jp7 implements ViewModelProvider.Factory {
    public final FragmentActivity a;
    public final Bundle b;
    public final AuthJsbType c;
    public final int d;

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
        return new AuthLevelViewModel(this.a, this.b, this.c, this.d);
    }

    public C1299940jp7(FragmentActivity fragmentActivity, Bundle intentExtra, AuthJsbType authJsbType, int i) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(intentExtra, "intentExtra");
        Intrinsics.checkNotNullParameter(authJsbType, "authJsbType");
        this.a = fragmentActivity;
        this.b = intentExtra;
        this.c = authJsbType;
        this.d = i;
    }
}
