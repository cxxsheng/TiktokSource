package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0pK1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511300pK1 {
    @JvmStatic
    public static LiveLocalLifeViewModel LIZ(final String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (Intrinsics.areEqual(LiveLocalLifeViewModel.f8018O, "")) {
            LiveLocalLifeViewModel.f8018O = uniqueKey;
        }
        Activity activityLIZ = C2339871Gbm.LIZ(uniqueKey);
        if (activityLIZ == null) {
            activityLIZ = LiveLifeSaaSUtil.LIZLLL().getCurrentActivity();
        }
        if (activityLIZ instanceof FragmentActivity) {
            return (LiveLocalLifeViewModel) ViewModelProviders.of((FragmentActivity) activityLIZ, new ViewModelProvider.Factory() { // from class: X.0X0S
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
