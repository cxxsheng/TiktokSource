package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1G21, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G21 {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public String LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TelecomTokenResponse{resMsg='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", msg='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", resCode=");
        sb.append(this.LIZJ);
        sb.append(", data='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", state='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
