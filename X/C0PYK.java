package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PYK, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0PYK {
    public final long LIZ;

    public final List<C652880PcR> LIZ() {
        if (this instanceof C0PYL) {
            return ((C0PYL) this).LIZIZ;
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LyricsChangeEvent(mId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0PYK(long j) {
        this.LIZ = j;
    }

    public final boolean LIZIZ(C0PYK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof C0PYL) && (this instanceof C0PYL) && event.LIZ == this.LIZ) {
            C0PYL c0pyl = (C0PYL) event;
            C0PYL c0pyl2 = (C0PYL) this;
            if (c0pyl.LIZJ == c0pyl2.LIZJ && (!c0pyl.LIZIZ.isEmpty()) && (!c0pyl2.LIZIZ.isEmpty()) && c0pyl.LIZIZ.size() == c0pyl2.LIZIZ.size()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
