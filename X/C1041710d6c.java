package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041710d6c extends AbstractC1042870d8U {
    public RecyclerView.ViewHolder LIZIZ;
    public int LIZJ;

    public C1041710d6c() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1041710d6c)) {
            return false;
        }
        C1041710d6c c1041710d6c = (C1041710d6c) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1041710d6c.LIZIZ) && this.LIZJ == c1041710d6c.LIZJ;
    }

    public final int hashCode() {
        RecyclerView.ViewHolder viewHolder = this.LIZIZ;
        return ((viewHolder == null ? 0 : viewHolder.hashCode()) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnBindViewHolderEvent(holder=");
        sb.append(this.LIZIZ);
        sb.append(", position=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1041710d6c(int i) {
        this.LIZIZ = null;
        this.LIZJ = 0;
    }
}
