package com.bytedance.android.ad.preload;

import X.C1561240qcZ;
import X.C1561400qcp;
import X.C1561410qcq;
import X.C1561430qcs;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ManifestReader {
    public static final ManifestReader LIZ = new ManifestReader();

    public static void LIZJ(C1561400qcp c1561400qcp) {
        Uri uriLIZJ;
        File fileLJII;
        if (c1561400qcp == null) {
            return;
        }
        try {
            if (Intrinsics.areEqual(c1561400qcp.LIZIZ(), "image") && (uriLIZJ = c1561400qcp.LIZJ()) != null && (fileLJII = Lighten.LIZ().LJII(uriLIZJ)) != null) {
                c1561400qcp.LJFF = FilesKt__FileReadWriteKt.readBytes(fileLJII);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.pre1.man19", "readPreloadItem", "java/lang/Exception", ProfileManager.VERSION);
            c1561400qcp.LJFF = null;
            C1561240qcZ.LIZ.LIZIZ(e);
        }
    }

    public static void LIZIZ(C1561430qcs adPreloadManifest, C1561410qcq c1561410qcq) {
        Intrinsics.checkNotNullParameter(adPreloadManifest, "adPreloadManifest");
        if (c1561410qcq == null) {
            return;
        }
        try {
            String strLIZ = c1561410qcq.LIZ();
            if (strLIZ != null && strLIZ.length() != 0) {
                c1561410qcq.LJIIIIZZ = FilesKt__FileReadWriteKt.readBytes(new File(adPreloadManifest.LIZLLL, strLIZ));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.pre1.man19", "readCacheResInfo", "java/lang/Exception", ProfileManager.VERSION);
            C1561240qcZ.LIZ.LIZIZ(e);
            c1561410qcq.LJIIIIZZ = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0085 A[LOOP:1: B:26:0x007f->B:28:0x0085, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C1561430qcs r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.bytedance.android.ad.preload.ManifestReader$readCacheResInfo$1
            if (r0 == 0) goto L28
            r5 = r8
            com.bytedance.android.ad.preload.ManifestReader$readCacheResInfo$1 r5 = (com.bytedance.android.ad.preload.ManifestReader$readCacheResInfo$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L28
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L36
            if (r0 != r2) goto L2e
            java.lang.Object r1 = r5.L$1
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r7 = r5.L$0
            X.0qcs r7 = (X.C1561430qcs) r7
            goto L46
        L28:
            com.bytedance.android.ad.preload.ManifestReader$readCacheResInfo$1 r5 = new com.bytedance.android.ad.preload.ManifestReader$readCacheResInfo$1
            r5.<init>(r6, r8)
            goto L12
        L2e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L36:
            kotlin.ResultKt.throwOnFailure(r4)
            java.util.Map<java.lang.String, X.0qcq> r0 = r7.LJFF     // Catch: java.lang.Exception -> L67
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch: java.lang.Exception -> L67
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Exception -> L67
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Exception -> L67
            goto L49
        L46:
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L65
        L49:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Exception -> L65
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Exception -> L65
            X.0qcq r0 = (X.C1561410qcq) r0     // Catch: java.lang.Exception -> L65
            LIZIZ(r7, r0)     // Catch: java.lang.Exception -> L65
            r5.L$0 = r7     // Catch: java.lang.Exception -> L65
            r5.L$1 = r1     // Catch: java.lang.Exception -> L65
            r5.label = r2     // Catch: java.lang.Exception -> L65
            java.lang.Object r0 = kotlinx.coroutines.YieldKt.yield(r5)     // Catch: java.lang.Exception -> L65
            if (r0 != r3) goto L49
            return r3
        L65:
            r4 = move-exception
            goto L68
        L67:
            r4 = move-exception
        L68:
            java.lang.String r3 = "c.b.a.ad.pre1.man19"
            java.lang.String r2 = "readCacheResInfo"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.util.Map<java.lang.String, X.0qcq> r0 = r7.LJFF
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.util.Collection r0 = r0.values()
            java.util.Iterator r2 = r0.iterator()
        L7f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L8f
            java.lang.Object r1 = r2.next()
            X.0qcq r1 = (X.C1561410qcq) r1
            r0 = 0
            r1.LJIIIIZZ = r0
            goto L7f
        L8f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.preload.ManifestReader.LIZ(X.0qcs, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
