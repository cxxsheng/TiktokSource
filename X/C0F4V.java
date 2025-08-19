package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F4V, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F4V<T> {
    public final C0F5S LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        C0F5S c0f5s = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkippableUpdater(composer=");
        sb.append(c0f5s);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0F4V(C0F5S c0f5s) {
        this.LIZ = c0f5s;
    }

    public final boolean equals(Object obj) {
        C0F5S c0f5s = this.LIZ;
        if (!(obj instanceof C0F4V) || !Intrinsics.areEqual(c0f5s, ((C0F4V) obj).LIZ)) {
            return false;
        }
        return true;
    }
}
