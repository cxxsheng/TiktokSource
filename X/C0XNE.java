package X;

import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.ScaleDrawable;
import androidx.appcompat.graphics.drawable.DrawableWrapper;
import com.GlobalProxyLancet;

/* renamed from: X.0XNE, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XNE {
    public static final Rect LIZ = new Rect();
    public static final Class<?> LIZIZ;

    static {
        try {
            LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.graphics.Insets");
        } catch (ClassNotFoundException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ(Drawable drawable) {
        if (drawable instanceof DrawableContainer) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState instanceof DrawableContainer.DrawableContainerState) {
                Drawable[] children = ((DrawableContainer.DrawableContainerState) constantState).getChildren();
                for (Drawable drawable2 : children) {
                    if (!LIZ(drawable2)) {
                        return false;
                    }
                }
                return true;
            }
            return true;
        }
        if (drawable instanceof InterfaceC846030X0s) {
            return LIZ(((InterfaceC846030X0s) drawable).LIZIZ());
        }
        if (drawable instanceof DrawableWrapper) {
            return LIZ(((DrawableWrapper) drawable).getWrappedDrawable());
        }
        if (drawable instanceof ScaleDrawable) {
            return LIZ(((android.graphics.drawable.DrawableWrapper) drawable).getDrawable());
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Rect LIZIZ(android.graphics.drawable.Drawable r10) {
        /*
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 29
            if (r1 < r0) goto L20
            android.graphics.Insets r2 = r10.getOpticalInsets()
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            int r0 = r2.left
            r1.left = r0
            int r0 = r2.right
            r1.right = r0
            int r0 = r2.top
            r1.top = r0
            int r0 = r2.bottom
            r1.bottom = r0
            return r1
        L20:
            java.lang.Class<?> r6 = X.C0XNE.LIZIZ
            if (r6 == 0) goto Lac
            android.graphics.drawable.Drawable r4 = androidx.core.graphics.drawable.DrawableCompat.unwrap(r10)     // Catch: java.lang.Exception -> Lac
            java.lang.Class r3 = r4.getClass()     // Catch: java.lang.Exception -> Lac
            java.lang.String r1 = "getOpticalInsets"
            r2 = 0
            java.lang.Class[] r0 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> Lac
            java.lang.reflect.Method r1 = r3.getMethod(r1, r0)     // Catch: java.lang.Exception -> Lac
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> Lac
            java.lang.Object r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r4, r0)     // Catch: java.lang.Exception -> Lac
            if (r5 == 0) goto Lac
            android.graphics.Rect r4 = new android.graphics.Rect     // Catch: java.lang.Exception -> Lac
            r4.<init>()     // Catch: java.lang.Exception -> Lac
            java.lang.reflect.Field[] r3 = r6.getFields()     // Catch: java.lang.Exception -> Lac
            int r2 = r3.length     // Catch: java.lang.Exception -> Lac
            r1 = 0
        L48:
            if (r1 >= r2) goto Lab
            r9 = r3[r1]     // Catch: java.lang.Exception -> Lac
            java.lang.String r10 = r9.getName()     // Catch: java.lang.Exception -> Lac
            int r0 = r10.hashCode()     // Catch: java.lang.Exception -> Lac
            r8 = 3
            r7 = 2
            r6 = 1
            switch(r0) {
                case -1383228885: goto L79;
                case 115029: goto L6f;
                case 3317767: goto L65;
                case 108511772: goto L5b;
                default: goto L5a;
            }     // Catch: java.lang.Exception -> Lac
        L5a:
            goto L82
        L5b:
            java.lang.String r0 = "right"
            boolean r0 = r10.equals(r0)     // Catch: java.lang.Exception -> Lac
            if (r0 == 0) goto L82
            r0 = 2
            goto L85
        L65:
            java.lang.String r0 = "left"
            boolean r0 = r10.equals(r0)     // Catch: java.lang.Exception -> Lac
            if (r0 == 0) goto L82
            r0 = 0
            goto L85
        L6f:
            java.lang.String r0 = "top"
            boolean r0 = r10.equals(r0)     // Catch: java.lang.Exception -> Lac
            if (r0 == 0) goto L82
            r0 = 1
            goto L85
        L79:
            java.lang.String r0 = "bottom"
            boolean r0 = r10.equals(r0)     // Catch: java.lang.Exception -> Lac
            if (r0 == 0) goto L82
            goto L84
        L82:
            r0 = -1
            goto L85
        L84:
            r0 = 3
        L85:
            if (r0 == 0) goto La2
            if (r0 == r6) goto L9b
            if (r0 == r7) goto L94
            if (r0 != r8) goto La8
            int r0 = r9.getInt(r5)     // Catch: java.lang.Exception -> Lac
            r4.bottom = r0     // Catch: java.lang.Exception -> Lac
            goto La8
        L94:
            int r0 = r9.getInt(r5)     // Catch: java.lang.Exception -> Lac
            r4.right = r0     // Catch: java.lang.Exception -> Lac
            goto La8
        L9b:
            int r0 = r9.getInt(r5)     // Catch: java.lang.Exception -> Lac
            r4.top = r0     // Catch: java.lang.Exception -> Lac
            goto La8
        La2:
            int r0 = r9.getInt(r5)     // Catch: java.lang.Exception -> Lac
            r4.left = r0     // Catch: java.lang.Exception -> Lac
        La8:
            int r1 = r1 + 1
            goto L48
        Lab:
            return r4
        Lac:
            android.graphics.Rect r0 = X.C0XNE.LIZ
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0XNE.LIZIZ(android.graphics.drawable.Drawable):android.graphics.Rect");
    }

    public static PorterDuff.Mode LIZJ(int i, PorterDuff.Mode mode) {
        if (i != 3) {
            if (i != 5) {
                if (i != 9) {
                    switch (i) {
                        case 14:
                            return PorterDuff.Mode.MULTIPLY;
                        case 15:
                            return PorterDuff.Mode.SCREEN;
                        case 16:
                            return PorterDuff.Mode.ADD;
                        default:
                            return mode;
                    }
                }
                return PorterDuff.Mode.SRC_ATOP;
            }
            return PorterDuff.Mode.SRC_IN;
        }
        return PorterDuff.Mode.SRC_OVER;
    }
}
