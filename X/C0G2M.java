package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G2M, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G2M implements C039G {
    public final RecyclerView.ViewHolder LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0G2M) && Intrinsics.areEqual(this.LIZ, ((C0G2M) obj).LIZ);
    }

    public final int hashCode() {
        RecyclerView.ViewHolder viewHolder = this.LIZ;
        if (viewHolder == null) {
            return 0;
        }
        return viewHolder.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnViewAttachedToWindowPayload(holder=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0G2M(RecyclerView.ViewHolder viewHolder) {
        this.LIZ = viewHolder;
    }
}
