package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1DeT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2265101DeT {
    public int LIZIZ;
    public int LIZJ;
    public String LIZ = "";
    public String LIZLLL = "";
    public String LJ = "";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCastCoverInfo(coverUrl=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(", blurUrl=");
        sb.append(this.LIZLLL);
        sb.append(", blurDefaultColor=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
