package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0d8Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042830d8Q {
    public static C1045850dDI LIZ() {
        FragmentActivity fragmentActivity;
        C1045850dDI c1045850dDILIZIZ;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) currentActivity) == null || (c1045850dDILIZIZ = LIZIZ(fragmentActivity)) == null) {
            return null;
        }
        return c1045850dDILIZIZ;
    }

    public static C1045850dDI LIZIZ(final FragmentActivity fragmentActivity) {
        if (fragmentActivity != null && !fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
            return (C1045850dDI) new ViewModelProvider(fragmentActivity, new ViewModelProvider.Factory() { // from class: X.0dOK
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
                    return new C1045850dDI(fragmentActivity);
                }
            }).get(C1045850dDI.class);
        }
        return null;
    }
}
