package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Ffk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2316851Ffk {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskStatus([preload: ");
        sb.append(this.LIZ);
        sb.append("][download: ");
        sb.append(this.LIZIZ);
        sb.append("][io: ");
        sb.append(this.LIZJ);
        sb.append("])");
        return StringBuilderCache.release(sb);
    }
}
