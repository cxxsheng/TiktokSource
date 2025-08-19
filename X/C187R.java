package X;

import android.app.Application;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.187R, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C187R {
    public static final List<Class<?>> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{Application.class, SavedStateHandle.class});
    public static final List<Class<?>> LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(SavedStateHandle.class);

    public static final <T> Constructor<T> LIZ(Class<T> modelClass, List<? extends Class<?>> signature) throws SecurityException {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(signature, "signature");
        Object[] constructors = modelClass.getConstructors();
        Intrinsics.checkNotNullExpressionValue(constructors, "modelClass.constructors");
        for (Object obj : constructors) {
            Constructor<T> constructor = (Constructor<T>) obj;
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            Intrinsics.checkNotNullExpressionValue(parameterTypes, "constructor.parameterTypes");
            List list = ArraysKt___ArraysKt.toList(parameterTypes);
            if (Intrinsics.areEqual(signature, list)) {
                Intrinsics.checkNotNull(constructor, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor>");
                return constructor;
            }
            if (signature.size() == list.size() && list.containsAll(signature)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Class ");
                sb.append(modelClass.getSimpleName());
                sb.append(" must have parameters in the proper order: ");
                sb.append(signature);
                throw new UnsupportedOperationException(StringBuilderCache.release(sb));
            }
        }
        return null;
    }

    public static final <T extends ViewModel> T LIZIZ(Class<T> modelClass, Constructor<T> constructor, Object... params) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            return constructor.newInstance(Arrays.copyOf(params, params.length));
        } catch (IllegalAccessException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to access ");
            sb.append(modelClass);
            throw new RuntimeException(StringBuilderCache.release(sb), e);
        } catch (InstantiationException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("A ");
            sb2.append(modelClass);
            sb2.append(" cannot be instantiated.");
            throw new RuntimeException(StringBuilderCache.release(sb2), e2);
        } catch (InvocationTargetException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("An exception happened in constructor of ");
            sb3.append(modelClass);
            throw new RuntimeException(StringBuilderCache.release(sb3), e3.getCause());
        }
    }
}
