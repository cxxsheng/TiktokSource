package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0KcI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC525390KcI {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenMemoryScene(serverSource='");
        sb.append(this.LIZ);
        sb.append("', convShortId=");
        sb.append(this.LIZIZ);
        sb.append(", convId=");
        sb.append(this.LIZJ);
        sb.append(", genTopics=");
        sb.append(this.LIZLLL);
        sb.append(", genArchives=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ AbstractC525390KcI(long j, String str) {
        this("daily", j, str, true, true);
    }

    public AbstractC525390KcI(String str, long j, String str2, boolean z, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
