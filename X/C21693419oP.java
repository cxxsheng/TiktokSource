package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.19oP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21693419oP {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public int LIZLLL = -1;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key:");
        sb.append(this.LIZ);
        sb.append(" Type:");
        sb.append(this.LIZIZ);
        sb.append(" Size:");
        sb.append(this.LIZJ);
        sb.append(" tailOffset:");
        sb.append(this.LIZLLL);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(super.toString());
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }

    public C21693419oP(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
