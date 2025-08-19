package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0CCP, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CCP extends C0CCV {
    public final int LIZIZ;
    public final int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrientationChange(scene=");
        sb.append(this.LIZIZ);
        sb.append(",uiLayout=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CCP(int i, int i2) {
        super("OrientationChange");
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
