package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016990cSk {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1016990cSk)) {
            return false;
        }
        C1016990cSk c1016990cSk = (C1016990cSk) obj;
        return Intrinsics.areEqual(this.LIZ, c1016990cSk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1016990cSk.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NodeEnableInfo(fromPage=");
        sb.append(this.LIZ);
        sb.append(", toPage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1016990cSk(String str, String toPage) {
        Intrinsics.checkNotNullParameter(toPage, "toPage");
        this.LIZ = str;
        this.LIZIZ = toPage;
    }
}
