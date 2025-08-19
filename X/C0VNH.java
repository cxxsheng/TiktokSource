package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VNH, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VNH {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VNH)) {
            return false;
        }
        C0VNH c0vnh = (C0VNH) obj;
        return this.LIZ == c0vnh.LIZ && Intrinsics.areEqual(this.LIZIZ, c0vnh.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppItem(appIcon=");
        sb.append(this.LIZ);
        sb.append(", appName=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0VNH(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
