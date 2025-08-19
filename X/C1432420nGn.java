package X;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432420nGn {
    public final C1432020nG9 LIZ;
    public final RecyclerView LIZIZ;
    public final TextView LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1432420nGn)) {
            return false;
        }
        C1432420nGn c1432420nGn = (C1432420nGn) obj;
        return Intrinsics.areEqual(this.LIZ, c1432420nGn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1432420nGn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1432420nGn.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        RecyclerView recyclerView = this.LIZIZ;
        int iHashCode2 = (iHashCode + (recyclerView == null ? 0 : recyclerView.hashCode())) * 31;
        TextView textView = this.LIZJ;
        return iHashCode2 + (textView != null ? textView.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStickerPageViewHolder(mRecyclerAdapter=");
        sb.append(this.LIZ);
        sb.append(", mRecyclerView=");
        sb.append(this.LIZIZ);
        sb.append(", mTextEmptyView=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1432420nGn(C1432020nG9 mRecyclerAdapter, RecyclerView recyclerView, TextView textView) {
        Intrinsics.checkNotNullParameter(mRecyclerAdapter, "mRecyclerAdapter");
        this.LIZ = mRecyclerAdapter;
        this.LIZIZ = recyclerView;
        this.LIZJ = textView;
    }
}
