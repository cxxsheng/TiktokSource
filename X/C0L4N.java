package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L4N, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L4N {
    public final String LIZ;
    public final String LIZIZ;
    public final View.OnClickListener LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0L4N)) {
            return false;
        }
        C0L4N c0l4n = (C0L4N) obj;
        return Intrinsics.areEqual(this.LIZ, c0l4n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0l4n.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0l4n.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        View.OnClickListener onClickListener = this.LIZJ;
        return iHashCode + (onClickListener == null ? 0 : onClickListener.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TiTleBarActionsInfo(eventId=");
        sb.append(this.LIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZIZ);
        sb.append(", clickListener=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0L4N() {
        this("", "", null);
    }

    public C0L4N(String eventId, String iconUrl, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        this.LIZ = eventId;
        this.LIZIZ = iconUrl;
        this.LIZJ = onClickListener;
    }
}
