package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Brf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222321Brf extends AbstractC2222631BsA {
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2222321Brf) && this.LIZIZ == ((C2222321Brf) obj).LIZIZ;
    }

    public final int hashCode() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC2222631BsA
    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IndexOfContent.Specify(index=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2222321Brf(int i) {
        super(i);
        this.LIZIZ = i;
    }
}
