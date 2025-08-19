package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FIh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391960FIh extends C0FJH {
    public final String LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerbatimTtsAnnotation(verbatim=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C391960FIh(String str) {
        this.LIZ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C391960FIh) && Intrinsics.areEqual(this.LIZ, ((C391960FIh) obj).LIZ)) {
            return true;
        }
        return false;
    }
}
