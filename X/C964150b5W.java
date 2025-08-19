package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964150b5W {
    public final String LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964150b5W)) {
            return false;
        }
        C964150b5W c964150b5W = (C964150b5W) obj;
        return Intrinsics.areEqual(this.LIZ, c964150b5W.LIZ) && this.LIZIZ == c964150b5W.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarkFriendStatusModel(uid=");
        sb.append(this.LIZ);
        sb.append(", labelStatus=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C964150b5W(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
