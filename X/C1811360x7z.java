package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1811360x7z {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1811360x7z) && Intrinsics.areEqual(this.LIZ, ((C1811360x7z) obj).LIZ);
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
        sb.append("XrInputParams(hintStr=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1811360x7z(String str) {
        this.LIZ = str;
    }
}
