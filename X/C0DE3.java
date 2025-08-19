package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0DE3, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DE3 {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public final /* synthetic */ C0DE4 LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("State{nextType=");
        sb.append(this.LIZ);
        sb.append(", preType=");
        sb.append(this.LIZIZ);
        sb.append(", pos=");
        sb.append(this.LIZJ);
        sb.append(", curType=");
        sb.append(this.LIZLLL);
        sb.append(", count=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0DE3(C0DE4 c0de4) {
        this.LJFF = c0de4;
    }

    public final void LIZ(int i) {
        int itemViewType;
        this.LJ = this.LJFF.a.getItemCount();
        int itemViewType2 = -1;
        if (i > 0) {
            itemViewType = this.LJFF.a.getItemViewType(i - 1);
        } else {
            itemViewType = -1;
        }
        this.LIZIZ = itemViewType;
        this.LIZLLL = this.LJFF.a.getItemViewType(i);
        if (i < this.LJFF.a.getItemCount() - 2) {
            itemViewType2 = this.LJFF.a.getItemViewType(i + 1);
        }
        this.LIZ = itemViewType2;
        this.LIZJ = i;
    }
}
