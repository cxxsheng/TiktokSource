package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706770uPI {
    public final String LIZ;
    public final Message LIZIZ;
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1706770uPI)) {
            return false;
        }
        C1706770uPI c1706770uPI = (C1706770uPI) obj;
        return Intrinsics.areEqual(this.LIZ, c1706770uPI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1706770uPI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1706770uPI.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatLogEvent(eventName=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(", logMap=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1706770uPI(Message message, String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = eventName;
        this.LIZIZ = message;
        this.LIZJ = map;
    }
}
