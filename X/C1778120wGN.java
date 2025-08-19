package X;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wGN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778120wGN {
    public static final C1778150wGQ LIZ = new C1778150wGQ();

    public static C1778130wGO LIZ(View view) {
        C1778140wGP c1778140wGP = new C1778140wGP();
        C1778130wGO c1778130wGO = new C1778130wGO();
        if (view == null) {
            c1778130wGO.LIZJ = 1;
            c1778130wGO.LIZLLL = "view is null.";
            c1778130wGO.LIZ = 3;
            return c1778130wGO;
        }
        Context context = view.getContext();
        if (context != null && context.getResources() != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width > 0 && height > 0) {
                if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                    c1778130wGO.LIZJ = 2;
                    c1778130wGO.LIZLLL = "current thread is not main thread.";
                    c1778130wGO.LIZ = 3;
                    return c1778130wGO;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    LIZIZ(view, c1778140wGP, c1778130wGO);
                    return c1778130wGO;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.webx.blankdetect.bla6", "getDetectorResultInner", "java/lang/Throwable", ProfileManager.VERSION);
                    c1778130wGO.LIZJ = 4;
                    c1778130wGO.LIZLLL = th.getMessage();
                    c1778130wGO.LIZ = 3;
                    c1778130wGO.LIZIZ = System.currentTimeMillis() - jCurrentTimeMillis;
                    return c1778130wGO;
                }
            }
            c1778130wGO.LIZJ = 4;
            c1778130wGO.LIZLLL = "width and height must be > 0";
            c1778130wGO.LIZ = 3;
            return c1778130wGO;
        }
        c1778130wGO.LIZJ = 4;
        c1778130wGO.LIZLLL = "context or context.getResources is null";
        c1778130wGO.LIZ = 3;
        return c1778130wGO;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(1:5)|6|(1:17)(4:14|(0)(4:20|(1:26)|27|(2:30|(2:45|46)(5:33|(1:35)|36|(2:37|(1:39)(2:51|45))|46)))|47|48)|49|18|(0)(1:44)|47|48) */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d4, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d5, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.webx.blankdetect.scr.FastScreenShot", "newBitmap", "java/lang/OutOfMemoryError", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e A[PHI: r4 r10
      0x005e: PHI (r4v3 boolean) = (r4v1 boolean), (r4v4 boolean) binds: [B:19:0x005c, B:15:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r10v1 android.graphics.Bitmap) = (r10v0 android.graphics.Bitmap), (r10v2 android.graphics.Bitmap) binds: [B:19:0x005c, B:15:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.view.View r15, X.C1778140wGP r16, X.C1778130wGO r17) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1778120wGN.LIZIZ(android.view.View, X.0wGP, X.0wGO):void");
    }
}
