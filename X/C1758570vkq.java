package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vkq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758570vkq {
    public final String LIZ;
    public final boolean LIZIZ;

    public C1758570vkq() {
        this(null, false, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1758570vkq)) {
            return false;
        }
        C1758570vkq c1758570vkq = (C1758570vkq) obj;
        return Intrinsics.areEqual(this.LIZ, c1758570vkq.LIZ) && this.LIZIZ == c1758570vkq.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrClockLocalMsg(debugInfo=");
        sb.append(this.LIZ);
        sb.append(", clockHandDone=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1758570vkq(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }

    public /* synthetic */ C1758570vkq(String str, boolean z, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z);
    }
}
