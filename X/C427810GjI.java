package X;

import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427810GjI {
    public static final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        DraftMonitorLog.LIZIZ(msg);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:5:0x001a, B:7:0x0026, B:9:0x002e, B:11:0x003d, B:14:0x004c, B:16:0x005c, B:17:0x0091, B:19:0x009c, B:20:0x00de), top: B:24:0x001a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(java.io.File r12, java.lang.String r13, com.ss.android.ugc.aweme.tools.draft.clean.OperationType r14) {
        /*
            java.lang.String r8 = "getName(...)"
            java.lang.String r0 = "parentDir"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "deleteName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "cleanOperation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r7 = "need#delete_"
            boolean r0 = r12.isDirectory()
            if (r0 != 0) goto L1a
            return
        L1a:
            java.io.File[] r9 = r12.listFiles()     // Catch: java.lang.Exception -> Le2
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)     // Catch: java.lang.Exception -> Le2
            int r6 = r9.length     // Catch: java.lang.Exception -> Le2
            r5 = 0
            r4 = 0
        L24:
            if (r4 >= r6) goto Lee
            r12 = r9[r4]     // Catch: java.lang.Exception -> Le2
            boolean r0 = r12.isDirectory()     // Catch: java.lang.Exception -> Le2
            if (r0 == 0) goto Lde
            java.lang.String r0 = r12.getName()     // Catch: java.lang.Exception -> Le2
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r8)     // Catch: java.lang.Exception -> Le2
            r1 = 2
            r2 = 0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r0, r7, r5, r1, r2)     // Catch: java.lang.Exception -> Le2
            if (r0 != 0) goto L4c
            java.lang.String r0 = r12.getName()     // Catch: java.lang.Exception -> Le2
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r8)     // Catch: java.lang.Exception -> Le2
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r0, r13, r5, r1, r2)     // Catch: java.lang.Exception -> Le2
            if (r0 != 0) goto L4c
            goto Lde
        L4c:
            long r10 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Le2
            long r0 = r12.lastModified()     // Catch: java.lang.Exception -> Le2
            long r10 = r10 - r0
            r0 = 259200000(0xf731400, double:1.280618154E-315)
            int r3 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r3 >= 0) goto L91
            java.lang.StringBuilder r10 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Le2
            java.lang.String r2 = "[cleanDir]: 改动时间差值小于 "
            r10.append(r2)     // Catch: java.lang.Exception -> Le2
            r10.append(r0)     // Catch: java.lang.Exception -> Le2
            java.lang.String r0 = " ms | 当前时间差值 "
            r10.append(r0)     // Catch: java.lang.Exception -> Le2
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Le2
            long r0 = r12.lastModified()     // Catch: java.lang.Exception -> Le2
            long r2 = r2 - r0
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0     // Catch: java.lang.Exception -> Le2
            long r2 = r2 / r0
            r10.append(r2)     // Catch: java.lang.Exception -> Le2
            java.lang.String r0 = " s | "
            r10.append(r0)     // Catch: java.lang.Exception -> Le2
            java.lang.String r0 = r12.getAbsolutePath()     // Catch: java.lang.Exception -> Le2
            r10.append(r0)     // Catch: java.lang.Exception -> Le2
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r10)     // Catch: java.lang.Exception -> Le2
            LIZIZ(r0)     // Catch: java.lang.Exception -> Le2
            goto Lde
        L91:
            int[] r1 = X.C427820GjJ.LIZ     // Catch: java.lang.Exception -> Le2
            int r0 = r14.ordinal()     // Catch: java.lang.Exception -> Le2
            r1 = r1[r0]     // Catch: java.lang.Exception -> Le2
            r0 = 1
            if (r1 != r0) goto Lde
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12)     // Catch: java.lang.Exception -> Le2
            kotlin.io.FilesKt.deleteRecursively(r12)     // Catch: java.lang.Exception -> Le2
            com.ss.android.ugc.aweme.tools.draft.monitor.tracker.FileTrackNode r3 = com.ss.android.ugc.aweme.tools.draft.monitor.tracker.FileTrackNode.CLEAN     // Catch: java.lang.Exception -> Le2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Le2
            java.lang.String r0 = "delete by cleanDir, root="
            r1.append(r0)     // Catch: java.lang.Exception -> Le2
            java.lang.String r0 = r12.getAbsolutePath()     // Catch: java.lang.Exception -> Le2
            r1.append(r0)     // Catch: java.lang.Exception -> Le2
            java.lang.String r0 = ", name="
            r1.append(r0)     // Catch: java.lang.Exception -> Le2
            java.lang.String r0 = r12.getName()     // Catch: java.lang.Exception -> Le2
            r1.append(r0)     // Catch: java.lang.Exception -> Le2
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Le2
            X.C426860Ghl.LIZLLL(r2, r3, r13, r0)     // Catch: java.lang.Exception -> Le2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Le2
            java.lang.String r0 = "[cleanDir]: 硬删 | "
            r1.append(r0)     // Catch: java.lang.Exception -> Le2
            java.lang.String r0 = r12.getAbsolutePath()     // Catch: java.lang.Exception -> Le2
            r1.append(r0)     // Catch: java.lang.Exception -> Le2
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Le2
            LIZIZ(r0)     // Catch: java.lang.Exception -> Le2
        Lde:
            int r4 = r4 + 1
            goto L24
        Le2:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.t.dr.cle.dra46"
            java.lang.String r2 = "cle1dir"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lee:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C427810GjI.LIZ(java.io.File, java.lang.String, com.ss.android.ugc.aweme.tools.draft.clean.OperationType):void");
    }
}
