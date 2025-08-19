package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06u2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1796706u2 extends ViewModelProvider.NewInstanceFactory {
    public static final C1796706u2 a = new C1796706u2();
    public static final Map<String, WeakReference<Object>> b = new LinkedHashMap();

    public final <T extends ViewModel> T LIZ(Class<T> modelClass) {
        Object objCreate;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Map<String, WeakReference<Object>> map = b;
        Reference reference = (Reference) ((LinkedHashMap) map).get(modelClass.getCanonicalName());
        if (reference == null || (objCreate = reference.get()) == null) {
            objCreate = super.create(modelClass);
            String canonicalName = modelClass.getCanonicalName();
            if (canonicalName == null) {
                canonicalName = "";
            }
            Intrinsics.checkNotNull(objCreate, "null cannot be cast to non-null type kotlin.Any");
            map.put(canonicalName, new WeakReference<>(objCreate));
        }
        Intrinsics.checkNotNull(objCreate, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.friends.factory.SharedViewModelFactory.get");
        return (T) objCreate;
    }

    @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        Object objCreate;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Map<String, WeakReference<Object>> map = b;
        Reference reference = (Reference) ((LinkedHashMap) map).get(modelClass.getCanonicalName());
        if (reference == null || (objCreate = reference.get()) == null) {
            objCreate = super.create(modelClass);
            String canonicalName = modelClass.getCanonicalName();
            if (canonicalName == null) {
                canonicalName = "";
            }
            Intrinsics.checkNotNull(objCreate, "null cannot be cast to non-null type kotlin.Any");
            map.put(canonicalName, new WeakReference<>(objCreate));
        }
        Intrinsics.checkNotNull(objCreate, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.friends.factory.SharedViewModelFactory.create");
        return (T) objCreate;
    }
}
