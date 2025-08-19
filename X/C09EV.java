package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.09EV, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09EV {
    public static C1306220jzF LIZ(TeenAmeBaseFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C1306220jzF) new ViewModelProvider(fragment, new ViewModelProvider.Factory() { // from class: X.09EW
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
                return new C1306220jzF();
            }
        }).get(C1306220jzF.class);
    }
}
