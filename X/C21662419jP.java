package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.19jP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21662419jP {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public int LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{dataSize=");
        sb.append(this.LIZ);
        sb.append(", compressSize=");
        sb.append(this.LIZIZ);
        sb.append(", encodeType=");
        sb.append(this.LIZJ);
        sb.append(", compressTime=");
        sb.append(this.LIZLLL);
        sb.append(", result=");
        sb.append(this.LJ);
        sb.append(", token=");
        sb.append(0);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
