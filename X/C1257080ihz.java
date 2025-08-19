package X;

/* renamed from: X.0ihz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1257080ihz {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(android.net.Uri r5) {
        /*
            r4 = 0
            if (r5 == 0) goto L49
            java.lang.String r2 = r5.getHost()
            java.lang.String r3 = r5.getPath()
            com.ss.android.ugc.aweme.lego.landing.LandingPageFinder$Schema r0 = com.ss.android.ugc.aweme.lego.landing.LandingPageFinder.Schema.CHATROOM
            boolean r0 = r0.isSame(r2, r3)
            r1 = 1
            if (r0 == 0) goto L4a
            com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue r0 = com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue.INSTANCE
            boolean r0 = r0.getChatroomInGroup()
            if (r0 == 0) goto L21
            com.ss.android.ugc.aweme.lego.experiment.LandingPageVidExpose r0 = com.ss.android.ugc.aweme.lego.experiment.LandingPageVidExpose.INSTANCE
            r0.updateInGroupVid()
        L21:
            com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperimentV2680 r0 = com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperimentV2680.INSTANCE
            boolean r0 = r0.getLandingPageChatRoom()
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.app.launch.landing.LandingPageDeeplinkFinder.LIZ()
            com.ss.android.ugc.aweme.lego.landing.LandingPageChecker r0 = com.ss.android.ugc.aweme.lego.landing.LandingPageChecker.getInstance()
            r0.setUseFastCheck(r1)
            r4 = 10
        L35:
            boolean r0 = com.ss.android.ugc.aweme.experiment.HybridMonitorInitOptExperiment.LIZ
            com.ss.android.ugc.aweme.experiment.HybridMonitorInitOptExperiment.LIZ = r1
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.RewardedAdSdkInitTaskAB.LIZ
            com.ss.android.ugc.aweme.experiment.RewardedAdSdkInitTaskAB.LIZIZ = r1
            com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValue r0 = com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValue.INSTANCE
            boolean r0 = r0.getFrescoPushOpt()
            if (r0 == 0) goto L49
            boolean r0 = com.ss.android.ugc.aweme.experiment.EnableFrescoLazyExperiment.LIZ
            com.ss.android.ugc.aweme.experiment.EnableFrescoLazyExperiment.LIZ = r1
        L49:
            return r4
        L4a:
            com.ss.android.ugc.aweme.lego.landing.LandingPageFinder$Schema r0 = com.ss.android.ugc.aweme.lego.landing.LandingPageFinder.Schema.DETAIL_1
            boolean r0 = r0.isSame(r2, r3)
            if (r0 != 0) goto La5
            com.ss.android.ugc.aweme.lego.landing.LandingPageFinder$Schema r0 = com.ss.android.ugc.aweme.lego.landing.LandingPageFinder.Schema.DETAIL_2
            boolean r0 = r0.isSame(r2, r3)
            if (r0 != 0) goto La5
            com.ss.android.ugc.aweme.lego.landing.LandingPageFinder$Schema r0 = com.ss.android.ugc.aweme.lego.landing.LandingPageFinder.Schema.DETAIL_3
            boolean r0 = r0.isSame(r2, r3)
            if (r0 != 0) goto La5
            com.ss.android.ugc.aweme.lego.landing.LandingPageFinder$Schema r0 = com.ss.android.ugc.aweme.lego.landing.LandingPageFinder.Schema.DETAIL_4
            boolean r0 = r0.isSame(r2, r3)
            if (r0 != 0) goto La5
            com.ss.android.ugc.aweme.lego.landing.LandingPageFinder$Schema r0 = com.ss.android.ugc.aweme.lego.landing.LandingPageFinder.Schema.DETAIL_5
            boolean r0 = r0.isSame(r2, r3)
            if (r0 != 0) goto La5
            com.ss.android.ugc.aweme.lego.landing.LandingPageFinder$Schema r0 = com.ss.android.ugc.aweme.lego.landing.LandingPageFinder.Schema.LIVE_PLAY_1
            boolean r0 = r0.isSame(r2, r3)
            if (r0 != 0) goto L8a
            com.ss.android.ugc.aweme.lego.landing.LandingPageFinder$Schema r0 = com.ss.android.ugc.aweme.lego.landing.LandingPageFinder.Schema.LIVE_PLAY_2
            boolean r0 = r0.isSame(r2, r3)
            if (r0 != 0) goto L8a
            com.ss.android.ugc.aweme.lego.landing.LandingPageFinder$Schema r0 = com.ss.android.ugc.aweme.lego.landing.LandingPageFinder.Schema.LIVE_PLAY_3
            boolean r0 = r0.isSame(r2, r3)
            if (r0 == 0) goto L49
        L8a:
            com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue r0 = com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue.INSTANCE
            boolean r0 = r0.getLivePlayInGroup()
            if (r0 == 0) goto L97
            com.ss.android.ugc.aweme.lego.experiment.LandingPageVidExpose r0 = com.ss.android.ugc.aweme.lego.experiment.LandingPageVidExpose.INSTANCE
            r0.updateInGroupVid()
        L97:
            com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperimentV2710 r0 = com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperimentV2710.INSTANCE
            boolean r0 = r0.getLandingPageLivePlay()
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.app.launch.landing.LandingPageDeeplinkFinder.LIZ()
            r4 = 13
            goto L35
        La5:
            com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue r0 = com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue.INSTANCE
            boolean r0 = r0.getDetailInGroup()
            if (r0 == 0) goto Lb2
            com.ss.android.ugc.aweme.lego.experiment.LandingPageVidExpose r0 = com.ss.android.ugc.aweme.lego.experiment.LandingPageVidExpose.INSTANCE
            r0.updateInGroupVid()
        Lb2:
            com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperimentV2680 r0 = com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperimentV2680.INSTANCE
            boolean r0 = r0.getLandingPageDetailPush()
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.app.launch.landing.LandingPageDeeplinkFinder.LIZ()
            com.ss.android.ugc.aweme.lego.landing.LandingPageChecker r0 = com.ss.android.ugc.aweme.lego.landing.LandingPageChecker.getInstance()
            r0.setUseFastCheck(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1257080ihz.LIZ(android.net.Uri):int");
    }
}
