package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0D68, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D68 implements ViewModelProvider.Factory {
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
        if (modelClass.isAssignableFrom(C0D67.class)) {
            return new AbstractC362390E2o() { // from class: X.0D67
                {
                    new QLiveData();
                    new QLiveData();
                    new QLiveData();
                    new QLiveData();
                    new QLiveData();
                }
            };
        }
        if (modelClass.isAssignableFrom(C0D27.class)) {
            return new C0D27();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unknown ViewModel class: ");
        sb.append(modelClass.getName());
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
