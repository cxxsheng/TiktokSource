package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.picker.ChangeType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MQ6, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MQ6 {
    public final C1842120xvb LIZ;
    public final String LIZIZ;
    public final ChangeType LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MQ6)) {
            return false;
        }
        C0MQ6 c0mq6 = (C0MQ6) obj;
        return Intrinsics.areEqual(this.LIZ, c0mq6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0mq6.LIZIZ) && this.LIZJ == c0mq6.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        ChangeType changeType = this.LIZJ;
        return iHashCode + (changeType == null ? 0 : changeType.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIModelChangeState(data=");
        sb.append(this.LIZ);
        sb.append(", from=");
        sb.append(this.LIZIZ);
        sb.append(", changeType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0MQ6(C1842120xvb data, String from, ChangeType changeType) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = data;
        this.LIZIZ = from;
        this.LIZJ = changeType;
    }
}
