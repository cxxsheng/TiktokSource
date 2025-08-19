package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0yi8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1872210yi8 {
    public static final Double LIZ(String toMilliseconds) {
        Double dLIZ;
        Intrinsics.checkNotNullParameter(toMilliseconds, "$this$toMilliseconds");
        if (StringsKt__StringsJVMKt.endsWith$default(toMilliseconds, "ms", false, 2, null)) {
            return C0IOD.LIZ(toMilliseconds.subSequence(0, toMilliseconds.length() - 2).toString());
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(toMilliseconds, "s", false, 2, null) || (dLIZ = C0IOD.LIZ(toMilliseconds.subSequence(0, toMilliseconds.length() - 1).toString())) == null) {
            return null;
        }
        return Double.valueOf(dLIZ.doubleValue() * 1000);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit LIZIZ(java.lang.Object r9, kotlin.jvm.functions.Function1<? super com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit, kotlin.Unit> r10) {
        /*
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r8 = 0
            if (r9 == 0) goto La5
            java.lang.String r0 = r9.toString()
            int r0 = r0.length()
            r7 = 1
            r6 = 0
            if (r0 == 0) goto La5
            java.lang.String r5 = r9.toString()
            int r0 = r5.length()
            java.lang.String r2 = "(NumberUtils.strToDouble…g()\n            ) ?: 0.0)"
            r3 = 0
            r1 = 2
            if (r0 < r1) goto L54
            java.lang.String r0 = "px"
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r5, r0, r6, r1, r8)
            if (r0 == 0) goto L56
            int r0 = r5.length()
            int r0 = r0 - r1
            java.lang.CharSequence r0 = r5.subSequence(r6, r0)
            java.lang.String r0 = r0.toString()
            java.lang.Double r0 = X.C0IOD.LIZ(r0)
            if (r0 != 0) goto L42
            java.lang.Double r0 = java.lang.Double.valueOf(r3)
        L42:
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            double r1 = r0.doubleValue()
            com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit r3 = new com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit
            com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit$Unit r0 = com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit.Unit.PX
            r3.<init>(r1, r0)
            r10.invoke(r3)
            return r3
        L54:
            if (r0 < r7) goto L87
        L56:
            java.lang.String r0 = "%"
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r5, r0, r6, r1, r8)
            if (r0 == 0) goto L87
            int r0 = r5.length()
            int r0 = r0 - r7
            java.lang.CharSequence r0 = r5.subSequence(r6, r0)
            java.lang.String r0 = r0.toString()
            java.lang.Double r0 = X.C0IOD.LIZ(r0)
            if (r0 != 0) goto L75
            java.lang.Double r0 = java.lang.Double.valueOf(r3)
        L75:
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            double r1 = r0.doubleValue()
            com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit r3 = new com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit
            com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit$Unit r0 = com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit.Unit.PERCENTAGE
            r3.<init>(r1, r0)
            r10.invoke(r3)
            return r3
        L87:
            java.lang.Double r1 = X.C0IOD.LIZ(r5)
            if (r1 != 0) goto L91
            java.lang.Double r1 = java.lang.Double.valueOf(r3)
        L91:
            java.lang.String r0 = "(NumberUtils.strToDoubleOrNull(valueStr) ?: 0.0)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            double r1 = r1.doubleValue()
            com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit r3 = new com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit
            com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit$Unit r0 = com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit.Unit.NONE
            r3.<init>(r1, r0)
            r10.invoke(r3)
            return r3
        La5:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1872210yi8.LIZIZ(java.lang.Object, kotlin.jvm.functions.Function1):com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit");
    }
}
