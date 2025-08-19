package X;

/* renamed from: X.0Rtc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714490Rtc {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0061 A[PHI: r8
      0x0061: PHI (r8v2 long) = (r8v1 long), (r8v0 long) binds: [B:17:0x005f, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(int r5, long r6, long r8, long r10, long r12, kotlin.jvm.functions.Function4 r14) {
        /*
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            long r0 = (long) r5
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 <= 0) goto L63
            r5 = 1
        Lb:
            r2 = -2
            int r4 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r4 == 0) goto L5d
            if (r5 != 0) goto L61
            long r8 = r8 + r0
        L14:
            int r4 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r4 == 0) goto L1c
            if (r5 == 0) goto L1b
            long r12 = r12 - r0
        L1b:
            r2 = r12
        L1c:
            X.0RfF r4 = X.C705580RfF.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "syz audio nleAudioDelayAdjust newStartTime="
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", newEndTime="
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", newClipStart="
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = ", newClipEnd="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.logD(r0)
            java.lang.Long r5 = java.lang.Long.valueOf(r6)
            java.lang.Long r4 = java.lang.Long.valueOf(r8)
            java.lang.Long r1 = java.lang.Long.valueOf(r10)
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r14.invoke(r5, r4, r1, r0)
            return
        L5d:
            r8 = -2
            if (r5 == 0) goto L14
        L61:
            long r10 = r10 - r0
            goto L14
        L63:
            r5 = 0
            long r6 = r6 + r0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C714490Rtc.LIZ(int, long, long, long, long, kotlin.jvm.functions.Function4):void");
    }
}
