package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d8T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042860d8T extends AbstractC1042870d8U {
    public RecyclerView.ViewHolder LIZIZ;

    public C1042860d8T() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1042860d8T) && Intrinsics.areEqual(this.LIZIZ, ((C1042860d8T) obj).LIZIZ);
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
        sb.append("OnBindFooterViewHolderEvent(holder=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1042860d8T(int i) {
        this.LIZIZ = null;
    }
}
