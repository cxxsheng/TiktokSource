package X;

import android.content.res.TypedArray;

/* renamed from: X.1CM1, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CM1 {
    public final TypedArray LIZ;
    public final TypedArray LIZIZ;

    public C1CM1(TypedArray typedArray, TypedArray typedArray2) {
        this.LIZ = typedArray;
        this.LIZIZ = typedArray2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.res.TypedArray r7, android.content.res.TypedArray r8, android.graphics.drawable.StateListDrawable r9, int r10, int r11) {
        /*
            r6 = -1
            int r5 = r8.getColor(r10, r6)     // Catch: java.lang.Exception -> Le
            if (r5 != r6) goto Lc
            android.graphics.drawable.Drawable r4 = r8.getDrawable(r10)     // Catch: java.lang.Exception -> L11
            goto L21
        Lc:
            r4 = 0
            goto L21
        Le:
            r4 = move-exception
            r5 = -1
            goto L12
        L11:
            r4 = move-exception
        L12:
            java.lang.String r3 = "c.s.a.u.exv.dra12.sel21"
            java.lang.String r2 = "sesel9dra1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            android.graphics.drawable.Drawable r4 = r8.getDrawable(r10)
        L21:
            r3 = 0
            r2 = 1
            if (r4 != 0) goto L36
            if (r5 == r6) goto L4f
            android.graphics.drawable.GradientDrawable r1 = X.C1CM2.LIZ(r7)
            r1.setColor(r5)
            int[] r0 = new int[r2]
            r0[r3] = r11
            r9.addState(r0, r1)
            return
        L36:
            boolean r0 = r4 instanceof android.graphics.drawable.ColorDrawable
            if (r0 == 0) goto L4f
            android.graphics.drawable.GradientDrawable r1 = X.C1CM2.LIZ(r7)
            android.graphics.drawable.ColorDrawable r4 = (android.graphics.drawable.ColorDrawable) r4
            int r0 = r4.getColor()
            r1.setColor(r0)
            int[] r0 = new int[r2]
            r0[r3] = r11
            r9.addState(r0, r1)
            return
        L4f:
            int[] r0 = new int[r2]
            r0[r3] = r11
            r9.addState(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CM1.LIZ(android.content.res.TypedArray, android.content.res.TypedArray, android.graphics.drawable.StateListDrawable, int, int):void");
    }
}
