package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.19o0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21690919o0 {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public C21690919o0() {
    }

    public C21690919o0(int i) {
        this.LIZ = i;
    }

    public C21690919o0(Object obj) {
        this.LIZIZ = 1;
        this.LIZJ = "security init error";
        this.LIZ = 1;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("result = ");
        sb.append(this.LIZ);
        sb.append(", errCode = ");
        sb.append(this.LIZIZ);
        sb.append(", errMsg = ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }
}
