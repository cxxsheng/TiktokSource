package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X0a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845850X0a {
    public static final /* synthetic */ int LIZ = 0;

    public static ViewModel LIZ(Class modelClass) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        try {
            Object objNewInstance = modelClass.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "{\n            modelClass…).newInstance()\n        }");
            return (ViewModel) objNewInstance;
        } catch (IllegalAccessException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot create an instance of ");
            sb.append(modelClass);
            throw new RuntimeException(StringBuilderCache.release(sb), e);
        } catch (InstantiationException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Cannot create an instance of ");
            sb2.append(modelClass);
            throw new RuntimeException(StringBuilderCache.release(sb2), e2);
        } catch (NoSuchMethodException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Cannot create an instance of ");
            sb3.append(modelClass);
            throw new RuntimeException(StringBuilderCache.release(sb3), e3);
        }
    }
}
