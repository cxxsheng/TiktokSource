package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0R4X, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R4X extends C0R4V {
    public static final C0R4X LIZ = new C0R4X();
    public static String LIZIZ = "AUTO_STOP";

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof C0R4X);
    }

    public final int hashCode() {
        return 494408276;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoStop { autoStopType = ");
        sb.append(LIZIZ);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }
}
