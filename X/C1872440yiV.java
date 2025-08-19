package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0yiV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1872440yiV {
    public static final Double LIZ(String str) {
        Double dLIZ;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt__StringsJVMKt.endsWith$default(str, "ms", false, 2, null)) {
            return C0IO1.LIZ(str.subSequence(0, str.length() - 2).toString());
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(str, "s", false, 2, null) || (dLIZ = C0IO1.LIZ(str.subSequence(0, str.length() - 1).toString())) == null) {
            return null;
        }
        return Double.valueOf(dLIZ.doubleValue() * 1000);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.locallife.tempo2.widget.TempoUnit LIZIZ(java.lang.Object r8, kotlin.jvm.functions.Function1<? super com.bytedance.locallife.tempo2.widget.TempoUnit, kotlin.Unit> r9) {
        /*
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r7 = 0
            if (r8 == 0) goto Lf7
            java.lang.String r0 = r8.toString()
            int r0 = r0.length()
            r4 = 1
            r2 = 0
            if (r0 == 0) goto Lf7
            java.lang.String r3 = r8.toString()
            int r0 = r3.length()
            r8 = 3
            r5 = 0
            r1 = 2
            if (r0 < r8) goto L50
            java.lang.String r0 = "ppx"
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r3, r0, r2, r1, r7)
            if (r0 == 0) goto L82
            int r0 = r3.length()
            int r0 = r0 - r8
            java.lang.CharSequence r0 = r3.subSequence(r2, r0)
            java.lang.String r0 = r0.toString()
            java.lang.Double r0 = X.C0IO1.LIZ(r0)
            if (r0 != 0) goto L41
            java.lang.Double r0 = java.lang.Double.valueOf(r5)
        L41:
            double r1 = r0.doubleValue()
            com.bytedance.locallife.tempo2.widget.TempoUnit r3 = new com.bytedance.locallife.tempo2.widget.TempoUnit
            com.bytedance.locallife.tempo2.widget.TempoUnit$Unit r0 = com.bytedance.locallife.tempo2.widget.TempoUnit.Unit.PPX
            r3.<init>(r1, r0)
            r9.invoke(r3)
            return r3
        L50:
            if (r0 >= r1) goto L82
            if (r0 < r4) goto Lde
        L54:
            java.lang.String r0 = "%"
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r3, r0, r2, r1, r7)
            if (r0 == 0) goto Lde
            int r0 = r3.length()
            int r0 = r0 - r4
            java.lang.CharSequence r0 = r3.subSequence(r2, r0)
            java.lang.String r0 = r0.toString()
            java.lang.Double r0 = X.C0IO1.LIZ(r0)
            if (r0 != 0) goto L73
            java.lang.Double r0 = java.lang.Double.valueOf(r5)
        L73:
            double r1 = r0.doubleValue()
            com.bytedance.locallife.tempo2.widget.TempoUnit r3 = new com.bytedance.locallife.tempo2.widget.TempoUnit
            com.bytedance.locallife.tempo2.widget.TempoUnit$Unit r0 = com.bytedance.locallife.tempo2.widget.TempoUnit.Unit.PERCENTAGE
            r3.<init>(r1, r0)
            r9.invoke(r3)
            return r3
        L82:
            java.lang.String r0 = "px"
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r3, r0, r2, r1, r7)
            if (r0 == 0) goto Lb0
            int r0 = r3.length()
            int r0 = r0 - r1
            java.lang.CharSequence r0 = r3.subSequence(r2, r0)
            java.lang.String r0 = r0.toString()
            java.lang.Double r0 = X.C0IO1.LIZ(r0)
            if (r0 != 0) goto La1
            java.lang.Double r0 = java.lang.Double.valueOf(r5)
        La1:
            double r1 = r0.doubleValue()
            com.bytedance.locallife.tempo2.widget.TempoUnit r3 = new com.bytedance.locallife.tempo2.widget.TempoUnit
            com.bytedance.locallife.tempo2.widget.TempoUnit$Unit r0 = com.bytedance.locallife.tempo2.widget.TempoUnit.Unit.PX
            r3.<init>(r1, r0)
            r9.invoke(r3)
            return r3
        Lb0:
            java.lang.String r0 = "vw"
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r3, r0, r2, r1, r7)
            if (r0 == 0) goto L54
            int r0 = r3.length()
            int r0 = r0 - r1
            java.lang.CharSequence r0 = r3.subSequence(r2, r0)
            java.lang.String r0 = r0.toString()
            java.lang.Double r0 = X.C0IO1.LIZ(r0)
            if (r0 != 0) goto Lcf
            java.lang.Double r0 = java.lang.Double.valueOf(r5)
        Lcf:
            double r1 = r0.doubleValue()
            com.bytedance.locallife.tempo2.widget.TempoUnit r3 = new com.bytedance.locallife.tempo2.widget.TempoUnit
            com.bytedance.locallife.tempo2.widget.TempoUnit$Unit r0 = com.bytedance.locallife.tempo2.widget.TempoUnit.Unit.VW
            r3.<init>(r1, r0)
            r9.invoke(r3)
            return r3
        Lde:
            java.lang.Double r0 = X.C0IO1.LIZ(r3)
            if (r0 != 0) goto Le8
            java.lang.Double r0 = java.lang.Double.valueOf(r5)
        Le8:
            double r1 = r0.doubleValue()
            com.bytedance.locallife.tempo2.widget.TempoUnit r3 = new com.bytedance.locallife.tempo2.widget.TempoUnit
            com.bytedance.locallife.tempo2.widget.TempoUnit$Unit r0 = com.bytedance.locallife.tempo2.widget.TempoUnit.Unit.NONE
            r3.<init>(r1, r0)
            r9.invoke(r3)
            return r3
        Lf7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1872440yiV.LIZIZ(java.lang.Object, kotlin.jvm.functions.Function1):com.bytedance.locallife.tempo2.widget.TempoUnit");
    }
}
