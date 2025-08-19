package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970260bFN {
    public final Conversation LIZ;
    public final C15NB LIZIZ;
    public final Map<String, Object> LIZJ;

    public C970260bFN() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970260bFN)) {
            return false;
        }
        C970260bFN c970260bFN = (C970260bFN) obj;
        return Intrinsics.areEqual(this.LIZ, c970260bFN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c970260bFN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c970260bFN.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, Object> map = this.LIZJ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataContext(conversation=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C970260bFN(Conversation conversation, C15NB data) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = conversation;
        this.LIZIZ = data;
        this.LIZJ = null;
    }
}
