package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FvZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409940FvZ {
    public final String LIZ;
    public final float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409940FvZ)) {
            return false;
        }
        C409940FvZ c409940FvZ = (C409940FvZ) obj;
        return Intrinsics.areEqual(this.LIZ, c409940FvZ.LIZ) && Float.compare(this.LIZIZ, c409940FvZ.LIZIZ) == 0;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + Float.floatToIntBits(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PercentItem(uid=");
        sb.append(this.LIZ);
        sb.append(", percent=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C409940FvZ(String str, float f) {
        this.LIZ = str;
        this.LIZIZ = f;
    }
}
