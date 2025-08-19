package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0oPA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1476050oPA {
    public static final /* synthetic */ int LIZJ = 0;
    public String LIZ = "";
    public long LIZIZ = -1;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sid = ");
        sb.append(this.LIZ);
        sb.append(", expiredTime = ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }
}
