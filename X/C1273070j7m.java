package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0j7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273070j7m {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0j7n] */
    public static void LIZIZ(int i) {
        String strLJ;
        try {
            File fileLIZIZ = C1273060j7l.LIZIZ(i);
            if (fileLIZIZ != null && (strLJ = C1273060j7l.LJ(fileLIZIZ)) != null) {
                String name = fileLIZIZ.getName();
                Intrinsics.checkNotNullExpressionValue(name, "videoLogFile.name");
                String strLIZLLL = C1273060j7l.LIZLLL(2);
                Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getFileName(LocalRecordUtils.TYPE_VIDEO_LOG)");
                C1274950jAo.LIZIZ((String) StringsKt__StringsKt.split$default((CharSequence) name, new String[]{strLIZLLL}, false, 0, 6, (Object) null).get(0), strLJ, 0, true, new InterfaceC1273300j89(fileLIZIZ) { // from class: X.0j7n
                    public final File LIZ;

                    @Override // X.InterfaceC1273300j89
                    public final void onError(String str) {
                    }

                    {
                        Intrinsics.checkNotNullParameter(fileLIZIZ, "file");
                        this.LIZ = fileLIZIZ;
                    }

                    @Override // X.InterfaceC1273300j89
                    public final void LIZ(C1273200j7z response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                        try {
                            C1273060j7l.LIZ(this.LIZ);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.lib.rec.RecordVideoLogResListener", "onResponseData", "java/lang/Exception", ProfileManager.VERSION);
                            C1273100j7p.LIZ("RecordVideoLogResListener", Intrinsics.stringPlus("onResponseData error: ", e));
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lib.rec.sca9", "upvild", "java/lang/Exception", ProfileManager.VERSION);
            C1273100j7p.LIZ("ScalpelRemoteDataUpload", Intrinsics.stringPlus("uploadVideoLogData error : ", e));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(int r17) {
        /*
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "1"
            r13 = r17
            java.io.File r10 = X.C1273060j7l.LIZJ(r13)     // Catch: java.lang.Exception -> L99
            java.lang.String r8 = "finlocrec6fi"
            java.lang.String r7 = "c.b.lib.rec.loc4"
            r5 = 1
            r16 = 0
            if (r10 == 0) goto L43
            java.io.File[] r9 = r10.listFiles()     // Catch: java.lang.Exception -> L3f
            if (r9 == 0) goto L43
            long r1 = r10.length()     // Catch: java.lang.Exception -> L3f
            int r0 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r0 == 0) goto L43
            int r6 = r9.length     // Catch: java.lang.Exception -> L3f
            r2 = 0
        L23:
            if (r2 >= r6) goto L43
            r12 = r9[r2]     // Catch: java.lang.Exception -> L3f
            java.lang.String r1 = X.C1273060j7l.LIZLLL(r5)     // Catch: java.lang.Exception -> L38
            if (r1 == 0) goto L3c
            java.lang.String r0 = r12.getName()     // Catch: java.lang.Exception -> L38
            boolean r0 = r0.contains(r1)     // Catch: java.lang.Exception -> L38
            if (r0 == 0) goto L3c
            goto L44
        L38:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r7, r8, r4, r3)     // Catch: java.lang.Exception -> L3f
        L3c:
            int r2 = r2 + 1
            goto L23
        L3f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r7, r8, r4, r3)     // Catch: java.lang.Exception -> L99
        L43:
            r12 = 0
        L44:
            java.lang.String r6 = r10.getName()     // Catch: java.lang.Exception -> L99
            java.lang.String r0 = "parentFile.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L99
            java.lang.String r0 = "_"
            java.lang.String[] r7 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> L99
            r8 = 0
            r10 = 6
            r11 = 0
            r9 = r8
            java.util.List r2 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L99
            int r1 = r2.size()     // Catch: java.lang.Exception -> L99
            r0 = 3
            if (r1 != r0) goto L95
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r2, r5)     // Catch: java.lang.Exception -> L99
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L99
            if (r0 == 0) goto L92
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)     // Catch: java.lang.Exception -> L99
            if (r0 == 0) goto L92
            long r14 = r0.longValue()     // Catch: java.lang.Exception -> L99
        L74:
            r0 = 2
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r2, r0)     // Catch: java.lang.Exception -> L99
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L99
            if (r0 == 0) goto L87
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)     // Catch: java.lang.Exception -> L99
            if (r0 == 0) goto L87
            long r16 = r0.longValue()     // Catch: java.lang.Exception -> L99
        L87:
            r10 = 1
            java.lang.String r0 = "targetZipFile"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r0)     // Catch: java.lang.Exception -> L99
            r11 = r10
            X.C1272760j7H.LIZIZ(r10, r11, r12, r13, r14, r16)     // Catch: java.lang.Exception -> L99
            goto L98
        L92:
            r14 = 0
            goto L74
        L95:
            r14 = 0
            goto L87
        L98:
            return
        L99:
            r2 = move-exception
            java.lang.String r1 = "c.b.lib.rec.sca9"
            java.lang.String r0 = "uphpfofee"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r0, r4, r3)
            java.lang.String r0 = "uploadHprofForFeedback error : "
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.stringPlus(r0, r2)
            java.lang.String r0 = "ScalpelRemoteDataUpload"
            X.C1273100j7p.LIZ(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1273070j7m.LIZ(int):void");
    }
}
