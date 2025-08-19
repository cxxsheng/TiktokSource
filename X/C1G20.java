package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1G20, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G20 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MobileTokenResponse{msgId='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", systemTime='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", message='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", expandParams='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", resultCode='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", desc='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", pcId='");
        sb.append(this.LJI);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
