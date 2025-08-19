package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0Xdk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857530Xdk {
    @JvmStatic
    public static LiveLocalLifeViewModel LIZ(final String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (Intrinsics.areEqual(LiveLocalLifeViewModel.f11070O, "")) {
            LiveLocalLifeViewModel.f11070O = uniqueKey;
        }
        Activity activityLIZ = C21285618Bn.LIZ(uniqueKey);
        if (activityLIZ == null) {
            activityLIZ = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if (activityLIZ instanceof FragmentActivity) {
            return (LiveLocalLifeViewModel) ViewModelProviders.of((FragmentActivity) activityLIZ, new ViewModelProvider.Factory() { // from class: X.0X0U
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
                    return new LiveLocalLifeViewModel(uniqueKey);
                }
            }).get(uniqueKey, LiveLocalLifeViewModel.class);
        }
        return null;
    }
}
