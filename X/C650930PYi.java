package X;

import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PYi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650930PYi {
    public static <T extends AbsKWidgetViewModel> T LIZ(C0PX8<T> c0px8) {
        Type genericSuperclass = c0px8.getClass().getGenericSuperclass();
        if (genericSuperclass != null && (genericSuperclass instanceof ParameterizedType)) {
            Type type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
            ViewModelProvider viewModelProvider = new ViewModelProvider(c0px8, c0px8.getViewModelFactory());
            Intrinsics.checkNotNull(type, "null cannot be cast to non-null type java.lang.Class<T of com.bytedance.android.livesdk.ktvimpl.base.frame.IKWidget>");
            return (T) viewModelProvider.get((Class) type);
        }
        return null;
    }
}
