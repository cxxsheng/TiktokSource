package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d8R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042840d8R extends AbstractC1042870d8U {
    public RecyclerView LIZIZ;

    public C1042840d8R() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1042840d8R) && Intrinsics.areEqual(this.LIZIZ, ((C1042840d8R) obj).LIZIZ);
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
        sb.append("OnAttachedToRecyclerViewEvent(recyclerView=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1042840d8R(int i) {
        this.LIZIZ = null;
    }
}
