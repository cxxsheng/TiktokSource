package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0duS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072610duS {
    public static boolean LIZIZ(Activity activity) {
        FragmentActivity fragmentActivity;
        C1659760tBT c1659760tBTLIZ;
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null || (c1659760tBTLIZ = LIZ(fragmentActivity)) == null) {
            return false;
        }
        return c1659760tBTLIZ.Zk1();
    }

    @JvmStatic
    public static C1659760tBT LIZ(final FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            ViewModelProvider viewModelProviderLIZJ = C1669240tQl.LIZJ(fragmentActivity, fragmentActivity, new ViewModelProvider.Factory(fragmentActivity) { // from class: X.0duR
                public final LifecycleOwner a;

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                }

                {
                    Intrinsics.checkNotNullParameter(fragmentActivity, "lifecycleOwner");
                    this.a = fragmentActivity;
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    return new C1659760tBT();
                }
            });
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feed_pip_");
            sb.append(fragmentActivity);
            return (C1659760tBT) viewModelProviderLIZJ.get(StringBuilderCache.release(sb), C1659760tBT.class);
        }
        return null;
    }
}
