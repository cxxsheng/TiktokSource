package X;

import android.app.Activity;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.13Lq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20037913Lq {
    public static float[] LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static long LJ;

    public static void LIZ() {
        Activity topActivity;
        Display defaultDisplay;
        int iMaxOrThrow;
        if (System.currentTimeMillis() - LJ < 1000 || (topActivity = ActivityStack.getTopActivity()) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            defaultDisplay = topActivity.getDisplay();
        } else {
            WindowManager windowManager = topActivity.getWindowManager();
            if (windowManager != null) {
                defaultDisplay = windowManager.getDefaultDisplay();
            } else {
                return;
            }
        }
        if (defaultDisplay != null) {
            LJ = System.currentTimeMillis();
            int iIdentityHashCode = System.identityHashCode(defaultDisplay);
            if (iIdentityHashCode == LIZIZ) {
                return;
            }
            LIZIZ = iIdentityHashCode;
            defaultDisplay.getRefreshRate();
            defaultDisplay.getSupportedModes();
            float[] supportedRefreshRates = defaultDisplay.getSupportedRefreshRates();
            LIZ = supportedRefreshRates;
            int iMinOrThrow = 0;
            if (supportedRefreshRates != null) {
                iMaxOrThrow = (int) ArraysKt___ArraysKt.maxOrThrow(supportedRefreshRates);
            } else {
                iMaxOrThrow = 0;
            }
            LIZJ = iMaxOrThrow;
            float[] fArr = LIZ;
            if (fArr != null) {
                iMinOrThrow = (int) ArraysKt___ArraysKt.minOrThrow(fArr);
            }
            LIZLLL = iMinOrThrow;
        }
    }
}
