package X;

import com.bytedance.locallife.bridge.common.method.XGetCurrentGCJLocationMethod;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20548615Mb implements C15MW {
    public final /* synthetic */ XGetCurrentGCJLocationMethod a;

    public C20548615Mb(XGetCurrentGCJLocationMethod xGetCurrentGCJLocationMethod) {
        this.a = xGetCurrentGCJLocationMethod;
    }

    @Override // X.C15MW
    public final void LIZ(C1908300zeL c1908300zeL) {
        LIZJ(c1908300zeL, null);
    }

    @Override // X.C15MW
    public final void LIZIZ(C15MV locationException) {
        Intrinsics.checkNotNullParameter(locationException, "locationException");
        LIZJ(null, locationException);
    }

    public final void LIZJ(C1908300zeL c1908300zeL, C15MV c15mv) {
        if (c1908300zeL != null && c1908300zeL.LIZ()) {
            XGetCurrentGCJLocationMethod xGetCurrentGCJLocationMethod = this.a;
            int i = XGetCurrentGCJLocationMethod.j;
            xGetCurrentGCJLocationMethod.LJFF(c1908300zeL, 1, null);
            return;
        }
        XGetCurrentGCJLocationMethod xGetCurrentGCJLocationMethod2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exception = ");
        sb.append(c15mv);
        sb.append(" | result = ");
        sb.append(c1908300zeL);
        xGetCurrentGCJLocationMethod2.LJFF(c1908300zeL, 0, StringBuilderCache.release(sb));
    }
}
