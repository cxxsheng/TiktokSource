package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962400b2h {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C962400b2h) && Intrinsics.areEqual(this.LIZ, ((C962400b2h) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplaceInputContext(inputTabId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C962400b2h(String str) {
        this.LIZ = str;
    }
}
