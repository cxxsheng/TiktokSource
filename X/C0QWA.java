package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0QWA, reason: invalid class name */
/* loaded from: classes9.dex */
public abstract class C0QWA {
    public int LIZ = -1;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(" materialIndex=");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }
}
