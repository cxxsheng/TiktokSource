package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b2J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962160b2J {
    public final String LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962160b2J)) {
            return false;
        }
        C962160b2J c962160b2J = (C962160b2J) obj;
        return Intrinsics.areEqual(this.LIZ, c962160b2J.LIZ) && this.LIZIZ == c962160b2J.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarkFriendStatusModelStub(uid=");
        sb.append(this.LIZ);
        sb.append(", labelStatus=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C962160b2J(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
