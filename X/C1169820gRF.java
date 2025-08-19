package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gRF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169820gRF {
    public static final String LIZ(InterfaceCallableC1169830gRG<?> interfaceCallableC1169830gRG) {
        Intrinsics.checkNotNullParameter(interfaceCallableC1169830gRG, "<this>");
        String canonicalName = interfaceCallableC1169830gRG.getClass().getCanonicalName();
        if (canonicalName != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TaskStore.DefaultKey:");
            sb.append(canonicalName);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(interfaceCallableC1169830gRG.getClass());
        sb2.append(" is local and anonymous classes and can not be Tasks.");
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }
}
