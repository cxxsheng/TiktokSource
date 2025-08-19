package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XZ0, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XZ0 {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XZ0)) {
            return false;
        }
        C0XZ0 c0xz0 = (C0XZ0) obj;
        return Intrinsics.areEqual(this.LIZ, c0xz0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xz0.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiReplaceScene(preScene=");
        sb.append(this.LIZ);
        sb.append(", currentScene=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0XZ0(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
