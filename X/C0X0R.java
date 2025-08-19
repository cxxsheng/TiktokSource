package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.style.FontType;
import com.ss.android.ugc.tools.view.style.StyleCentre;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X0R, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X0R {
    public static final void LIZJ(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Typeface typefaceLIZ = StyleCentre.LIZ(FontType.MEDIUM.getFONT_NAME());
        if (typefaceLIZ != null) {
            textView.setTypeface(typefaceLIZ);
        } else {
            textView.setTypeface(textView.getTypeface(), 1);
        }
    }

    public static final Drawable LJ(Drawable drawable, int i) {
        if (drawable == null) {
            return drawable;
        }
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        drawableMutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        return drawableMutate;
    }

    public static final void LJFF(TextView textView, String fontName) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        Typeface typefaceLIZ = StyleCentre.LIZ(fontName);
        if (typefaceLIZ != null) {
            textView.setTypeface(typefaceLIZ);
        }
    }

    public static final Drawable LIZLLL(int i, int i2, Context context) {
        if (context == null || i <= 0) {
            return null;
        }
        return LJ(context.getResources().getDrawable(i), i2);
    }

    public static final GradientDrawable LIZIZ(Context context, AttributeSet attributeSet, boolean z) {
        float dimension;
        boolean z2;
        boolean z3;
        if (context == null) {
            return null;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c24);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e24, R.attr.__res_0x7f040e25, R.attr.__res_0x7f040e26, R.attr.__res_0x7f040e27, R.attr.__res_0x7f040e28, R.attr.__res_0x7f040e29, R.attr.__res_0x7f040e2a, R.attr.__res_0x7f040e2b, R.attr.__res_0x7f040e2c, R.attr.__res_0x7f040e2d, R.attr.__res_0x7f040e2e, R.attr.__res_0x7f040e2f, R.attr.__res_0x7f040e30, R.attr.__res_0x7f040e31, R.attr.__res_0x7f040e32, R.attr.__res_0x7f040e33, R.attr.__res_0x7f040e34, R.attr.__res_0x7f040e35, R.attr.__res_0x7f040e36, R.attr.__res_0x7f040e37, R.attr.__res_0x7f040e38, R.attr.__res_0x7f040e39, R.attr.__res_0x7f040e3a, R.attr.__res_0x7f040e3b, R.attr.__res_0x7f040e3c, R.attr.__res_0x7f040e3d, R.attr.__res_0x7f040e3e, R.attr.__res_0x7f040e3f});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            z2 = typedArrayObtainStyledAttributes.getBoolean(1, false);
            dimension = typedArrayObtainStyledAttributes.getDimension(17, 0.0f);
            z3 = typedArrayObtainStyledAttributes.getBoolean(27, false);
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = typedArrayObtainStyledAttributes.getColor(0, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            z = typedArrayObtainStyledAttributes.getBoolean(2, z);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            dimension = 0.0f;
            z2 = false;
            z3 = false;
        }
        if (!z) {
            return null;
        }
        C0QZ3 c0qz3 = new C0QZ3();
        c0qz3.LIZIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        c0qz3.LJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, 0);
        if (z2) {
            c0qz3.LIZLLL(1);
        } else {
            c0qz3.LIZLLL(0);
            if (z3) {
                c0qz3.LJIIIIZZ = new float[]{dimension, dimension, dimension, dimension, 0.0f, 0.0f, 0.0f, 0.0f};
            } else {
                c0qz3.LIZJ(dimension);
            }
        }
        return c0qz3.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(android.widget.TextView r9, android.util.AttributeSet r10, boolean r11) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r5 = 3
            r4 = 28
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 0
            java.lang.String r2 = "obtainStyledAttributes(...)"
            if (r10 == 0) goto Lf4
            if (r11 == 0) goto Lda
            android.content.Context r1 = r9.getContext()
            int[] r0 = new int[r5]
            r0 = {x00f8: FILL_ARRAY_DATA , data: [2130968918, 2130968919, 2130968920} // fill-array
            android.content.res.TypedArray r0 = r1.obtainStyledAttributes(r10, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            int r8 = r0.getInt(r3, r6)
            r0.recycle()
        L28:
            r7 = 1
            if (r8 == r6) goto Lbc
            com.ss.android.ugc.tools.view.style.StyleCentre r6 = com.ss.android.ugc.tools.view.style.StyleCentre.LIZ
            r6.getClass()
            X.0ijD r1 = com.ss.android.ugc.tools.view.style.StyleCentre.LIZJ
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.tools.view.style.StyleCentre.LIZIZ
            r0 = r0[r3]
            java.lang.Object r0 = r1.getValue(r6, r0)
            X.0Wd2 r0 = (X.InterfaceC831610Wd2) r0
            if (r0 == 0) goto Ld7
            android.graphics.Typeface r0 = r0.getFont(r8)
        L42:
            if (r10 == 0) goto Lb9
            if (r11 == 0) goto L86
            android.content.Context r4 = r9.getContext()
            int[] r1 = new int[r5]
            r1 = {x0102: FILL_ARRAY_DATA , data: [2130968918, 2130968919, 2130968920} // fill-array
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r10, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            r1 = 2
            boolean r6 = r4.getBoolean(r1, r3)
            r4.recycle()
            android.content.Context r4 = r9.getContext()
            int[] r1 = new int[r5]
            r1 = {x010c: FILL_ARRAY_DATA , data: [2130968918, 2130968919, 2130968920} // fill-array
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r10, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            boolean r1 = r4.getBoolean(r7, r3)
            r4.recycle()
        L75:
            if (r0 == 0) goto L80
            if (r6 == 0) goto L7c
            r9.setIncludeFontPadding(r7)
        L7c:
            r9.setTypeface(r0)
        L7f:
            return
        L80:
            if (r1 != 0) goto L7f
            r9.setIncludeFontPadding(r7)
            return
        L86:
            android.content.Context r5 = r9.getContext()
            int[] r1 = new int[r4]
            r1 = {x0116: FILL_ARRAY_DATA , data: [2130972196, 2130972197, 2130972198, 2130972199, 2130972200, 2130972201, 2130972202, 2130972203, 2130972204, 2130972205, 2130972206, 2130972207, 2130972208, 2130972209, 2130972210, 2130972211, 2130972212, 2130972213, 2130972214, 2130972215, 2130972216, 2130972217, 2130972218, 2130972219, 2130972220, 2130972221, 2130972222, 2130972223} // fill-array
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r10, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            r1 = 9
            boolean r6 = r5.getBoolean(r1, r3)
            r5.recycle()
            android.content.Context r5 = r9.getContext()
            int[] r1 = new int[r4]
            r1 = {x0152: FILL_ARRAY_DATA , data: [2130972196, 2130972197, 2130972198, 2130972199, 2130972200, 2130972201, 2130972202, 2130972203, 2130972204, 2130972205, 2130972206, 2130972207, 2130972208, 2130972209, 2130972210, 2130972211, 2130972212, 2130972213, 2130972214, 2130972215, 2130972216, 2130972217, 2130972218, 2130972219, 2130972220, 2130972221, 2130972222, 2130972223} // fill-array
            android.content.res.TypedArray r4 = r5.obtainStyledAttributes(r10, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            r1 = 8
            boolean r1 = r4.getBoolean(r1, r3)
            r4.recycle()
            goto L75
        Lb9:
            if (r0 == 0) goto L7f
            goto L7c
        Lbc:
            com.ss.android.ugc.tools.view.style.StyleCentre r6 = com.ss.android.ugc.tools.view.style.StyleCentre.LIZ
            r6.getClass()
            X.0ijD r1 = com.ss.android.ugc.tools.view.style.StyleCentre.LIZLLL
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.tools.view.style.StyleCentre.LIZIZ
            r0 = r0[r7]
            java.lang.Object r0 = r1.getValue(r6, r0)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto Ld7
            java.lang.Object r0 = r0.invoke()
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
            goto L42
        Ld7:
            r0 = 0
            goto L42
        Lda:
            android.content.Context r1 = r9.getContext()
            int[] r0 = new int[r4]
            r0 = {x018e: FILL_ARRAY_DATA , data: [2130972196, 2130972197, 2130972198, 2130972199, 2130972200, 2130972201, 2130972202, 2130972203, 2130972204, 2130972205, 2130972206, 2130972207, 2130972208, 2130972209, 2130972210, 2130972211, 2130972212, 2130972213, 2130972214, 2130972215, 2130972216, 2130972217, 2130972218, 2130972219, 2130972220, 2130972221, 2130972222, 2130972223} // fill-array
            android.content.res.TypedArray r1 = r1.obtainStyledAttributes(r10, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r0 = 7
            int r8 = r1.getInt(r0, r6)
            r1.recycle()
            goto L28
        Lf4:
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0X0R.LIZ(android.widget.TextView, android.util.AttributeSet, boolean):void");
    }
}
