package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HDu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2358471HDu implements Cloneable {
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
