package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v9T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735400v9T {
    public final String LIZ;
    public boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1735400v9T)) {
            return false;
        }
        C1735400v9T c1735400v9T = (C1735400v9T) obj;
        return Intrinsics.areEqual(this.LIZ, c1735400v9T.LIZ) && this.LIZIZ == c1735400v9T.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeDuplicateEntry(searchKey=");
        sb.append(this.LIZ);
        sb.append(", hasMobBindFinish=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1735400v9T(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
