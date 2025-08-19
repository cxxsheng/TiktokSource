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

/* renamed from: X.08dD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2202008dD {
    @JvmStatic
    public static C2198008cZ LIZ(final FragmentActivity fragmentActivity, final String str) {
        if (str == null) {
            str = "";
        }
        if (fragmentActivity != null) {
            ViewModelProvider viewModelProviderLIZJ = C1669240tQl.LIZJ(fragmentActivity, fragmentActivity, new ViewModelProvider.Factory(fragmentActivity, str) { // from class: X.09Ca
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
                    return new C2198008cZ(this.a);
                }

                {
                    Intrinsics.checkNotNullParameter(fragmentActivity, "lifecycleOwner");
                    this.a = fragmentActivity;
                }
            });
            StringBuilder sb = StringBuilderCache.get();
            sb.append("related_video_view_model_");
            sb.append(fragmentActivity);
            sb.append(str);
            return (C2198008cZ) viewModelProviderLIZJ.get(StringBuilderCache.release(sb), C2198008cZ.class);
        }
        return null;
    }
}
