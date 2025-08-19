package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uYT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712460uYT {
    public final Message LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1712460uYT)) {
            return false;
        }
        C1712460uYT c1712460uYT = (C1712460uYT) obj;
        return Intrinsics.areEqual(this.LIZ, c1712460uYT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1712460uYT.LIZIZ) && this.LIZJ == c1712460uYT.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1712460uYT.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, String> map = this.LIZLLL;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DmReportContainer(message=");
        sb.append(this.LIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(", sendMsgResponseParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1712460uYT(Message message, String enterMethod, long j, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = message;
        this.LIZIZ = enterMethod;
        this.LIZJ = j;
        this.LIZLLL = map;
    }

    public static C1712460uYT LIZ(C1712460uYT c1712460uYT, String str, long j, Map map, int i) {
        Message message;
        Map map2 = map;
        long j2 = j;
        String enterMethod = str;
        if ((i & 1) != 0) {
            message = c1712460uYT.LIZ;
        } else {
            message = null;
        }
        if ((i & 2) != 0) {
            enterMethod = c1712460uYT.LIZIZ;
        }
        if ((i & 4) != 0) {
            j2 = c1712460uYT.LIZJ;
        }
        if ((i & 8) != 0) {
            map2 = c1712460uYT.LIZLLL;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return new C1712460uYT(message, enterMethod, j2, map2);
    }
}
