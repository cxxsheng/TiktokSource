package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318860CVd {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C318860CVd) && Intrinsics.areEqual(this.LIZ, ((C318860CVd) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeReqParams(delNoticeId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318860CVd() {
        this(null);
    }

    public C318860CVd(String str) {
        this.LIZ = str;
    }
}
