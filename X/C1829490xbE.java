package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0xbE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1829490xbE {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public RecyclerView.ViewHolder LJ;
    public RecyclerView.ViewHolder LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChangeInfo{oldHolder=");
        sb.append(this.LJ);
        sb.append(", newHolder=");
        sb.append(this.LJFF);
        sb.append(", fromLeft=");
        sb.append(this.LIZ);
        sb.append(", fromTop=");
        sb.append(this.LIZIZ);
        sb.append(", toLeft=");
        sb.append(this.LIZJ);
        sb.append(", toTop=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1829490xbE(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        this.LJ = viewHolder;
        this.LJFF = viewHolder2;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
