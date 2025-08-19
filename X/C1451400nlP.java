package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nlP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451400nlP {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final String LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TraceEvent(step='");
        sb.append(this.LIZ);
        sb.append("', code=");
        sb.append(this.LIZIZ);
        sb.append(", msg='");
        sb.append(this.LIZJ);
        sb.append("', handler='");
        sb.append(this.LIZLLL);
        sb.append("', source='");
        sb.append(this.LJ);
        sb.append("', resumeAction=");
        sb.append(this.LJFF);
        sb.append(", screenState='");
        sb.append(this.LJI);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C1451400nlP(String step, int i, String handler, String source, String screenState) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        this.LIZ = step;
        this.LIZIZ = i;
        this.LIZJ = "";
        this.LIZLLL = handler;
        this.LJ = source;
        this.LJFF = false;
        this.LJI = screenState;
    }
}
