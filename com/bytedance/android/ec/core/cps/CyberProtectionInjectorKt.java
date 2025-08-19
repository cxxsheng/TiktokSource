package com.bytedance.android.ec.core.cps;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes3.dex */
public final class CyberProtectionInjectorKt {
    public static final boolean LIZ(String str) {
        if (str.length() < 2) {
            return false;
        }
        String strSubstring = str.substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        if (!new Regex("[a-zA-Z]+").matches(strSubstring) || !new Regex("[0-9]+").matches(strSubstring2)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(java.lang.String r6, kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            boolean r0 = r7 instanceof com.bytedance.android.ec.core.cps.CyberProtectionInjectorKt$encodeByBDSword$1
            if (r0 == 0) goto L21
            r4 = r7
            com.bytedance.android.ec.core.cps.CyberProtectionInjectorKt$encodeByBDSword$1 r4 = (com.bytedance.android.ec.core.cps.CyberProtectionInjectorKt$encodeByBDSword$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L21
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 0
            r2 = 1
            if (r0 == 0) goto L2f
            if (r0 != r2) goto L27
            goto L44
        L21:
            com.bytedance.android.ec.core.cps.CyberProtectionInjectorKt$encodeByBDSword$1 r4 = new com.bytedance.android.ec.core.cps.CyberProtectionInjectorKt$encodeByBDSword$1
            r4.<init>(r7)
            goto L12
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2f:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()     // Catch: java.lang.Throwable -> L4a
            com.bytedance.android.ec.core.cps.CyberProtectionInjectorKt$encodeByBDSword$2 r0 = new com.bytedance.android.ec.core.cps.CyberProtectionInjectorKt$encodeByBDSword$2     // Catch: java.lang.Throwable -> L4a
            r0.<init>(r6, r5)     // Catch: java.lang.Throwable -> L4a
            r4.label = r2     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)     // Catch: java.lang.Throwable -> L4a
            if (r1 != r3) goto L47
            return r3
        L44:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L4a
        L47:
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L4a
            return r1
        L4a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.cps.cyb1"
            java.lang.String r0 = "encbbdswo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.cps.CyberProtectionInjectorKt.LIZIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03b5 A[PHI: r1
      0x03b5: PHI (r1v4 java.lang.String) = 
      (r1v2 java.lang.String)
      (r1v3 java.lang.String)
      (r1v5 java.lang.String)
      (r1v6 java.lang.String)
      (r1v7 java.lang.String)
      (r1v9 java.lang.String)
      (r1v13 java.lang.String)
      (r1v14 java.lang.String)
      (r1v22 java.lang.String)
      (r1v25 java.lang.String)
     binds: [B:197:0x039a, B:192:0x0385, B:165:0x0317, B:160:0x0305, B:108:0x0237, B:107:0x0235, B:97:0x01f2, B:205:0x03b1, B:49:0x0109, B:35:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZJ(java.lang.String r9, kotlin.coroutines.Continuation<? super java.lang.String> r10) {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.cps.CyberProtectionInjectorKt.LIZJ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
