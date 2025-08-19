package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0xbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1829460xbB {
    public RecyclerView.ViewHolder LIZ;
    public RecyclerView.ViewHolder LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChangeInfo{oldHolder=");
        sb.append(this.LIZ);
        sb.append(", newHolder=");
        sb.append(this.LIZIZ);
        sb.append(", fromX=");
        sb.append(this.LIZJ);
        sb.append(", fromY=");
        sb.append(this.LIZLLL);
        sb.append(", toX=");
        sb.append(this.LJ);
        sb.append(", toY=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1829460xbB(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        this.LIZ = viewHolder;
        this.LIZIZ = viewHolder2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
    }
}
