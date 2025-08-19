package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.1AwZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199881AwZ {
    public static final <T> T LIZ(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        T t2 = (T) ServiceManagerExt.getOrNull(kClass);
        if (t2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get ");
            sb.append(kClass.getQualifiedName());
            sb.append(" failed");
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        return t2;
    }
}
