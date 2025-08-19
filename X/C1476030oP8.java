package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0oP8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1476030oP8 {
    public static final /* synthetic */ int LJFF = 0;
    public final boolean LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL = "";
    public String LJ = "";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isLogin = ");
        sb.append(this.LIZ);
        sb.append(", \ncode = ");
        sb.append(this.LIZIZ);
        sb.append(", anonymousCod = ");
        sb.append(this.LIZJ);
        sb.append(", \ncloudCode = ");
        sb.append(this.LIZLLL);
        sb.append(", cloudACode = ");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C1476030oP8(boolean z) {
        this.LIZ = z;
    }
}
