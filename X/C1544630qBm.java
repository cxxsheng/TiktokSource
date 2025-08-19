package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0qBm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544630qBm {
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZ = true;
    public String LIZLLL = "";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlInterceptResult: isWebUrl = ");
        sb.append(this.LIZ);
        sb.append(", shouldIntercept = ");
        sb.append(this.LIZIZ);
        sb.append(", isClickJump = ");
        sb.append(this.LIZJ);
        sb.append(", msg = ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }
}
