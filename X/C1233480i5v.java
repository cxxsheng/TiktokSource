package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233480i5v {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public C1233480i5v() {
        this(0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadStrategy(maxAgeMilliseconds=");
        sb.append(this.LIZIZ);
        sb.append(", baseUrl=");
        sb.append(this.LIZJ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return this.LIZ;
    }

    public C1233480i5v(int i) {
        this.LIZIZ = 3000;
        this.LIZJ = null;
        this.LIZ = 3000;
        this.LIZ = 3000;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1233480i5v.class, cls)) {
            return false;
        }
        if (obj != null) {
            if (this.LIZ == ((C1233480i5v) obj).LIZ) {
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.powerpreload.preload.PreloadStrategy");
    }
}
