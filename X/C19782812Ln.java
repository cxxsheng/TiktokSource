package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Ln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19782812Ln {
    public static final Class<Object> LJ = Object.class;
    public final Class<?> LIZ;
    public final Type LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;

    public final void LIZ() {
        if (this.LIZLLL) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed to resolve type parameter at ");
        sb.append(this.LIZJ);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public C19782812Ln(Class<?> rawType, Type resolved, int i, boolean z) {
        Intrinsics.checkNotNullParameter(rawType, "rawType");
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        this.LIZ = rawType;
        this.LIZIZ = resolved;
        this.LIZJ = i;
        this.LIZLLL = z;
    }
}
