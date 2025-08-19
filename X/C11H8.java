package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11H8, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11H8 {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11H8) && Intrinsics.areEqual(this.LIZ, ((C11H8) obj).LIZ);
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
        sb.append("LogDownloadMiniLunaParams(dspType=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C11H8() {
        this(null);
    }

    public C11H8(String str) {
        this.LIZ = str;
    }
}
