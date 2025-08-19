package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vlJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758860vlJ {
    public final int LIZ;
    public final Exception LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1758860vlJ)) {
            return false;
        }
        C1758860vlJ c1758860vlJ = (C1758860vlJ) obj;
        return this.LIZ == c1758860vlJ.LIZ && Intrinsics.areEqual(this.LIZIZ, c1758860vlJ.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Exception exc = this.LIZIZ;
        return i + (exc == null ? 0 : exc.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditProfileErrorEvent(type=");
        sb.append(this.LIZ);
        sb.append(", e=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1758860vlJ(int i, Exception exc) {
        this.LIZ = i;
        this.LIZIZ = exc;
    }
}
