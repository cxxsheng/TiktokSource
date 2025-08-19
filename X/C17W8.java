package X;

import com.bytedance.android.scope.DependencyResolutionError;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17W8, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17W8 {
    @JvmStatic
    public static final Object LIZIZ(C17W9 context, Class type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        return context.LIZJ(type);
    }

    @JvmStatic
    public static final C1277710jFG LIZ(C17W9 context, Class type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        ArrayList arrayList = new ArrayList();
        context.LIZIZ(type, arrayList);
        return new C1277710jFG(arrayList);
    }

    @JvmStatic
    public static final <T> T LIZJ(C17W9 context, Class<T> type, String parameterName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        T t2 = (T) context.LIZJ(type);
        if (t2 != null) {
            return t2;
        }
        DependencyResolutionError.Companion.getClass();
        Intrinsics.checkNotNullParameter(parameterName, "parameterName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Failed to find an instance of '");
        sb.append(type);
        sb.append("' for parameter '");
        sb.append(parameterName);
        sb.append('\'');
        throw new DependencyResolutionError(StringBuilderCache.release(sb), null);
    }
}
