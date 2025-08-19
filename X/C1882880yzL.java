package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.0yzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882880yzL {
    public Long LIZ;
    public Long LIZIZ;
    public Long LIZJ;
    public Long LIZLLL;
    public Long LJ;
    public Long LJFF;
    public Long LJI;

    public C1882880yzL() {
        this(0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            initDuration: ");
        sb.append(this.LIZ);
        sb.append("\n            createDuration: ");
        sb.append(this.LIZIZ);
        sb.append("\n            startDuration: ");
        sb.append(this.LIZJ);
        sb.append("\n            resumeDuration: ");
        sb.append(this.LIZLLL);
        sb.append("\n            pauseDuration: ");
        sb.append(this.LJ);
        sb.append("\n            stopDuration: ");
        sb.append(this.LJFF);
        sb.append("\n            destroyDuration: ");
        sb.append(this.LJI);
        sb.append("\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }

    public C1882880yzL(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }
}
