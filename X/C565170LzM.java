package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0LzM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565170LzM {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WatchLaterChangedEvent(aid=");
        sb.append(this.LIZ);
        sb.append(", isRefreshData=");
        sb.append(this.LIZIZ);
        sb.append(", isAdd=");
        sb.append(this.LIZJ);
        sb.append(", isUpdateUI=");
        sb.append(this.LIZLLL);
        sb.append(", isClear=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C565170LzM(int i, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C565170LzM(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, int i2) {
        int i3 = i;
        boolean z6 = z4;
        boolean z7 = z3;
        boolean z8 = z2;
        boolean z9 = z;
        this((i2 & 64) != 0 ? -1 : i3, (i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? false : z9, (i2 & 4) != 0 ? false : z8, (i2 & 8) != 0 ? false : z7, (i2 & 16) != 0 ? false : z6, (i2 & 32) == 0 ? z5 : false);
    }
}
