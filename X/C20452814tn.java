package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14tn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20452814tn {
    public final Set<Message> LIZ;
    public Long LIZIZ;

    public C20452814tn() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20452814tn)) {
            return false;
        }
        C20452814tn c20452814tn = (C20452814tn) obj;
        return Intrinsics.areEqual(this.LIZ, c20452814tn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20452814tn.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectMessageQueue(messages=");
        sb.append(this.LIZ);
        sb.append(", queueTimeLong=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20452814tn(Object obj) {
        this.LIZ = new CopyOnWriteArraySet();
        this.LIZIZ = 0L;
    }
}
