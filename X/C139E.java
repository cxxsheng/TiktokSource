package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.139E, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C139E {
    public static final /* synthetic */ int LIZLLL = 0;
    public final int LIZ;
    public C139F LIZIZ;
    public final List<C139F> LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIPredictResult{status=");
        sb.append(this.LIZ);
        sb.append(", predic=");
        sb.append(this.LIZIZ.LIZ);
        sb.append(", confid=");
        sb.append(this.LIZIZ.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C139E(int i) {
        this.LIZ = i;
        C139F c139f = C139F.LIZLLL;
        this.LIZIZ = C139F.LIZLLL;
        this.LIZJ = new ArrayList();
    }

    public final void LIZ(C139F state) {
        Intrinsics.checkNotNullParameter(state, "state");
        C139F c139f = this.LIZIZ;
        C139F c139f2 = C139F.LIZLLL;
        if (Intrinsics.areEqual(c139f, C139F.LIZLLL) || state.LIZJ > this.LIZIZ.LIZJ) {
            this.LIZIZ = state;
        }
        this.LIZJ.add(state);
    }
}
