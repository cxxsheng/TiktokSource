package X;

import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.16mM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC20916316mM {
    public final PkBaseStateMachine.Source LIZ;
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append('(');
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AbstractC20916316mM(PkBaseStateMachine.Source source, String str) {
        this.LIZ = source;
        this.LIZIZ = str;
    }
}
