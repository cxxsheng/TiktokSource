package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS851S0100000_20;

/* renamed from: X.0WSz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C827900WSz {
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL = false;
    public final boolean LJ = false;
    public final Lazy LIZ = C0G0I.LIZ(new ALambdaS851S0100000_20(this, 217));

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskProperty(name='");
        sb.append(this.LIZIZ);
        sb.append("', ");
        sb.append("dispatchType=");
        sb.append(this.LIZ.getValue());
        sb.append(", ");
        sb.append("toggleOn=");
        sb.append(this.LIZLLL);
        sb.append(", ");
        sb.append("autoFinish=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C827900WSz(String str, int i) {
        this.LIZIZ = str;
        this.LIZJ = i;
    }
}
