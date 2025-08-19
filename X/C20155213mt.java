package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.13mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20155213mt {
    public static final C20155213mt LJI = new C20155213mt(0, -1, -1, -1, -1);
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public long LJFF;

    public C20155213mt() {
    }

    static {
        new C20155213mt(60, -1, -1, -1, -1);
        new C20155213mt(90, -1, -1, -1, -1);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RateValue{defaultRate=");
        sb.append(this.LIZ);
        sb.append(", feedLimitRate=");
        sb.append(this.LIZIZ);
        sb.append(", feedResume=");
        sb.append(this.LIZJ);
        sb.append(", touchRate=");
        sb.append(this.LIZLLL);
        sb.append(", touchDelay=");
        sb.append(this.LJ);
        sb.append(", flingDelay=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C20155213mt(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = -1;
    }
}
