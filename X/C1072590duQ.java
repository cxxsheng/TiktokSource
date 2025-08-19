package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0duQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072590duQ {
    @JvmStatic
    public static C1656370t60 LIZ(final FragmentActivity fragmentActivity, final String str) {
        if (str == null) {
            str = "";
        }
        if (fragmentActivity != null) {
            ViewModelProvider viewModelProviderLIZJ = C1669240tQl.LIZJ(fragmentActivity, fragmentActivity, new ViewModelProvider.Factory(fragmentActivity, str) { // from class: X.0duP
                public final LifecycleOwner a;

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
                    return new C1656370t60(this.a);
                }

                {
                    Intrinsics.checkNotNullParameter(fragmentActivity, "lifecycleOwner");
                    this.a = fragmentActivity;
                }
            });
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FEED_CONTROL_");
            sb.append(fragmentActivity);
            sb.append(str);
            return (C1656370t60) viewModelProviderLIZJ.get(StringBuilderCache.release(sb), C1656370t60.class);
        }
        return null;
    }
}
