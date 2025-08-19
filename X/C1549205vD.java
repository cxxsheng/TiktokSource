package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05vD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1549205vD {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1549205vD) && Intrinsics.areEqual(this.LIZ, ((C1549205vD) obj).LIZ);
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
        sb.append("AdjustPublicScreenFontScaleEvent(source=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1549205vD() {
        this(null);
    }

    public C1549205vD(String str) {
        this.LIZ = str;
    }
}
