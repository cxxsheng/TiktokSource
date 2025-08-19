package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707580uQb {
    public final Message LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public /* synthetic */ C1707580uQb() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1707580uQb)) {
            return false;
        }
        C1707580uQb c1707580uQb = (C1707580uQb) obj;
        return Intrinsics.areEqual(this.LIZ, c1707580uQb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1707580uQb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1707580uQb.LIZJ);
    }

    public final int hashCode() {
        Message message = this.LIZ;
        int iHashCode = (((message == null ? 0 : message.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickMessageEvent(message=");
        sb.append(this.LIZ);
        sb.append(", source=");
        sb.append(this.LIZIZ);
        sb.append(", customType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1707580uQb(Message message, String source, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = message;
        this.LIZIZ = source;
        this.LIZJ = str;
    }
}
