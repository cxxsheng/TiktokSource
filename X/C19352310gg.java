package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10gg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19352310gg {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19352310gg)) {
            return false;
        }
        C19352310gg c19352310gg = (C19352310gg) obj;
        return this.LIZ == c19352310gg.LIZ && Intrinsics.areEqual(this.LIZIZ, c19352310gg.LIZIZ) && this.LIZJ == c19352310gg.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteContactPermissionCardAnsScrollNextFeedEvent(type=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", needCheckPageState=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C19352310gg(int i, String str, int i2) {
        boolean z;
        str = (i2 & 2) != 0 ? null : str;
        if ((i2 & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(i, str, z);
    }

    public C19352310gg(int i, String str, boolean z) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = z;
    }
}
