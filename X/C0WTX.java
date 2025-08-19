package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0WTX, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WTX {
    public final int LIZ;
    public final boolean LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SizeInfo{rSize=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0WTX(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
