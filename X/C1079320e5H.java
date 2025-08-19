package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0e5H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079320e5H {
    public static Activity LIZ(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return LIZ(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static InterfaceC1067450dm8 LIZIZ(Context context, String str, String str2) {
        final Activity activityLIZ = LIZ(context);
        if (activityLIZ instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activityLIZ;
            if (fragmentActivity.getApplication() != null) {
                return ((C1079310e5G) ViewModelProviders.of(fragmentActivity, new ViewModelProvider.Factory() { // from class: X.0e5I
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
                        return new C1079310e5G((FragmentActivity) activityLIZ);
                    }
                }).get(C1079310e5G.class)).hQ0(str, str2);
            }
            return null;
        }
        return null;
    }
}
