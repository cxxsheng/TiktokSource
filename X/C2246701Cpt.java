package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.global.config.settings.pojo.LiveInnerPushConfig;
import com.ss.android.ugc.aweme.notice.api.LivePushService;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1Cpt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246701Cpt implements LivePushService {
    public static volatile C2246701Cpt LIZLLL;
    public static long LJ;
    public final List<Long> LIZ = new CopyOnWriteArrayList();
    public boolean LIZIZ = true;
    public final Keva LIZJ = Keva.getRepo("live_push_data_keva");

    @Override // com.ss.android.ugc.aweme.notice.api.LivePushService
    public final void showLivePushWithSmartClient() {
    }

    @Override // com.ss.android.ugc.aweme.notice.api.LivePushService
    public final void clearUnclickedCount() {
        this.LIZJ.storeInt("live_push_display_unclicked_times", 0);
        this.LIZJ.storeInt("live_push_unclicked_records", 0);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.LivePushService
    public final void addUnclickedCount() {
        int iIntValue = this.LIZJ.getInt("live_push_display_unclicked_times", 0) + 1;
        if (iIntValue >= LIZ().getLivePushDisplayUnclickedMostTimes().intValue()) {
            this.LIZJ.storeInt("live_push_unclicked_records", 1);
            iIntValue = LIZ().getLivePushDisplayUnclickedMostTimes().intValue();
        }
        this.LIZJ.storeInt("live_push_display_unclicked_times", iIntValue);
    }

    public static LiveInnerPushConfig LIZ() {
        try {
            C01Z8 c01z8 = C01Z8.LIZIZ;
            if (c01z8.LIZ.getLiveInnerPushConfig() != null) {
                return c01z8.LIZ.getLiveInnerPushConfig();
            }
            return new LiveInnerPushConfig(3, 3, 180);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mes.liv419", "glivpuscon", "java/lang/Exception", ProfileManager.VERSION);
            return new LiveInnerPushConfig(3, 3, 180);
        }
    }

    @Override // com.ss.android.ugc.aweme.notice.api.LivePushService
    public final void setCanShowLiveInnerPush(boolean z) {
        this.LIZIZ = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x006a  */
    @Override // com.ss.android.ugc.aweme.notice.api.LivePushService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showReservationLivePush(java.lang.String r18) {
        /*
            r17 = this;
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r6 = "push type: "
            r0.append(r6)
            r4 = r18
            r0.append(r4)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.String r5 = "info"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "receive push message: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "LivePushTracer"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r3, r0)
            com.ss.android.ugc.aweme.im.service.IIMInternalService r0 = com.ss.android.ugc.aweme.im.IMInternalProxy.get()
            X.1Cpa r0 = r0.getExperimentService()
            X.0MbN r0 = r0.LJJJ()
            r0.getClass()
            com.ss.android.ugc.aweme.im.service.INotificationManager r0 = com.ss.android.ugc.aweme.im.NotificationManager.LIZ()
            boolean r0 = r0.LJFF()
            java.lang.String r16 = "[LivePushManager] isLiveInnerPushOpen is false"
            r7 = r17
            if (r0 != 0) goto Lcb
            X.C205122158b.LIZ(r16)
        L4c:
            r15 = 0
        L4d:
            long r13 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.global.config.settings.pojo.LiveInnerPushConfig r0 = LIZ()
            java.lang.Integer r0 = r0.getLivePushDisplayIntervals()
            int r0 = r0.intValue()
            long r1 = (long) r0
            java.util.List<java.lang.Long> r0 = r7.LIZ
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            int r0 = r0.size()
            r9 = 0
            if (r0 <= 0) goto Lc8
            java.util.List<java.lang.Long> r7 = r7.LIZ
            java.util.concurrent.CopyOnWriteArrayList r7 = (java.util.concurrent.CopyOnWriteArrayList) r7
            int r0 = r7.size()
            int r0 = r0 + (-1)
            java.lang.Object r0 = r7.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            long r11 = r0.longValue()
        L7e:
            long r7 = X.C2246701Cpt.LJ
            int r0 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r0 <= 0) goto L85
            r11 = r7
        L85:
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 <= 0) goto Lba
            long r9 = r13 - r11
            r7 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r7
            int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r0 > 0) goto Lba
            X.C205122158b.LIZ(r16)
        L95:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r0.append(r4)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "show fail: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r3, r0)
            return
        Lba:
            X.C2246701Cpt.LJ = r13
            if (r15 == 0) goto L95
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0ve1 r0 = r0.getInnerPush()
            r0.LIZLLL(r4)
            return
        Lc8:
            r11 = 0
            goto L7e
        Lcb:
            com.im.platform.PlatformAbility r1 = com.im.platform.PlatformAbility.LIZIZ
            X.0ve1 r0 = r1.getInnerPush()
            boolean r0 = r0.LJI(r4)
            if (r0 != 0) goto Lde
            java.lang.String r0 = "[LivePushManager] canShowLiveNotification is false"
            X.C205122158b.LIZ(r0)
            goto L4c
        Lde:
            X.0xQC r0 = r1.getRecommendFeed()
            boolean r0 = r0.isInMainFeed()
            if (r0 == 0) goto Lf3
            boolean r0 = r7.LIZIZ
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "[LivePushManager] canShowLiveInnerPush is false"
            X.C205122158b.LIZ(r0)
            goto L4c
        Lf3:
            r15 = 1
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2246701Cpt.showReservationLivePush(java.lang.String):void");
    }
}
