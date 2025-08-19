package X;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1471105ic {
    public static final String LIZIZ(Long l) {
        if (l == null) {
            return "";
        }
        String str = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(l.longValue() / 100.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Long LIZ(android.content.Context r6, java.lang.String r7) {
        /*
            java.lang.String r5 = "需输入整数或保留1位小数，请重新输入"
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            if (r7 == 0) goto L21
            java.math.BigDecimal r2 = kotlin.text.StringsKt.toBigDecimalOrNull(r7)     // Catch: java.lang.Throwable -> L48
            if (r2 == 0) goto L21
            java.math.BigDecimal r1 = new java.math.BigDecimal     // Catch: java.lang.Throwable -> L48
            r0 = 100
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L48
            java.math.BigDecimal r0 = r2.multiply(r1)     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L21
            long r3 = r0.longValue()     // Catch: java.lang.Throwable -> L48
            goto L23
        L21:
            r3 = -1
        L23:
            r1 = 500000(0x7a120, double:2.47033E-318)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L33
            java.lang.String r1 = "价格不得超过5000元，请重新输入"
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory$ToastScene r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.ToastScene.PUBLISH     // Catch: java.lang.Throwable -> L48
            X.0QkT r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZLLL(r6, r1, r0)     // Catch: java.lang.Throwable -> L48
            goto L3f
        L33:
            r1 = 10
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L43
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory$ToastScene r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.ToastScene.PUBLISH     // Catch: java.lang.Throwable -> L48
            X.0QkT r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZLLL(r6, r5, r0)     // Catch: java.lang.Throwable -> L48
        L3f:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L48
            goto L5b
        L43:
            java.lang.Long r0 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L48
            return r0
        L48:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sho.pay.pri50"
            java.lang.String r0 = "tpri1lon"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L5b:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory$ToastScene r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.ToastScene.PUBLISH
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZLLL(r6, r5, r0)
        L66:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1471105ic.LIZ(android.content.Context, java.lang.String):java.lang.Long");
    }
}
