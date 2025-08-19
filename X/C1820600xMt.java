package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.impl.settings.IMAVShowFeedbackPageSetting;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0xMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820600xMt {
    public String LIZIZ;
    public int LIZLLL;
    public int LIZ = C1815710xF0.LIZJ.LIZ().getInt("xr_feedback_random_num", -1);
    public long LIZJ = -1;

    public final void LIZJ() {
        IMAVShowFeedbackPageSetting.LIZ.getClass();
        int iRandom = RangesKt___RangesKt.random(RangesKt___RangesKt.until(0, ((C1820610xMu) IMAVShowFeedbackPageSetting.LIZJ.getValue()).LJ()), Random.Default);
        this.LIZ = iRandom;
        C1815710xF0.LIZJ.LIZ().LIZ(Integer.valueOf(iRandom), "xr_feedback_random_num");
    }

    public final boolean LIZ(final long j, final C1814430xCw c1814430xCw) {
        String str;
        String str2;
        IMAVShowFeedbackPageSetting.LIZ.getClass();
        Lazy lazy = IMAVShowFeedbackPageSetting.LIZJ;
        if (j <= ((C1820610xMu) lazy.getValue()).LIZIZ() * 1000) {
            C1814570xDA.LIZJ("AVFeedbackPageAction", "通话时长不满足 因此不展示 ");
            return false;
        }
        String str3 = null;
        if (c1814430xCw != null) {
            str = c1814430xCw.LIZJ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "212")) {
            if (c1814430xCw != null) {
                str2 = c1814430xCw.LIZJ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str2, "303")) {
                Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
                if (activityLIZIZ == null) {
                    return false;
                }
                if (activityLIZIZ instanceof XrAvCallActivity) {
                    C1814570xDA.LIZJ("AVFeedbackPageAction", "通话中 延迟1s后尝试出弹窗");
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "AVFeedbackPageAction_checkPreconditions");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0xMr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("执行延迟1s的任务  AhaUtil.activity().getCurrentActivity() = ");
                            AhaUtil.Companion companion = AhaUtil.Companion;
                            sb.append(companion.activity().LIZIZ());
                            C1814570xDA.LIZJ("AVFeedbackPageAction", StringBuilderCache.release(sb));
                            Activity activityLIZIZ2 = companion.activity().LIZIZ();
                            if (activityLIZIZ2 != null) {
                                C1820600xMt c1820600xMt = this.a;
                                long j2 = j;
                                C1814430xCw c1814430xCw2 = c1814430xCw;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("当前Activity为 it = ");
                                sb2.append(activityLIZIZ2.getClass().getName());
                                C1814570xDA.LIZJ("AVFeedbackPageAction", StringBuilderCache.release(sb2));
                                if (activityLIZIZ2 instanceof XrAvCallActivity) {
                                    C1814570xDA.LIZJ("AVFeedbackPageAction", "依旧是XrAvCallActivity, 不执行弹窗");
                                } else if (c1820600xMt.LIZ(j2, c1814430xCw2)) {
                                    c1820600xMt.LIZIZ(c1820600xMt.LIZLLL, j2, c1820600xMt.LIZIZ);
                                }
                            }
                        }
                    }, 2000L);
                    return false;
                }
                if (!((C1820610xMu) lazy.getValue()).LJFF().contains(activityLIZIZ.getClass().getSimpleName())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("不在白名单中，打开的Activity为 = ");
                    sb.append(activityLIZIZ.getClass().getName());
                    C1814570xDA.LIZJ("AVFeedbackPageAction", StringBuilderCache.release(sb));
                    return false;
                }
                if (NotificationManager.LIZ().LJJIIJZLJL()) {
                    C1814570xDA.LIZJ("AVFeedbackPageAction", "九分屏存在无法打开评价面板");
                    return false;
                }
                return true;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("该通话因为通话中来电而结束 因此不展示  endData?.endReason = ");
        if (c1814430xCw != null) {
            str3 = c1814430xCw.LIZJ;
        }
        sb2.append(str3);
        C1814570xDA.LIZJ("AVFeedbackPageAction", StringBuilderCache.release(sb2));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r9, long r10, java.lang.String r12) {
        /*
            r8 = this;
            int r1 = r8.LIZ
            r7 = 1
            r2 = -1
            if (r1 == r2) goto L1a
            com.bytedance.android.xr.impl.settings.IMAVShowFeedbackPageSetting r0 = com.bytedance.android.xr.impl.settings.IMAVShowFeedbackPageSetting.LIZ
            r0.getClass()
            kotlin.Lazy r0 = com.bytedance.android.xr.impl.settings.IMAVShowFeedbackPageSetting.LIZJ
            java.lang.Object r0 = r0.getValue()
            X.0xMu r0 = (X.C1820610xMu) r0
            int r0 = r0.LJ()
            int r0 = r0 - r7
            if (r1 <= r0) goto L1d
        L1a:
            r8.LIZJ()
        L1d:
            X.0xF0 r6 = X.C1815710xF0.LIZJ
            X.0xEB r0 = r6.LIZ()
            java.lang.String r4 = "xr_feedback_random_count"
            int r1 = r0.getInt(r4, r2)
            com.bytedance.android.xr.impl.settings.IMAVShowFeedbackPageSetting r5 = com.bytedance.android.xr.impl.settings.IMAVShowFeedbackPageSetting.LIZ
            r5.getClass()
            kotlin.Lazy r3 = com.bytedance.android.xr.impl.settings.IMAVShowFeedbackPageSetting.LIZJ
            java.lang.Object r0 = r3.getValue()
            X.0xMu r0 = (X.C1820610xMu) r0
            int r0 = r0.LJ()
            int r0 = r0 - r7
            if (r1 < r0) goto Le4
            X.0xEB r1 = r6.LIZ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.LIZ(r0, r4)
            r8.LIZJ()
        L4b:
            int r2 = r2 + 1
            X.0xEB r1 = r6.LIZ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.LIZ(r0, r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tryShowFeedbackPanel 尝试打开 当前是第"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "次，第"
            r1.append(r0)
            int r0 = r8.LIZ
            r1.append(r0)
            java.lang.String r0 = "次出弹窗"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "AVFeedbackPageAction"
            X.C1814570xDA.LIZJ(r0, r1)
            int r0 = r8.LIZ
            if (r2 != r0) goto Le3
            if (r12 == 0) goto Le3
            int r0 = r12.length()
            if (r0 == 0) goto Le3
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r4 = r0.getCurrentActivity()
            if (r4 == 0) goto Le3
            r5.getClass()
            java.lang.Object r0 = r3.getValue()
            X.0xMu r0 = (X.C1820610xMu) r0
            java.lang.String r2 = r0.LIZJ()
            int r0 = r2.length()
            if (r0 == 0) goto Le3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            java.lang.String r0 = "&callType="
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = "&callTime="
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = "&roomId="
            r1.append(r0)
            r1.append(r12)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ies.bullet.service.base.standard.StandardServiceManager r1 = com.bytedance.ies.bullet.service.base.standard.StandardServiceManager.INSTANCE
            java.lang.Class<com.bytedance.ies.bullet.service.router.RouterService> r0 = com.bytedance.ies.bullet.service.router.RouterService.class
            java.lang.Object r2 = r1.get(r0)
            com.bytedance.ies.bullet.service.router.RouterService r2 = (com.bytedance.ies.bullet.service.router.RouterService) r2
            if (r2 == 0) goto Le3
            android.net.Uri r1 = android.net.Uri.parse(r3)
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig r0 = new com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig
            r0.<init>()
            r2.open(r4, r1, r0)
        Le3:
            return
        Le4:
            r2 = r1
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1820600xMt.LIZIZ(int, long, java.lang.String):void");
    }
}
