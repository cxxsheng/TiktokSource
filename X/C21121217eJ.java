package X;

import com.bytedance.android.scope.DependencyResolutionError;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17eJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21121217eJ {
    public static DependencyResolutionError LIZ(Class objType, Throwable cause) {
        Intrinsics.checkNotNullParameter(objType, "objType");
        Intrinsics.checkNotNullParameter(cause, "cause");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Failed to instantiate service '");
        sb.append(objType);
        sb.append("': ");
        sb.append(cause);
        return new DependencyResolutionError(StringBuilderCache.release(sb), cause);
    }
}
