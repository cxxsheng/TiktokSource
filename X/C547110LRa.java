package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.panda.basic.alog.data.TriggerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547110LRa {
    public final TriggerType LIZ;
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C547110LRa)) {
            return false;
        }
        C547110LRa c547110LRa = (C547110LRa) obj;
        return this.LIZ == c547110LRa.LIZ && Intrinsics.areEqual(this.LIZIZ, c547110LRa.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Object obj = this.LIZIZ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Trigger(type=");
        sb.append(this.LIZ);
        sb.append(", payload=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C547110LRa(TriggerType type, Object obj) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = obj;
    }
}
