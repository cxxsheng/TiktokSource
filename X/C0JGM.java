package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JGM, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0JGM {
    public final BdpAppContext a;
    public final long b;
    public long c;

    public abstract void LIZIZ();

    public abstract void LIZJ(C0JGK c0jgk, C0JGK c0jgk2);

    public final void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.c < this.b) {
            return;
        }
        this.c = jCurrentTimeMillis;
        LIZIZ();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0JGM(BdpAppContext mAppContext) {
        this(mAppContext, 30000L);
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
    }

    public C0JGM(BdpAppContext mAppContext, long j) {
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        this.a = mAppContext;
        this.b = j;
    }
}
