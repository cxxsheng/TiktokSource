package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1EdM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2289891EdM implements Comparable<C2289891EdM> {
    public int a;
    public int b;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Order{order=");
        sb.append(this.b);
        sb.append(", index=");
        sb.append(this.a);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C2289891EdM c2289891EdM) {
        C2289891EdM c2289891EdM2 = c2289891EdM;
        int i = this.b;
        int i2 = c2289891EdM2.b;
        if (i != i2) {
            return i - i2;
        }
        return this.a - c2289891EdM2.a;
    }
}
