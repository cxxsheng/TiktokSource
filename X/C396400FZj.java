package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0FZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396400FZj {
    public static final ViewModel LIZ(final Class viewModelClass, LifecycleOwner lifecycleOwner) {
        ViewModelProvider viewModelProviderOf;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZ9
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(viewModelClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        String canonicalName = viewModelClass.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = viewModelClass.getClass().getName();
        }
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        Intrinsics.checkNotNull(canonicalName);
        return viewModelProviderOf.get(canonicalName, viewModelClass);
    }
}
