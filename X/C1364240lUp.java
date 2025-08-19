package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1364240lUp {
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

    public C1364240lUp(RecyclerView.ViewHolder oldHolder, RecyclerView.ViewHolder newHolder, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(oldHolder, "oldHolder");
        Intrinsics.checkNotNullParameter(newHolder, "newHolder");
        this.LIZ = oldHolder;
        this.LIZIZ = newHolder;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
    }
}
