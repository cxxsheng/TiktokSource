package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jSp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286120jSp {
    public final int LIZ;
    public int LIZIZ;
    public C1286120jSp LIZJ;
    public C1286120jSp LIZLLL;
    public String LJ;
    public long LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index:");
        sb.append(this.LIZ);
        sb.append(",\tisValid:");
        sb.append(true);
        sb.append(" source:");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C1286120jSp(int i) {
        this.LIZ = i;
    }
}
