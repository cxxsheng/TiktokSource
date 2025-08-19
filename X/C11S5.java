package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11S5, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11S5 {
    public final C19545211Sd LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11S5)) {
            return false;
        }
        C11S5 c11s5 = (C11S5) obj;
        return Intrinsics.areEqual(this.LIZ, c11s5.LIZ) && this.LIZIZ == c11s5.LIZIZ;
    }

    public final int hashCode() {
        C19545211Sd c19545211Sd = this.LIZ;
        return ((c19545211Sd == null ? 0 : c19545211Sd.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionEvent(downloadInfo=");
        sb.append(this.LIZ);
        sb.append(", isClick=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C11S5(C19545211Sd c19545211Sd, boolean z) {
        this.LIZ = c19545211Sd;
        this.LIZIZ = z;
    }
}
