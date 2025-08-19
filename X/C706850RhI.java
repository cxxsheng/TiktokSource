package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RhI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706850RhI implements InterfaceC726820SWf {
    public static final C706850RhI LIZ = new C706850RhI();
    public static final Keva LIZIZ;
    public static final Context LIZJ;

    public final synchronized int LJI() {
        return LIZIZ.getInt("key_teen_navibar_height", -1);
    }

    public final synchronized int LJII() {
        return LIZIZ.getInt("key_teen_adapt_plan", 0);
    }

    static {
        Keva repo = Keva.getRepo("teen_screen_adapt_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZIZ = repo;
        LIZJ = AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // X.InterfaceC726820SWf
    public final int LIZIZ() {
        int iLJIIIIZZ = LJIIIIZZ(null);
        int iLJII = LJII();
        if (iLJII != 1 && iLJII != 2 && iLJII != 4 && iLJII != 5) {
            return 0;
        }
        return iLJIIIIZZ;
    }

    @Override // X.InterfaceC726820SWf
    public final int LIZLLL() {
        int iLJIILIIL = C706770RhA.LJIILIIL(LIZJ);
        int iLJII = LJII();
        if (iLJII != 1 && iLJII != 6 && iLJII != 3 && iLJII != 4) {
            return 0;
        }
        return iLJIILIIL;
    }

    @Override // X.InterfaceC726820SWf
    public final boolean LJ() {
        if (LJII() == 1 || LJII() == 3 || LJII() == 4 || LJII() == 6) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC726820SWf
    public final int getBottomMargin() {
        int iLJIIIIZZ = LJIIIIZZ(null);
        int iLJII = LJII();
        if (iLJII != 1 && iLJII != 2) {
            if (iLJII != 4 && iLJII != 5) {
                if (iLJII != 6 && iLJII != 7) {
                    return 0;
                }
                return LJI();
            }
            return iLJIIIIZZ + LJI();
        }
        return iLJIIIIZZ;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // X.InterfaceC726820SWf
    public final int LIZ() {
        int iLJIIIIZZ = LJIIIIZZ(null);
        Context context = LIZJ;
        int iLJIILIIL = C706770RhA.LJIILIIL(context);
        int iLIZJ = C706770RhA.LIZJ(context);
        switch (LJII()) {
            case 1:
                iLIZJ -= iLJIILIIL;
                return iLIZJ - iLJIIIIZZ;
            case 2:
                return iLIZJ - iLJIIIIZZ;
            case 3:
                return iLIZJ - iLJIILIIL;
            case 4:
                iLIZJ -= LJI();
                iLIZJ -= iLJIILIIL;
                return iLIZJ - iLJIIIIZZ;
            case 5:
                iLIZJ -= LJI();
                return iLIZJ - iLJIIIIZZ;
            case 6:
                iLIZJ -= LJI();
                return iLIZJ - iLJIILIIL;
            case 7:
                if (iLIZJ * 9 > C706770RhA.LJIIIZ(context) * 16) {
                    iLJIIIIZZ = LJI();
                    return iLIZJ - iLJIIIIZZ;
                }
                return iLIZJ;
            default:
                return iLIZJ;
        }
    }

    public final int LJIIIIZZ(Context context) {
        return (int) LIZJ.getResources().getDimension(R.dimen.__res_0x7f070a87);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJFF(int r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            android.content.Context r0 = X.C706850RhI.LIZJ     // Catch: java.lang.Throwable -> L98
            int r7 = X.C706770RhA.LIZJ(r0)     // Catch: java.lang.Throwable -> L98
            int r6 = X.C706770RhA.LJIIIZ(r0)     // Catch: java.lang.Throwable -> L98
            int r5 = X.C706770RhA.LJIILIIL(r0)     // Catch: java.lang.Throwable -> L98
            r0 = 0
            int r8 = r9.LJIIIIZZ(r0)     // Catch: java.lang.Throwable -> L98
            int r0 = r6 * 16
            int r4 = r0 / 9
            r3 = 4
            if (r10 != 0) goto L37
            int r1 = r7 - r5
            int r0 = r1 - r8
            if (r4 > r0) goto L23
            r4 = 1
            goto L55
        L23:
            if (r4 > r1) goto L2d
            int r0 = r7 - r8
            if (r4 > r0) goto L2d
            if (r5 >= r8) goto L35
        L2b:
            r4 = 2
            goto L55
        L2d:
            int r0 = r7 - r8
            if (r4 <= r0) goto L2b
            if (r4 <= r1) goto L35
            r4 = 0
            goto L55
        L35:
            r4 = 3
            goto L55
        L37:
            int r2 = r7 - r10
            if (r4 >= r2) goto L54
            int r1 = r2 - r5
            int r0 = r1 - r8
            if (r4 > r0) goto L43
            r4 = 4
            goto L55
        L43:
            if (r4 > r1) goto L4d
            int r0 = r2 - r8
            if (r4 > r0) goto L4d
            if (r5 >= r8) goto L52
        L4b:
            r4 = 5
            goto L55
        L4d:
            int r2 = r2 - r8
            if (r4 <= r2) goto L4b
            if (r4 > r1) goto L54
        L52:
            r4 = 6
            goto L55
        L54:
            r4 = 7
        L55:
            java.lang.String r2 = "TeenScreenAdapt"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L98
            java.lang.String r0 = "FullScreen plan="
            r1.append(r0)     // Catch: java.lang.Throwable -> L98
            r1.append(r4)     // Catch: java.lang.Throwable -> L98
            java.lang.String r0 = ",screenHeight="
            r1.append(r0)     // Catch: java.lang.Throwable -> L98
            r1.append(r7)     // Catch: java.lang.Throwable -> L98
            java.lang.String r0 = ",screenWidth="
            r1.append(r0)     // Catch: java.lang.Throwable -> L98
            r1.append(r6)     // Catch: java.lang.Throwable -> L98
            java.lang.String r0 = ",statusBarHeight="
            r1.append(r0)     // Catch: java.lang.Throwable -> L98
            r1.append(r5)     // Catch: java.lang.Throwable -> L98
            java.lang.String r0 = ",naviBarHeight="
            r1.append(r0)     // Catch: java.lang.Throwable -> L98
            r1.append(r10)     // Catch: java.lang.Throwable -> L98
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L98
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r3, r2, r0)     // Catch: java.lang.Throwable -> L98
            com.bytedance.keva.Keva r1 = X.C706850RhI.LIZIZ     // Catch: java.lang.Throwable -> L98
            java.lang.String r0 = "key_teen_adapt_plan"
            r1.storeInt(r0, r4)     // Catch: java.lang.Throwable -> L98
            java.lang.String r0 = "key_teen_navibar_height"
            r1.storeInt(r0, r10)     // Catch: java.lang.Throwable -> L98
            monitor-exit(r9)
            return
        L98:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C706850RhI.LJFF(int):void");
    }

    @Override // X.InterfaceC726820SWf
    public final void LIZJ(int i, int i2, View view) {
        int iLIZLLL;
        if (view != null && i != 0 && i2 != 0) {
            Context context = LIZJ;
            int iLIZJ = C706770RhA.LIZJ(context);
            int iLJIIIZ = C706770RhA.LJIIIZ(context);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (iLIZJ * 9 > iLJIIIZ * 16) {
                iLIZLLL = LIZLLL();
                iLIZJ = LIZ();
            } else {
                iLIZLLL = 0;
            }
            if (C706770RhA.LJIILL(i, i2)) {
                layoutParams.height = iLIZJ;
                layoutParams.topMargin = iLIZLLL;
                layoutParams.width = (iLIZJ * i) / i2;
                layoutParams.leftMargin = (C706770RhA.LJIIIZ(context) - layoutParams.width) / 2;
            } else {
                layoutParams.width = iLJIIIZ;
                int i3 = (iLJIIIZ * i2) / i;
                layoutParams.height = i3;
                int i4 = iLIZLLL + ((iLIZJ - i3) / 2);
                layoutParams.topMargin = i4;
                if (i4 < 0) {
                    i4 = 0;
                }
                layoutParams.topMargin = i4;
                layoutParams.leftMargin = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surfaceView height:");
            sb.append(layoutParams.height);
            sb.append(", width:");
            sb.append(layoutParams.width);
            sb.append(",plan=");
            sb.append(LJII());
            sb.append(" videoWidth：");
            sb.append(i);
            sb.append(" x ");
            sb.append(i2);
            sb.append(", topMargin=");
            sb.append(layoutParams.topMargin);
            CrashlyticsWrapper.log(4, "TeenScreenAdapt", StringBuilderCache.release(sb));
            layoutParams.setMarginStart(layoutParams.leftMargin);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }
}
