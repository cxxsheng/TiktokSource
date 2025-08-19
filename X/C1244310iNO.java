package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0iNO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244310iNO {
    public final C1244320iNP LIZ = new C1244320iNP();
    public final C1244320iNP LIZIZ = new C1244320iNP();
    public final C1244320iNP LIZJ = new C1244320iNP();

    public final void LIZ() {
        this.LIZ.LIZIZ = System.currentTimeMillis();
        this.LIZIZ.LIZIZ = System.nanoTime();
        this.LIZJ.LIZIZ = SystemClock.currentThreadTimeMillis();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeAnchor(absoluteTime=");
        sb.append(this.LIZ);
        sb.append(", threadTime=");
        sb.append(this.LIZJ);
        sb.append(", nanoTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
