package X;

/* renamed from: X.1CM0, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CM0 {
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r8, android.util.AttributeSet r9, android.view.View r10) {
        /*
            r0 = 41
            int[] r0 = new int[r0]
            r0 = {x00f4: FILL_ARRAY_DATA , data: [2130969109, 2130969112, 2130969114, 2130969115, 2130969116, 2130969117, 2130969118, 2130969120, 2130969125, 2130969127, 2130969128, 2130969129, 2130969130, 2130969131, 2130969132, 2130969133, 2130969134, 2130969135, 2130969136, 2130969137, 2130969138, 2130969139, 2130969142, 2130969144, 2130969145, 2130969147, 2130969149, 2130969150, 2130969153, 2130969180, 2130969181, 2130969182, 2130969185, 2130969186, 2130969187, 2130969191, 2130969196, 2130969205, 2130969230, 2130969235, 2130969243} // fill-array
            android.content.res.TypedArray r6 = r8.obtainStyledAttributes(r9, r0)
            r0 = 2
            int[] r0 = new int[r0]
            r0 = {x014a: FILL_ARRAY_DATA , data: [2130969140, 2130969245} // fill-array
            android.content.res.TypedArray r5 = r8.obtainStyledAttributes(r9, r0)
            r0 = 16
            int[] r0 = new int[r0]
            r0 = {x0152: FILL_ARRAY_DATA , data: [2130969108, 2130969111, 2130969119, 2130969122, 2130969123, 2130969124, 2130969141, 2130969146, 2130969188, 2130969194, 2130969200, 2130969208, 2130969210, 2130969211, 2130969234, 2130969239} // fill-array
            android.content.res.TypedArray r4 = r8.obtainStyledAttributes(r9, r0)
            r0 = 12
            int[] r0 = new int[r0]
            r0 = {x0176: FILL_ARRAY_DATA , data: [2130969110, 2130969113, 2130969121, 2130969126, 2130969143, 2130969148, 2130969192, 2130969198, 2130969206, 2130969232, 2130969236, 2130969244} // fill-array
            android.content.res.TypedArray r9 = r8.obtainStyledAttributes(r9, r0)
            int r0 = r6.getIndexCount()     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            if (r0 != 0) goto L61
            int r0 = r4.getIndexCount()     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            if (r0 != 0) goto L61
            int r0 = r5.getIndexCount()     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            if (r0 != 0) goto L61
            int r0 = r9.getIndexCount()     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            goto L52
        L42:
            r7 = move-exception
            java.lang.String r3 = "c.s.a.u.exv.AttributeInject"
            java.lang.String r2 = "injectBackground"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Le5
            X.C559630LqQ.LJ(r7)     // Catch: java.lang.Throwable -> Le5
            goto L54
        L52:
            if (r0 != 0) goto L61
        L54:
            r6.recycle()
            r5.recycle()
            r4.recycle()
            r9.recycle()
            return
        L61:
            int r0 = r4.getIndexCount()     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            r8 = 0
            r7 = 1
            if (r0 <= 0) goto L8a
            android.graphics.drawable.StateListDrawable r1 = X.C1CM2.LIZJ(r6, r4)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            r10.setClickable(r7)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            boolean r0 = r10 instanceof android.widget.RadioButton     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            if (r0 == 0) goto L7b
            r0 = r10
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            r0.setButtonDrawable(r1)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            goto L9e
        L7b:
            boolean r0 = r10 instanceof android.widget.CheckBox     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            if (r0 == 0) goto L86
            r0 = r10
            android.widget.CheckBox r0 = (android.widget.CheckBox) r0     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            r0.setButtonDrawable(r1)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            goto L9e
        L86:
            r10.setBackground(r1)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            goto L9e
        L8a:
            int r0 = r5.getIndexCount()     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            if (r0 <= 0) goto La1
            android.graphics.drawable.GradientDrawable r8 = X.C1CM2.LIZ(r6)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            android.graphics.drawable.StateListDrawable r1 = X.C1CM2.LIZIZ(r8, r6, r5)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            r10.setClickable(r7)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            r10.setBackground(r1)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
        L9e:
            r0 = r8
            r8 = r1
            goto La8
        La1:
            android.graphics.drawable.GradientDrawable r0 = X.C1CM2.LIZ(r6)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            r10.setBackground(r0)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
        La8:
            boolean r1 = r10 instanceof android.widget.TextView     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            if (r1 == 0) goto Lbc
            int r1 = r9.getIndexCount()     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            if (r1 <= 0) goto Lbc
            r2 = r10
            android.widget.TextView r2 = (android.widget.TextView) r2     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            android.content.res.ColorStateList r1 = X.C1CM2.LIZLLL(r9)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            r2.setTextColor(r1)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
        Lbc:
            r1 = 24
            r3 = 0
            boolean r1 = r6.getBoolean(r1, r3)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            if (r1 == 0) goto L54
            r2 = 23
            boolean r1 = r6.hasValue(r2)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            if (r1 == 0) goto L54
            int r2 = r6.getColor(r2, r3)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            if (r8 != 0) goto Ld4
            r8 = r0
        Ld4:
            android.graphics.drawable.RippleDrawable r1 = new android.graphics.drawable.RippleDrawable     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r2)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            r1.<init>(r0, r8, r8)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            r10.setClickable(r7)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            r10.setBackground(r1)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> Le5
            goto L54
        Le5:
            r0 = move-exception
            r6.recycle()
            r5.recycle()
            r4.recycle()
            r9.recycle()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CM0.LIZ(android.content.Context, android.util.AttributeSet, android.view.View):void");
    }
}
