package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0KQP, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C0KQP {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PetAISyncScene(askSource='");
        sb.append(this.LIZ);
        sb.append("', convShortId=");
        sb.append(this.LIZIZ);
        sb.append(", askTarget=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0KQP(String str, long j, int i) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
