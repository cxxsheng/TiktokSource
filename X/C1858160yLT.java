package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0yLT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858160yLT {
    public int LIZ;
    public int LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public String LJ;
    public int LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveIMError2(code=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(", check=");
        sb.append(this.LIZLLL);
        sb.append(", checkMsg=");
        sb.append(this.LJ);
        sb.append(", codeLogger=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
