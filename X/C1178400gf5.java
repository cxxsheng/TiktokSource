package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0gf5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178400gf5 {
    public static final WeakHashMap<FragmentActivity, C1172630gVm> LIZ = new WeakHashMap<>();

    public static C1172620gVl LIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        WeakHashMap<FragmentActivity, C1172630gVm> weakHashMap = LIZ;
        final C1172630gVm c1172630gVm = weakHashMap.get(fragmentActivity);
        if (c1172630gVm == null) {
            c1172630gVm = new C1172630gVm();
            weakHashMap.put(fragmentActivity, c1172630gVm);
        }
        ViewModel viewModel = ViewModelProviders.of(fragmentActivity, new ViewModelProvider.Factory(c1172630gVm) { // from class: X.0ggo
            public final C1172630gVm a;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            {
                Intrinsics.checkNotNullParameter(c1172630gVm, "repository");
                this.a = c1172630gVm;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (modelClass.isAssignableFrom(C1172620gVl.class)) {
                    return new C1172620gVl(this.a);
                }
                throw new IllegalArgumentException("Unknown ViewModel class");
            }
        }).get((Class<ViewModel>) C1172620gVl.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getOriginSearchResultParamProvider] activity: ");
        sb.append(fragmentActivity);
        sb.append(" \n repository: ");
        sb.append(c1172630gVm);
        sb.append(" \n provider: ");
        sb.append(viewModel);
        C1181130gjU.LIZ("SearchResultParamService", StringBuilderCache.release(sb));
        return (C1172620gVl) ViewModelProviders.of(fragmentActivity, new ViewModelProvider.Factory(c1172630gVm) { // from class: X.0ggo
            public final C1172630gVm a;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            {
                Intrinsics.checkNotNullParameter(c1172630gVm, "repository");
                this.a = c1172630gVm;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (modelClass.isAssignableFrom(C1172620gVl.class)) {
                    return new C1172620gVl(this.a);
                }
                throw new IllegalArgumentException("Unknown ViewModel class");
            }
        }).get(C1172620gVl.class);
    }

    public static C1172670gVq LIZIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        WeakHashMap<FragmentActivity, C1172630gVm> weakHashMap = LIZ;
        C1172630gVm c1172630gVm = weakHashMap.get(fragmentActivity);
        if (c1172630gVm == null) {
            c1172630gVm = new C1172630gVm();
            weakHashMap.put(fragmentActivity, c1172630gVm);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getSearchResultParamManager] repository: ");
        sb.append(c1172630gVm);
        C1181130gjU.LIZ("SearchResultParamService", StringBuilderCache.release(sb));
        C1172670gVq listener = (C1172670gVq) ViewModelProviders.of(fragmentActivity, new C1179480ggp(c1172630gVm)).get(C1172670gVq.class);
        C1172620gVl c1172620gVlLIZ = LIZ(fragmentActivity);
        c1172620gVlLIZ.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        c1172620gVlLIZ.c.add(listener);
        return listener;
    }
}
