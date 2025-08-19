package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.ItemChangeType;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.PayloadType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MQL, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MQL {
    public final ItemChangeType LIZ;
    public final int LIZIZ;
    public final List<PayloadType> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MQL)) {
            return false;
        }
        C0MQL c0mql = (C0MQL) obj;
        return this.LIZ == c0mql.LIZ && this.LIZIZ == c0mql.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0mql.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        List<PayloadType> list = this.LIZJ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemChangeState(type=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", payloads=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0MQL() {
        this(ItemChangeType.NOTIFY, 0, null);
    }

    public C0MQL(ItemChangeType type, int i, List<PayloadType> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = i;
        this.LIZJ = list;
    }
}
