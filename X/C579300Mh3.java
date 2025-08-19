package X;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;

/* renamed from: X.0Mh3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579300Mh3 {
    public static final C579300Mh3 LIZ = new C579300Mh3();
    public static final int[] LIZIZ = new int[2];

    public static boolean LIZ(int i, int i2, View view) {
        if (view == null) {
            return false;
        }
        int[] iArr = LIZIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        int width = view.getWidth();
        int height = view.getHeight();
        if (i < i3 || i > i3 + width || i2 < i4 || i2 > i4 + height) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(View view, int i, int i2, float f, float f2, Rect rect) {
        int i3;
        int i4;
        int i5;
        int i6;
        if (view == null) {
            return false;
        }
        if (SettingsManager.getInstance().getBooleanValue("im_focus_clear_judge", true)) {
            int width = view.getWidth();
            if (rect != null) {
                i3 = rect.left;
            } else {
                i3 = 0;
            }
            int iAbs = width + Math.abs(i3);
            if (rect != null) {
                i4 = rect.right;
            } else {
                i4 = 0;
            }
            int iAbs2 = iAbs + Math.abs(i4);
            int height = view.getHeight();
            if (rect != null) {
                i5 = rect.top;
            } else {
                i5 = 0;
            }
            int iAbs3 = height + Math.abs(i5);
            if (rect != null) {
                i6 = rect.bottom;
            } else {
                i6 = 0;
            }
            int iAbs4 = iAbs3 + Math.abs(i6);
            if (f < 0.0f || f > iAbs2 || f2 < 0.0f || f2 > iAbs4) {
                return false;
            }
            return true;
        }
        return LIZ(i, i2, view);
    }
}
