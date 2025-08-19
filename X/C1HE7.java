package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HE7, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HE7 implements Cloneable {
    public float a;
    public float b;
    public float c;
    public float d;

    public final Object clone() {
        return super.clone();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[left:");
        sb.append(this.a);
        sb.append(" top:");
        sb.append(this.b);
        sb.append(" width:");
        sb.append(this.c);
        sb.append(" height:");
        sb.append(this.d);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }
}
