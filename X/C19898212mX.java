package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12mX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19898212mX {
    public final String LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19898212mX)) {
            return false;
        }
        C19898212mX c19898212mX = (C19898212mX) obj;
        return Intrinsics.areEqual(this.LIZ, c19898212mX.LIZ) && this.LIZIZ == c19898212mX.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreSelectData(selectedId=");
        sb.append(this.LIZ);
        sb.append(", autoScrolled=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19898212mX(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
