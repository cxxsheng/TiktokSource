package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08cR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2197208cR {
    public final String LIZ = "";
    public final String LIZIZ = "";
    public final View.OnClickListener LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2197208cR)) {
            return false;
        }
        C2197208cR c2197208cR = (C2197208cR) obj;
        return Intrinsics.areEqual(this.LIZ, c2197208cR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2197208cR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2197208cR.LIZJ);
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
}
