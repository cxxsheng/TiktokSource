package X;

import X.C1714710uc6;
import X.C1714720uc7;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ubs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1714570ubs<H extends C1714710uc6, P extends C1714720uc7> {
    public final List<InterfaceC1714580ubt<?>> LIZ;
    public final List<C1714590ubu> LIZIZ;
    public C1714590ubu LIZJ;

    public AbstractC1714570ubs(List<InterfaceC1714580ubt<?>> steps) {
        Intrinsics.checkNotNullParameter(steps, "steps");
        this.LIZ = steps;
        this.LIZIZ = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0049 A[PHI: r2
      0x0049: PHI (r2v4 java.util.List) = (r2v1 java.util.List), (r2v5 java.util.List) binds: [B:10:0x0047, B:8:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004f A[PHI: r2
      0x004f: PHI (r2v3 java.util.List) = (r2v1 java.util.List), (r2v4 java.util.List) binds: [B:10:0x0047, B:12:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1714780ucD LIZ(java.util.List r8, int r9, java.lang.String r10, com.bytedance.im.core.model.ReceiveMsgExtra r11, java.util.List r12, X.C1714710uc6 r13) {
        /*
            r7 = this;
            java.lang.String r0 = "from"
            r4 = r10
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "handlerContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            if (r12 == 0) goto L14
            java.util.List<X.0ubu> r0 = r7.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r12)
        L14:
            X.0ubu r3 = new X.0ubu
            com.bytedance.im.core.model.metrics.TraceLog r2 = new com.bytedance.im.core.model.metrics.TraceLog
            long r0 = java.lang.System.currentTimeMillis()
            r2.<init>(r0)
            java.lang.Class r0 = r7.getClass()
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r0 = "getSimpleName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r3.<init>(r2, r1, r4)
            r7.LIZJ = r3
            java.util.List<X.0ubu> r0 = r7.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r3)
            X.0ucD r1 = new X.0ucD
            if (r8 == 0) goto L42
            java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r8)
            if (r2 != 0) goto L49
        L42:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            if (r8 == 0) goto L4f
        L49:
            java.util.List r6 = kotlin.collections.CollectionsKt.toMutableList(r8)
            if (r6 != 0) goto L54
        L4f:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L54:
            r5 = r11
            r3 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1714570ubs.LIZ(java.util.List, int, java.lang.String, com.bytedance.im.core.model.ReceiveMsgExtra, java.util.List, X.0uc6):X.0ucD");
    }
}
