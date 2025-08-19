package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0CCI, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CCI extends C0CCV {
    public final int LIZIZ;
    public final int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Init(scene=");
        sb.append(this.LIZIZ);
        sb.append(",uiLayout=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CCI(int i, int i2) {
        super("Init");
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
