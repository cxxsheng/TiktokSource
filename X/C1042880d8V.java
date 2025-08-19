package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d8V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042880d8V extends AbstractC1042870d8U {
    public RecyclerView LIZIZ;

    public C1042880d8V() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1042880d8V) && Intrinsics.areEqual(this.LIZIZ, ((C1042880d8V) obj).LIZIZ);
    }

    public final int hashCode() {
        RecyclerView recyclerView = this.LIZIZ;
        if (recyclerView == null) {
            return 0;
        }
        return recyclerView.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnDetachedFromRecyclerViewEvent(recyclerView=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1042880d8V(int i) {
        this.LIZIZ = null;
    }
}
