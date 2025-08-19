package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d55, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040760d55 extends AbstractC1042870d8U {
    public RecyclerView.ViewHolder LIZIZ;
    public int LIZJ;
    public List<?> LIZLLL;

    public C1040760d55() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1040760d55)) {
            return false;
        }
        C1040760d55 c1040760d55 = (C1040760d55) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1040760d55.LIZIZ) && this.LIZJ == c1040760d55.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1040760d55.LIZLLL);
    }

    public final int hashCode() {
        RecyclerView.ViewHolder viewHolder = this.LIZIZ;
        int iHashCode = (((viewHolder == null ? 0 : viewHolder.hashCode()) * 31) + this.LIZJ) * 31;
        List<?> list = this.LIZLLL;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnBindViewHolderPayloadsEvent(holder=");
        sb.append(this.LIZIZ);
        sb.append(", position=");
        sb.append(this.LIZJ);
        sb.append(", payloads=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1040760d55(Object obj) {
        this.LIZIZ = null;
        this.LIZJ = 0;
        this.LIZLLL = null;
    }
}
