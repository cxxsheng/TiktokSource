package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;

/* renamed from: X.0HsJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458880HsJ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public long LJ;

    public final void LIZIZ(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJ;
        String str2 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(String.format(" watcher[%s]-%s cost=%s", this.LIZJ, str, Long.valueOf(jCurrentTimeMillis)));
        MiraLogger.LIZJ(str2, StringBuilderCache.release(sb));
        this.LJ = System.currentTimeMillis();
    }

    public final void LIZ(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJ;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.LIZLLL;
        String str2 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(String.format(" watcher[%s]-%s cost=%s, total=%s", this.LIZJ, str, Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis2)));
        MiraLogger.LIZJ(str2, StringBuilderCache.release(sb));
    }

    public C458880HsJ(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJ = jCurrentTimeMillis;
        this.LIZLLL = jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(String.format(" watcher[%s]-start", str3));
        MiraLogger.LIZJ(str, StringBuilderCache.release(sb));
    }
}
