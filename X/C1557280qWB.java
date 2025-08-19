package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0qWB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557280qWB {
    public final String LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public boolean LJFF;
    public String LJI;

    public C1557280qWB() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckUrlResponse{risk=");
        sb.append(this.LIZJ);
        sb.append(", needShowPage=");
        sb.append(this.LIZLLL);
        sb.append(", duration=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1557280qWB(String str) {
        this.LIZ = str;
    }
}
