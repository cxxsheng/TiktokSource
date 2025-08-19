package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0duT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072620duT {
    @JvmStatic
    public static IPinchViewModel LIZ(FragmentActivity fragmentActivity, final String str) {
        if (str == null) {
            str = "";
        }
        if (fragmentActivity != null) {
            ViewModelProvider viewModelProviderLIZJ = C1669240tQl.LIZJ(fragmentActivity, fragmentActivity, new ViewModelProvider.Factory(str) { // from class: X.0BMH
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
                    return new C1658410t9I();
                }
            });
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pinch_view_model_");
            sb.append(fragmentActivity);
            sb.append(str);
            return (IPinchViewModel) viewModelProviderLIZJ.get(StringBuilderCache.release(sb), C1658410t9I.class);
        }
        return null;
    }
}
