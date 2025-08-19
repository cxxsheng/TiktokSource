package X;

import android.graphics.Paint;
import android.text.TextPaint;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PpJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660860PpJ {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.LinearGradient LIZ(float r13, java.util.List r14) {
        /*
            r1 = 1
            r7 = 0
            if (r14 == 0) goto Lc
            boolean r0 = r14.isEmpty()     // Catch: java.lang.Exception -> L6c
            if (r0 != 0) goto Lc
            r0 = 0
            goto Ld
        Lc:
            r0 = 1
        Ld:
            if (r0 != 0) goto L78
            int r0 = r14.size()     // Catch: java.lang.Exception -> L6c
            if (r0 <= r1) goto L78
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Exception -> L6c
            r6.<init>()     // Catch: java.lang.Exception -> L6c
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Exception -> L6c
            r5.<init>()     // Catch: java.lang.Exception -> L6c
            int r0 = r14.size()     // Catch: java.lang.Exception -> L6c
            int r0 = r0 - r1
            float r0 = (float) r0     // Catch: java.lang.Exception -> L6c
            r10 = r13
            float r4 = r10 / r0
            java.util.Iterator r3 = r14.iterator()     // Catch: java.lang.Exception -> L6c
        L2c:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Exception -> L6c
            if (r0 == 0) goto L59
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Exception -> L6c
            int r1 = r7 + 1
            if (r7 >= 0) goto L3d
            kotlin.collections.CollectionsKt.throwIndexOverflow()     // Catch: java.lang.Exception -> L6c
        L3d:
            X.0Ppb r2 = (X.C661040Ppb) r2     // Catch: java.lang.Exception -> L6c
            float r0 = (float) r7     // Catch: java.lang.Exception -> L6c
            float r0 = r0 * r4
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Exception -> L6c
            r5.add(r0)     // Catch: java.lang.Exception -> L6c
            java.lang.String r0 = r2.LIZIZ()     // Catch: java.lang.Exception -> L6c
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Exception -> L6c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L6c
            r6.add(r0)     // Catch: java.lang.Exception -> L6c
            r7 = r1
            goto L2c
        L59:
            android.graphics.LinearGradient r7 = new android.graphics.LinearGradient     // Catch: java.lang.Exception -> L6c
            r8 = 0
            int[] r12 = kotlin.collections.CollectionsKt.toIntArray(r6)     // Catch: java.lang.Exception -> L6c
            float[] r13 = kotlin.collections.CollectionsKt.toFloatArray(r5)     // Catch: java.lang.Exception -> L6c
            android.graphics.Shader$TileMode r14 = android.graphics.Shader.TileMode.CLAMP     // Catch: java.lang.Exception -> L6c
            r9 = r8
            r11 = r8
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Exception -> L6c
            return r7
        L6c:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.sol.tem.uti.tem16"
            java.lang.String r2 = "createLinearGradient"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L78:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C660860PpJ.LIZ(float, java.util.List):android.graphics.LinearGradient");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r5, java.lang.Integer r6, android.graphics.Paint... r7) {
        /*
            java.lang.String r0 = "paints"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r3 = 0
            if (r6 == 0) goto L43
            int r0 = r6.intValue()
            r4 = 1
            if (r0 == r4) goto L1d
            int r0 = r6.intValue()
            r4 = 2
            if (r0 == r4) goto L1d
            int r0 = r6.intValue()
            r4 = 3
            if (r0 != r4) goto L43
        L1d:
            if (r5 == 0) goto L45
            java.lang.String r0 = X.C658210Pl2.LIZLLL(r5)
            if (r0 == 0) goto L54
            java.io.File r1 = new java.io.File
            r1.<init>(r0)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L54
            android.graphics.Typeface r0 = com.GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(r1)
            android.graphics.Typeface r2 = android.graphics.Typeface.create(r0, r4)
            int r1 = r7.length
        L39:
            if (r3 >= r1) goto L54
            r0 = r7[r3]
            r0.setTypeface(r2)
            int r3 = r3 + 1
            goto L39
        L43:
            r4 = 0
            goto L1d
        L45:
            int r2 = r7.length
        L46:
            if (r3 >= r2) goto L54
            r1 = r7[r3]
            android.graphics.Typeface r0 = android.graphics.Typeface.defaultFromStyle(r4)
            r1.setTypeface(r0)
            int r3 = r3 + 1
            goto L46
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C660860PpJ.LIZIZ(java.lang.String, java.lang.Integer, android.graphics.Paint[]):void");
    }

    public static void LIZJ(C660910PpO attributeStruct, TextPaint paint, TextPaint borderPaint, float f) {
        String strLIZIZ;
        float fLIZ;
        Intrinsics.checkNotNullParameter(attributeStruct, "attributeStruct");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(borderPaint, "borderPaint");
        try {
            paint.setTextSize(attributeStruct.LJ() * f);
            paint.setStyle(Paint.Style.FILL);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setAntiAlias(true);
            C661050Ppc c661050PpcLIZIZ = attributeStruct.LIZIZ();
            if (c661050PpcLIZIZ != null) {
                borderPaint.setStrokeWidth(c661050PpcLIZIZ.LIZIZ() * f);
                borderPaint.setTextSize(attributeStruct.LJ() * f);
                borderPaint.setTextAlign(Paint.Align.CENTER);
                borderPaint.setStyle(Paint.Style.STROKE);
                C661040Ppb c661040PpbLIZ = c661050PpcLIZIZ.LIZ();
                if (c661040PpbLIZ != null) {
                    strLIZIZ = c661040PpbLIZ.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                borderPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ));
                C661040Ppb c661040PpbLIZ2 = c661050PpcLIZIZ.LIZ();
                if (c661040PpbLIZ2 != null) {
                    fLIZ = c661040PpbLIZ2.LIZ();
                } else {
                    fLIZ = 1.0f;
                }
                borderPaint.setAlpha((int) (fLIZ * 255));
                borderPaint.setAntiAlias(true);
            }
            ArrayList<C661040Ppb> arrayListLIZJ = attributeStruct.LIZJ();
            if (arrayListLIZJ != null && !arrayListLIZJ.isEmpty() && arrayListLIZJ.size() == 1) {
                C661040Ppb c661040Ppb = arrayListLIZJ.get(0);
                Intrinsics.checkNotNullExpressionValue(c661040Ppb, "get(...)");
                C661040Ppb c661040Ppb2 = c661040Ppb;
                paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c661040Ppb2.LIZIZ()));
                paint.setAlpha((int) (c661040Ppb2.LIZ() * 255));
            }
            LIZIZ(attributeStruct.LIZLLL(), attributeStruct.LJFF(), paint, borderPaint);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.tem.uti.tem16", "intepai", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
