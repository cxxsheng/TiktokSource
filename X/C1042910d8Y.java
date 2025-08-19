package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d8Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042910d8Y extends AbstractC1042870d8U {
    public ViewGroup LIZIZ;
    public final RecyclerView.ViewHolder LIZJ;

    public C1042910d8Y() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1042910d8Y)) {
            return false;
        }
        C1042910d8Y c1042910d8Y = (C1042910d8Y) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1042910d8Y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1042910d8Y.LIZJ);
    }

    public final int hashCode() {
        ViewGroup viewGroup = this.LIZIZ;
        int iHashCode = (viewGroup == null ? 0 : viewGroup.hashCode()) * 31;
        RecyclerView.ViewHolder viewHolder = this.LIZJ;
        return iHashCode + (viewHolder != null ? viewHolder.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnCreateFooterViewHolderEvent(parent=");
        sb.append(this.LIZIZ);
        sb.append(", resHolder=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1042910d8Y(int i) {
        this.LIZIZ = null;
        this.LIZJ = null;
    }
}
