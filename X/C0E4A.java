package X;

import android.graphics.Color;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E4A, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E4A {
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float[] LIZ(java.lang.String r12) {
        /*
            java.lang.String r0 = "hex"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r3 = 1
            r2 = 3
            java.lang.String r0 = r12.substring(r3, r2)
            java.lang.String r8 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r8)
            r5 = 16
            int r0 = java.lang.Integer.parseInt(r0, r5)
            float r7 = (float) r0
            r4 = 1132396544(0x437f0000, float:255.0)
            float r7 = r7 / r4
            r1 = 5
            java.lang.String r0 = r12.substring(r2, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r8)
            int r0 = java.lang.Integer.parseInt(r0, r5)
            float r6 = (float) r0
            float r6 = r6 / r4
            r0 = 7
            java.lang.String r0 = r12.substring(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r8)
            int r0 = java.lang.Integer.parseInt(r0, r5)
            float r10 = (float) r0
            float r10 = r10 / r4
            float r0 = java.lang.Math.max(r7, r6)
            float r12 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r10)
            float r0 = java.lang.Math.min(r7, r6)
            float r11 = kotlin.ranges.RangesKt.coerceAtMost(r0, r10)
            int r9 = (r12 > r11 ? 1 : (r12 == r11 ? 0 : -1))
            r8 = 0
            r5 = 0
            if (r9 <= 0) goto Lac
            int r4 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r4 != 0) goto Laa
            r0 = 1
        L51:
            r1 = 1114636288(0x42700000, float:60.0)
            if (r0 == 0) goto L7f
            int r0 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r0 < 0) goto L7f
            float r6 = r6 - r10
            float r6 = r6 * r1
            float r0 = r12 - r11
            float r6 = r6 / r0
        L5e:
            float r7 = r12 + r11
            r1 = 1073741824(0x40000000, float:2.0)
            float r4 = r7 / r1
            if (r9 == 0) goto L6f
            r0 = 1056964608(0x3f000000, float:0.5)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 >= 0) goto L79
            float r12 = r12 - r11
            float r5 = r12 / r7
        L6f:
            float[] r1 = new float[r2]
            r1[r8] = r6
            r1[r3] = r5
            r0 = 2
            r1[r0] = r4
            return r1
        L79:
            float r5 = r12 - r11
            float r1 = r1 - r12
            float r1 = r1 - r11
            float r5 = r5 / r1
            goto L6f
        L7f:
            if (r4 != 0) goto L8e
            int r0 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r0 >= 0) goto L8e
            float r6 = r6 - r10
            float r6 = r6 * r1
            float r0 = r12 - r11
            float r6 = r6 / r0
            r0 = 1135869952(0x43b40000, float:360.0)
            float r6 = r6 + r0
            goto L5e
        L8e:
            int r0 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r0 != 0) goto L9c
            float r10 = r10 - r7
            float r10 = r10 * r1
            float r0 = r12 - r11
            float r10 = r10 / r0
            r0 = 1123024896(0x42f00000, float:120.0)
            float r6 = r10 + r0
            goto L5e
        L9c:
            int r0 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r0 != 0) goto Lac
            float r7 = r7 - r6
            float r7 = r7 * r1
            float r0 = r12 - r11
            float r7 = r7 / r0
            r0 = 1131413504(0x43700000, float:240.0)
            float r6 = r7 + r0
            goto L5e
        Laa:
            r0 = 0
            goto L51
        Lac:
            r6 = 0
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0E4A.LIZ(java.lang.String):float[]");
    }

    public static final int LIZIZ(float[] hsl) {
        Triple triple;
        Intrinsics.checkNotNullParameter(hsl, "hsl");
        float f = hsl[0];
        float f2 = hsl[1];
        float f3 = hsl[2];
        float f4 = 1;
        float f5 = 2;
        float fAbs = (f4 - Math.abs((f5 * f3) - f4)) * f2;
        float fAbs2 = (f4 - Math.abs(((f / 60) % f5) - f4)) * fAbs;
        float f6 = f3 - (fAbs / f5);
        Float fValueOf = Float.valueOf(0.0f);
        if (f < 60.0f) {
            triple = new Triple(Float.valueOf(fAbs), Float.valueOf(fAbs2), fValueOf);
        } else if (f < 120.0f) {
            triple = new Triple(Float.valueOf(fAbs2), Float.valueOf(fAbs), fValueOf);
        } else if (f < 180.0f) {
            triple = new Triple(fValueOf, Float.valueOf(fAbs), Float.valueOf(fAbs2));
        } else if (f < 240.0f) {
            triple = new Triple(fValueOf, Float.valueOf(fAbs2), Float.valueOf(fAbs));
        } else if (f < 300.0f) {
            triple = new Triple(Float.valueOf(fAbs2), fValueOf, Float.valueOf(fAbs));
        } else {
            triple = new Triple(Float.valueOf(fAbs), fValueOf, Float.valueOf(fAbs2));
        }
        float f7 = 255;
        return Color.argb(255, (int) ((((Number) triple.getFirst()).floatValue() + f6) * f7), (int) ((((Number) triple.getSecond()).floatValue() + f6) * f7), (int) ((((Number) triple.getThird()).floatValue() + f6) * f7));
    }

    public static final int LIZJ(String str) {
        int i;
        if (str == null) {
            return -10328982;
        }
        try {
            float[] fArrLIZ = LIZ(str);
            float f = fArrLIZ[0];
            float f2 = 100;
            float f3 = fArrLIZ[1] * f2;
            float f4 = fArrLIZ[2] * f2;
            if (f4 >= 80.0f) {
                f4 -= 70;
                if (f3 >= 10.0f) {
                    f3 = 10.0f;
                }
            } else {
                if (f4 >= 70.0f && f4 < 80.0f) {
                    i = 60;
                } else if (f4 >= 60.0f && f4 < 70.0f) {
                    i = 50;
                } else if (f4 >= 40.0f && f4 < 60.0f) {
                    i = 30;
                } else if (f4 >= 20.0f && f4 < 40.0f) {
                    i = 20;
                }
                f4 -= i;
            }
            return LIZIZ(new float[]{f, f3 / f2, f4 / f2});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.rep.vo.win8", "tra5bgcol", "java/lang/Exception", ProfileManager.VERSION);
            ECLogService.INSTANCE.tag("Window_transBgColor").i(e.toString());
            ECExceptionMonitor.ensureNotReachHere(e);
            return -15329245;
        }
    }
}
