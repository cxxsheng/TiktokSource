package com.bytedance.android.ec.opt.prerender;

import android.content.Context;
import android.graphics.Point;
import com.GlobalProxyLancet;

/* loaded from: classes7.dex */
public class ECDisplayUtils {
    public static ScreenType LIZ = ScreenType.UNKNOWN;
    public static volatile Point[] LIZIZ = new Point[2];

    public enum ScreenType {
        FULL_SCREEN,
        NORMAL_SCREEN,
        UNKNOWN
    }

    public static int getStatusBarHeight(Context context) {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            return context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    public static boolean isLandscape(Context context) {
        if (context == null || context.getResources().getConfiguration().orientation != 2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (com.bytedance.android.ec.opt.prerender.ECDisplayUtils.LIZIZ[r4] != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        r0 = (android.view.WindowManager) r7.getSystemService("window");
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if (r0 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        return r7.getResources().getDisplayMetrics().heightPixels;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        if (com.bytedance.android.ec.opt.prerender.ECDisplayUtils.LIZ == com.bytedance.android.ec.opt.prerender.ECDisplayUtils.ScreenType.FULL_SCREEN) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        r0 = r0.getDefaultDisplay();
        r1 = new android.graphics.Point();
        r0.getRealSize(r1);
        com.bytedance.android.ec.opt.prerender.ECDisplayUtils.LIZIZ[r4] = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008d, code lost:
    
        return com.bytedance.android.ec.opt.prerender.ECDisplayUtils.LIZIZ[r4].y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008e, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0090, code lost:
    
        if (r7 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009c, code lost:
    
        return r7.getResources().getDisplayMetrics().heightPixels;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000e, code lost:
    
        if (com.bytedance.android.ec.opt.prerender.ECDisplayUtils.LIZ == com.bytedance.android.ec.opt.prerender.ECDisplayUtils.ScreenType.FULL_SCREEN) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0010, code lost:
    
        if (r7 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (r7.getResources().getConfiguration().orientation == 1) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        r4 = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getFullActivityHeight(android.content.Context r7) {
        /*
            com.bytedance.android.ec.opt.prerender.ECDisplayUtils$ScreenType r0 = com.bytedance.android.ec.opt.prerender.ECDisplayUtils.LIZ
            com.bytedance.android.ec.opt.prerender.ECDisplayUtils$ScreenType r6 = com.bytedance.android.ec.opt.prerender.ECDisplayUtils.ScreenType.UNKNOWN
            java.lang.String r5 = "window"
            r4 = 0
            r3 = 1
            if (r0 == r6) goto L38
            com.bytedance.android.ec.opt.prerender.ECDisplayUtils$ScreenType r1 = com.bytedance.android.ec.opt.prerender.ECDisplayUtils.LIZ
            com.bytedance.android.ec.opt.prerender.ECDisplayUtils$ScreenType r0 = com.bytedance.android.ec.opt.prerender.ECDisplayUtils.ScreenType.FULL_SCREEN
            if (r1 != r0) goto L90
        L10:
            if (r7 == 0) goto L8e
            android.content.res.Resources r0 = r7.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.orientation
            if (r0 == r3) goto L1f
            r4 = 1
        L1f:
            android.graphics.Point[] r0 = com.bytedance.android.ec.opt.prerender.ECDisplayUtils.LIZIZ
            r0 = r0[r4]
            if (r0 != 0) goto L87
            java.lang.Object r0 = r7.getSystemService(r5)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            if (r0 != 0) goto L77
            android.content.res.Resources r0 = r7.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.heightPixels
            return r0
        L38:
            if (r7 == 0) goto L62
            java.lang.Object r0 = r7.getSystemService(r5)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            if (r0 == 0) goto L62
            android.view.Display r1 = r0.getDefaultDisplay()
            android.graphics.Point r0 = new android.graphics.Point
            r0.<init>()
            r1.getRealSize(r0)
            int r2 = r0.x
            int r1 = r0.y
            if (r2 >= r1) goto L74
            float r0 = (float) r2
            float r1 = (float) r1
        L56:
            float r1 = r1 / r0
            r0 = 1073490166(0x3ffc28f6, float:1.97)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L71
            com.bytedance.android.ec.opt.prerender.ECDisplayUtils$ScreenType r0 = com.bytedance.android.ec.opt.prerender.ECDisplayUtils.ScreenType.FULL_SCREEN
        L60:
            com.bytedance.android.ec.opt.prerender.ECDisplayUtils.LIZ = r0
        L62:
            com.bytedance.android.ec.opt.prerender.ECDisplayUtils$ScreenType r0 = com.bytedance.android.ec.opt.prerender.ECDisplayUtils.LIZ
            if (r0 != r6) goto L6a
            com.bytedance.android.ec.opt.prerender.ECDisplayUtils$ScreenType r0 = com.bytedance.android.ec.opt.prerender.ECDisplayUtils.ScreenType.NORMAL_SCREEN
            com.bytedance.android.ec.opt.prerender.ECDisplayUtils.LIZ = r0
        L6a:
            com.bytedance.android.ec.opt.prerender.ECDisplayUtils$ScreenType r1 = com.bytedance.android.ec.opt.prerender.ECDisplayUtils.LIZ
            com.bytedance.android.ec.opt.prerender.ECDisplayUtils$ScreenType r0 = com.bytedance.android.ec.opt.prerender.ECDisplayUtils.ScreenType.FULL_SCREEN
            if (r1 != r0) goto L90
            goto L10
        L71:
            com.bytedance.android.ec.opt.prerender.ECDisplayUtils$ScreenType r0 = com.bytedance.android.ec.opt.prerender.ECDisplayUtils.ScreenType.NORMAL_SCREEN
            goto L60
        L74:
            float r0 = (float) r1
            float r1 = (float) r2
            goto L56
        L77:
            android.view.Display r0 = r0.getDefaultDisplay()
            android.graphics.Point r1 = new android.graphics.Point
            r1.<init>()
            r0.getRealSize(r1)
            android.graphics.Point[] r0 = com.bytedance.android.ec.opt.prerender.ECDisplayUtils.LIZIZ
            r0[r4] = r1
        L87:
            android.graphics.Point[] r0 = com.bytedance.android.ec.opt.prerender.ECDisplayUtils.LIZIZ
            r0 = r0[r4]
            int r0 = r0.y
            return r0
        L8e:
            r0 = 0
            return r0
        L90:
            if (r7 == 0) goto L9c
            android.content.res.Resources r0 = r7.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r4 = r0.heightPixels
        L9c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.opt.prerender.ECDisplayUtils.getFullActivityHeight(android.content.Context):int");
    }
}
