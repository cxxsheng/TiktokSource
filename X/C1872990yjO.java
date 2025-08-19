package X;

import com.bytedance.locallife.tempo2.yoga.ext.TempoUnit;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0yjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1872990yjO {
    /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1872960yjL LIZ(java.util.List r11) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "parts"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r5 = 0
            boolean r0 = r11.isEmpty()     // Catch: java.lang.Throwable -> L50
            r2 = 1
            r1 = r0 ^ 1
            r0 = 0
            if (r1 == 0) goto L4d
            java.lang.Object r0 = r11.get(r0)     // Catch: java.lang.Throwable -> L50
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L50
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)     // Catch: java.lang.Throwable -> L50
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> L50
            boolean r0 = X.C2404891IyS.LIZ(r1)     // Catch: java.lang.Throwable -> L50
            if (r0 != 0) goto L4d
            X.0yjN r1 = LIZJ(r1)     // Catch: java.lang.Throwable -> L50
        L28:
            kotlin.Pair r0 = X.C02DV.LIZ(r2, r11)     // Catch: java.lang.Throwable -> L50
            java.lang.Object r10 = r0.getFirst()     // Catch: java.lang.Throwable -> L50
            int[] r10 = (int[]) r10     // Catch: java.lang.Throwable -> L50
            java.lang.Object r11 = r0.getSecond()     // Catch: java.lang.Throwable -> L50
            float[] r11 = (float[]) r11     // Catch: java.lang.Throwable -> L50
            X.0yjL r6 = new X.0yjL     // Catch: java.lang.Throwable -> L50
            if (r1 == 0) goto L49
            java.util.List<com.bytedance.locallife.tempo2.yoga.ext.TempoUnit> r7 = r1.LIZ     // Catch: java.lang.Throwable -> L50
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit r8 = r1.LIZIZ     // Catch: java.lang.Throwable -> L50
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit r9 = r1.LIZJ     // Catch: java.lang.Throwable -> L50
        L42:
            r6.<init>(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L50
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L50
            goto L63
        L49:
            r7 = r5
            r8 = r5
            r9 = r5
            goto L42
        L4d:
            r1 = r5
            r2 = 0
            goto L28
        L50:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.tempo2.v.dra3.RadialGradientDrawer$Companion"
            java.lang.String r2 = "fromRadialGradientParams"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r6)
        L63:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r6)
            if (r0 != 0) goto L6d
            r5 = r6
        L6a:
            X.0yjL r5 = (X.C1872960yjL) r5
            return r5
        L6d:
            X.C1871050ygG.LIZ(r0)
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1872990yjO.LIZ(java.util.List):X.0yjL");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
    
        if (r2.equals("right") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (r2.equals("left") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
    
        if (r2.equals("top") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (r2.equals("bottom") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a1, code lost:
    
        return new com.bytedance.locallife.tempo2.yoga.ext.TempoUnit(0.0f, com.bytedance.locallife.tempo2.yoga.ext.TempoUnit.Unit.PERCENTAGE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ab, code lost:
    
        return new com.bytedance.locallife.tempo2.yoga.ext.TempoUnit(1.0f, com.bytedance.locallife.tempo2.yoga.ext.TempoUnit.Unit.PERCENTAGE);
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.locallife.tempo2.yoga.ext.TempoUnit LIZIZ(java.lang.String r6) {
        /*
            java.lang.String r2 = r6.toLowerCase()
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            int r0 = r2.hashCode()
            r1 = 1056964608(0x3f000000, float:0.5)
            switch(r0) {
                case -1383228885: goto L62;
                case -1364013995: goto L52;
                case 115029: goto L49;
                case 3317767: goto L40;
                case 108511772: goto L37;
                default: goto L12;
            }
        L12:
            java.lang.String r0 = "%"
            r5 = 0
            r4 = 2
            r3 = 0
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r6, r0, r5, r4, r3)
            if (r0 == 0) goto L6b
            r0 = 1
            java.lang.String r0 = kotlin.text.StringsKt.dropLast(r6, r0)
            java.lang.Float r0 = kotlin.text.StringsKt.toFloatOrNull(r0)
            if (r0 == 0) goto L2f
            float r1 = r0.floatValue()
            r0 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 / r0
        L2f:
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit r2 = new com.bytedance.locallife.tempo2.yoga.ext.TempoUnit
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit$Unit r0 = com.bytedance.locallife.tempo2.yoga.ext.TempoUnit.Unit.PERCENTAGE
            r2.<init>(r1, r0)
            return r2
        L37:
            java.lang.String r0 = "right"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto La2
            goto L12
        L40:
            java.lang.String r0 = "left"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L99
            goto L12
        L49:
            java.lang.String r0 = "top"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L99
            goto L12
        L52:
            java.lang.String r0 = "center"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L12
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit r2 = new com.bytedance.locallife.tempo2.yoga.ext.TempoUnit
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit$Unit r0 = com.bytedance.locallife.tempo2.yoga.ext.TempoUnit.Unit.PERCENTAGE
            r2.<init>(r1, r0)
            return r2
        L62:
            java.lang.String r0 = "bottom"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto La2
            goto L12
        L6b:
            java.lang.String r2 = "px"
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r6, r2, r5, r4, r3)
            if (r0 == 0) goto L91
            java.lang.String r0 = kotlin.text.StringsKt.removeSuffix(r6, r2)
            java.lang.Float r0 = kotlin.text.StringsKt.toFloatOrNull(r0)
            if (r0 == 0) goto L89
            float r1 = r0.floatValue()
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit r2 = new com.bytedance.locallife.tempo2.yoga.ext.TempoUnit
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit$Unit r0 = com.bytedance.locallife.tempo2.yoga.ext.TempoUnit.Unit.PX
            r2.<init>(r1, r0)
            return r2
        L89:
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit r2 = new com.bytedance.locallife.tempo2.yoga.ext.TempoUnit
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit$Unit r0 = com.bytedance.locallife.tempo2.yoga.ext.TempoUnit.Unit.PERCENTAGE
            r2.<init>(r1, r0)
            return r2
        L91:
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit r2 = new com.bytedance.locallife.tempo2.yoga.ext.TempoUnit
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit$Unit r0 = com.bytedance.locallife.tempo2.yoga.ext.TempoUnit.Unit.PERCENTAGE
            r2.<init>(r1, r0)
            return r2
        L99:
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit r2 = new com.bytedance.locallife.tempo2.yoga.ext.TempoUnit
            r1 = 0
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit$Unit r0 = com.bytedance.locallife.tempo2.yoga.ext.TempoUnit.Unit.PERCENTAGE
            r2.<init>(r1, r0)
            return r2
        La2:
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit r2 = new com.bytedance.locallife.tempo2.yoga.ext.TempoUnit
            r1 = 1065353216(0x3f800000, float:1.0)
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit$Unit r0 = com.bytedance.locallife.tempo2.yoga.ext.TempoUnit.Unit.PERCENTAGE
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1872990yjO.LIZIZ(java.lang.String):com.bytedance.locallife.tempo2.yoga.ext.TempoUnit");
    }

    public static C1872980yjN LIZJ(String str) {
        int i;
        float fFloatValue;
        TempoUnit.Unit unit = TempoUnit.Unit.PERCENTAGE;
        TempoUnit tempoUnit = new TempoUnit(0.5f, unit);
        TempoUnit tempoUnit2 = new TempoUnit(0.5f, unit);
        List<String> listSplit = new Regex("\\s+").split(str, 0);
        if (listSplit.size() > 0 && (Intrinsics.areEqual(listSplit.get(0), "circle") || Intrinsics.areEqual(listSplit.get(0), "ellipse"))) {
            i = 1;
        } else {
            i = 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 2; i2++) {
            if (i < listSplit.size()) {
                String str2 = listSplit.get(i);
                if (StringsKt__StringsJVMKt.endsWith$default(str2, "%", false, 2, null)) {
                    Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(StringsKt___StringsKt.dropLast(str2, 1));
                    if (floatOrNull != null) {
                        fFloatValue = floatOrNull.floatValue() / 100.0f;
                    } else {
                        fFloatValue = 0.5f;
                    }
                    arrayList.add(new TempoUnit(fFloatValue, TempoUnit.Unit.PERCENTAGE));
                } else if (StringsKt__StringsJVMKt.endsWith$default(str2, "px", false, 2, null)) {
                    Float floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(StringsKt__StringsKt.removeSuffix(str2, (CharSequence) "px"));
                    if (floatOrNull2 != null) {
                        arrayList.add(new TempoUnit(floatOrNull2.floatValue(), TempoUnit.Unit.PX));
                    }
                }
                i++;
            }
        }
        if (i < listSplit.size() && Intrinsics.areEqual(listSplit.get(i), "at")) {
            int i3 = i + 1;
            if (i3 < listSplit.size()) {
                tempoUnit = LIZIZ(listSplit.get(i3));
                i3++;
            }
            if (i3 < listSplit.size()) {
                tempoUnit2 = LIZIZ(listSplit.get(i3));
            }
        }
        return new C1872980yjN(arrayList, tempoUnit, tempoUnit2);
    }
}
