package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11HB, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11HB {
    public final String LIZ;
    public int LIZIZ = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11HB)) {
            return false;
        }
        C11HB c11hb = (C11HB) obj;
        return Intrinsics.areEqual(this.LIZ, c11hb.LIZ) && this.LIZIZ == c11hb.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadingTask(tabId=");
        sb.append(this.LIZ);
        sb.append(", loadingVersion=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C11HB(String str) {
        this.LIZ = str;
    }
}
