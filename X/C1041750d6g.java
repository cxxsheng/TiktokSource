package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041750d6g extends AbstractC1042870d8U {
    public RecyclerView.ViewHolder LIZIZ;

    public C1041750d6g() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1041750d6g) && Intrinsics.areEqual(this.LIZIZ, ((C1041750d6g) obj).LIZIZ);
    }

    public final int hashCode() {
        RecyclerView.ViewHolder viewHolder = this.LIZIZ;
        if (viewHolder == null) {
            return 0;
        }
        return viewHolder.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnViewDetachedFromWindowEvent(holder=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1041750d6g(int i) {
        this.LIZIZ = null;
    }
}
