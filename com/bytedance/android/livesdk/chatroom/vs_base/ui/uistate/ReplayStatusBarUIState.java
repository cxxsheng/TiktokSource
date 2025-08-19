package com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate;

import X.AbstractC1711206gF;
import X.AnonymousClass0701;
import X.C071K;
import X.C1503405np;
import X.C1505605oB;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayStatusBarUIState extends AbstractC1711206gF {
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIILLIIL(androidx.fragment.app.FragmentActivity r7, boolean r8) {
        /*
            r6 = 2
            r5 = 0
            r1 = 1
            if (r8 != 0) goto L59
            boolean r0 = X.C1503405np.LIZJ()
            if (r0 == 0) goto L48
            r4 = 2
        Lc:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "statusBarType:statusBarType:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r3 = ",landscapeScreen:"
            r1.append(r3)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "ReplayStatusBarUIState"
            com.bytedance.android.live.core.log.ALogger.d(r2, r0)
            if (r4 == 0) goto L2d
            if (r4 != r6) goto L2e
        L2d:
            r5 = 1
        L2e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "needShowStatusBar:needShow:"
            r1.append(r0)
            r1.append(r5)
            r1.append(r3)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.d(r2, r0)
            return r5
        L48:
            boolean r0 = X.C1503405np.LIZIZ
            if (r0 == 0) goto L52
            boolean r0 = X.C1503405np.LIZJ
            if (r0 == 0) goto L52
        L50:
            r4 = 0
            goto Lc
        L52:
            boolean r0 = com.bytedance.android.live.core.utils.DigHoleScreenUtil.LIZIZ(r7, r1, r5)
            if (r0 == 0) goto L59
            goto L50
        L59:
            r4 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayStatusBarUIState.LJIILLIIL(androidx.fragment.app.FragmentActivity, boolean):boolean");
    }

    public static void LJIILL(FragmentActivity fragmentActivity, Window window, boolean z) {
        int i;
        Window window2;
        if (LJIILLIIL(fragmentActivity, z)) {
            try {
                C1505605oB.LIZLLL(fragmentActivity);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vs_.ui.uis.rep32", "chastabarvis1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (window != null) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                if (C1503405np.LIZJ() && !AnonymousClass0701.LIZLLL().isSaas()) {
                    int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window));
                    C071K.LIZJ.LIZ();
                    i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 1024;
                } else {
                    int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window));
                    C071K.LIZJ.LIZ();
                    i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility2 & (-1025);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i);
            }
            if (AnonymousClass0701.LIZLLL().isSaas()) {
                ALogger.d("ReplayStatusBarUIState", "changeStatusBarVisibility:clearFlags FLAG_FULLSCREEN");
                if (window != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                    return;
                }
                return;
            }
            return;
        }
        if (fragmentActivity == null) {
            window2 = null;
        } else {
            try {
                window2 = fragmentActivity.getWindow();
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.li.ch.vs_.ui.uis.rep32", "chastabarvis1", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        C1505605oB.LIZJ(window2);
        if (AnonymousClass0701.LIZLLL().isSaas()) {
            ALogger.d("ReplayStatusBarUIState", "changeStatusBarVisibility:setFlags FLAG_FULLSCREEN");
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
            }
        }
    }

    public final int LJIIZILJ(Context context, DataCenter dataCenter, boolean z) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        int iValueOf = 0;
        Integer num = (Integer) dataCenter.get("interaction_layer_margin_top", (String) 0);
        boolean z2 = C1503405np.LIZIZ;
        if (z2 && C1503405np.LIZJ) {
            if (C1503405np.LIZJ() && (!LJII() || !z)) {
                if (context == null || !(context instanceof Activity) || !OrientationUtils.LJIIIIZZ((Activity) context) || (iLIZ = C1503405np.LIZLLL) <= 0) {
                    iLIZ = C1503405np.LIZ(context);
                    C1503405np.LIZLLL = iLIZ;
                }
                iValueOf = Integer.valueOf(iLIZ);
            }
            num = iValueOf;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("topMargin:topMargin:");
        sb.append(num);
        sb.append(",landscapeScreen:");
        sb.append(z);
        sb.append(",isStatusBarTransparent:");
        sb.append(C1503405np.LIZJ());
        sb.append(",STATUS_BAR_ADAPT_ENABLE:");
        sb.append(z2);
        sb.append(",JUMP_FROM_LIVE_PLAY_ACTIVITY:");
        sb.append(C1503405np.LIZJ);
        ALogger.d("ReplayStatusBarUIState", StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(num);
        return num.intValue();
    }
}
