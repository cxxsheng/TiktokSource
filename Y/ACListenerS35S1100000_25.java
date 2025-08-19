package Y;

import X.C1148580fsz;
import X.C1148680ft9;
import X.InterfaceC20867216eR;
import android.view.View;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.chatroom.ui.BannedTipsDialog;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomCreatorCoinPresenter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.HashMap;

/* loaded from: classes19.dex */
public class ACListenerS35S1100000_25 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public ACListenerS35S1100000_25(BannedTipsDialog bannedTipsDialog, int i) {
        this.$t = i;
        this.l1 = bannedTipsDialog;
        this.s0 = "pk";
    }

    public static final void onClick$0(ACListenerS35S1100000_25 aCListenerS35S1100000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS35S1100000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S1100000_25.class.getName());
            LIZ$0(aCListenerS35S1100000_25, view);
        }
    }

    public static final void onClick$1(ACListenerS35S1100000_25 aCListenerS35S1100000_25, View view) {
        BannedTipsDialog bannedTipsDialog = (BannedTipsDialog) aCListenerS35S1100000_25.l1;
        String str = aCListenerS35S1100000_25.s0;
        bannedTipsDialog.dismiss();
        HashMap map = new HashMap();
        map.put("ban_type", str);
        map.put("click_position", "ok");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("audience_ban_feature_disable_popup_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025 A[PHI: r4
      0x0025: PHI (r4v5 java.lang.Object) = (r4v0 java.lang.Object), (r4v6 java.lang.Object) binds: [B:9:0x0023, B:7:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b A[PHI: r4
      0x002b: PHI (r4v4 java.lang.Object) = (r4v0 java.lang.Object), (r4v5 java.lang.Object) binds: [B:9:0x0023, B:11:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS35S1100000_25 r7, android.view.View r8) {
        /*
            r7.getClass()
            com.ss.android.ugc.campaign.api.coin.digg.ICoinFriendDiggTaskService r1 = com.ss.android.ugc.campaign.coin.task.digg.CoinFriendDiggTaskServiceImpl.LJI()
            java.lang.String r0 = r7.s0
            r1.LIZ(r0)
            com.ss.android.ugc.campaign.api.coin.ICoinService r1 = com.ss.android.ugc.campaign.host.CoinServiceImpl.LJIIIZ()
            java.lang.String r6 = "biz_version"
            java.lang.String r5 = ""
            if (r1 == 0) goto L22
            com.google.gson.JsonObject r0 = r1.getGoldFeature()
            if (r0 == 0) goto L22
            com.google.gson.JsonElement r4 = r0.get(r6)
            if (r4 != 0) goto L25
        L22:
            r4 = r5
            if (r1 == 0) goto L2b
        L25:
            java.lang.String r3 = r1.LJ()
            if (r3 != 0) goto L2c
        L2b:
            r3 = r5
        L2c:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            com.ss.android.ugc.campaign.api.coin.digg.ICoinFriendDiggTaskService r1 = com.ss.android.ugc.campaign.coin.task.digg.CoinFriendDiggTaskServiceImpl.LJI()
            r0 = 1
            java.lang.String r1 = r1.LIZIZ(r0)
            if (r1 != 0) goto L3c
            r1 = r5
        L3c:
            java.lang.String r0 = "page"
            r2.appendParam(r0, r1)
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomCreatorCoinPresenter r0 = (com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomCreatorCoinPresenter) r0
            X.0eh2 r0 = r0.s
            if (r0 == 0) goto L50
            java.lang.String r0 = r0.LIZJ()
            if (r0 == 0) goto L50
            r5 = r0
        L50:
            java.lang.String r0 = "content"
            r2.appendParam(r0, r5)
            r2.appendParam(r6, r4)
            java.lang.String r1 = "scene"
            java.lang.String r0 = "feed_bar"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "task_id"
            r2.appendParam(r0, r3)
            java.lang.String r0 = "coin_collect_like_bottom_bar_click"
            java.util.Map r1 = r2.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomCreatorCoinPresenter"
            java.lang.String r3 = "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomCreatorCoinPresenter$setTextAndListenersForView$5$1"
            java.lang.String r4 = "com_ss_android_ugc_aweme_feed_quick_presenter_FeedBottomCreatorCoinPresenter$setTextAndListenersForView$5$1__onClick$___twin___"
            java.lang.String r5 = "(Landroid/view/View;)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lc6
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lc6
            if (r0 == 0) goto Ld2
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lc6
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lc6
            if (r0 == 0) goto Ld2
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lc6
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lc6
            r2.<init>()     // Catch: java.lang.Exception -> Lc6
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lc6
            r2.append(r0)     // Catch: java.lang.Exception -> Lc6
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lc6
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Exception -> Lc6
            r2.append(r0)     // Catch: java.lang.Exception -> Lc6
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lc6
            if (r8 == 0) goto La9
            goto Lab
        La9:
            r0 = 0
            goto Lb3
        Lab:
            java.lang.Class r0 = r8.getClass()     // Catch: java.lang.Exception -> Lc6
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lc6
        Lb3:
            r2.append(r0)     // Catch: java.lang.Exception -> Lc6
            r2.append(r1)     // Catch: java.lang.Exception -> Lc6
            r2.append(r3)     // Catch: java.lang.Exception -> Lc6
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lc6
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lc6
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lc6
            return
        Lc6:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.q.pre.FeedBottomCreatorCoinPresenter$setTextAndListenersForView$5$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_feed_quick_presenter_FeedBottomCreatorCoinPresenter$setTextAndListenersForView$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Ld2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS35S1100000_25.LIZ$0(Y.ACListenerS35S1100000_25, android.view.View):void");
    }

    public ACListenerS35S1100000_25(String str, FeedBottomCreatorCoinPresenter feedBottomCreatorCoinPresenter, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = feedBottomCreatorCoinPresenter;
    }
}
