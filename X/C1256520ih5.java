package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ih5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256520ih5 {
    public static boolean LIZ = true;
    public static String LIZIZ = null;
    public static volatile boolean LIZJ = false;
    public static volatile boolean LIZLLL = false;
    public static boolean LJ = false;
    public static boolean LJFF = true;
    public static boolean LJI = true;
    public static Aweme LJIIIIZZ;
    public static final Object LJII = new Object();
    public static boolean LJIIIZ = true;

    public static final boolean LIZIZ(int i) {
        if (ABManager.getInstance().getIntValue(true, "cold_boot_player_session_create_experiment", 31744, 0) == i) {
            return true;
        }
        return false;
    }

    public static final boolean LIZ(String str) {
        boolean zEquals;
        LJ = true;
        String str2 = LIZIZ;
        if (str2 != null) {
            zEquals = str2.equals(str);
        } else {
            zEquals = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is cold boot prerender video : ");
        sb.append(zEquals);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZIZ = null;
        return zEquals;
    }

    public static final void LIZJ(final Aweme aweme) {
        if (!PlayerSettingCenter.INSTANCE.getCOLD_BOOT_VIDEO_PRERENDER_WAIT_AFTER_LAUNCH()) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LLFF(aweme);
        } else if (LIZJ) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LLFF(aweme);
        } else {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0ih4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object obj = C1256520ih5.LJII;
                    Aweme aweme2 = aweme;
                    synchronized (obj) {
                        try {
                            try {
                                if (!C1256520ih5.LIZJ) {
                                    obj.wait(PageSessionHandleDelay.DEFAULT);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.leg.ColdBootVideoOptKt$tryPrerenderAfterLaunch$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        } finally {
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LLFF(aweme2);
                        }
                    }
                }
            });
        }
    }

    public static final void LIZLLL(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        if (PlayerSettingCenter.INSTANCE.getORIGIN_SPLASH_AD_PRERENDER_AFTER_LAUNCH() >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("save splash ad ");
            sb.append(aweme);
            sb.append(" for prerender");
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            LJIIIIZZ = aweme;
        }
        if (!C197200id.LIZ) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("try prerender origin splash ad : ");
        sb2.append(aweme.getAid());
        String msg2 = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(msg2, "msg");
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LLFF(aweme);
    }
}
