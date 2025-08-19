package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318850CVc {
    public final String LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlAnnotation(url=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318850CVc(String str) {
        this.LIZ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C318850CVc) && Intrinsics.areEqual(this.LIZ, ((C318850CVc) obj).LIZ)) {
            return true;
        }
        return false;
    }
}
