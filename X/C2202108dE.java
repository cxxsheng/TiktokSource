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

/* renamed from: X.08dE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2202108dE {
    @JvmStatic
    public static InterfaceC23475091q LIZ(final FragmentActivity fragmentActivity, final String str) {
        if (str == null) {
            str = "";
        }
        if (fragmentActivity != null) {
            ViewModelProvider viewModelProviderLIZJ = C1669240tQl.LIZJ(fragmentActivity, fragmentActivity, new ViewModelProvider.Factory(fragmentActivity, str) { // from class: X.09CZ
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
                    return new C23480091v(this.a);
                }

                {
                    Intrinsics.checkNotNullParameter(fragmentActivity, "lifecycleOwner");
                    this.a = fragmentActivity;
                }
            });
            StringBuilder sb = StringBuilderCache.get();
            sb.append("long_video_feed_view_model_");
            sb.append(fragmentActivity);
            sb.append(str);
            return (InterfaceC23475091q) viewModelProviderLIZJ.get(StringBuilderCache.release(sb), C23480091v.class);
        }
        return null;
    }
}
