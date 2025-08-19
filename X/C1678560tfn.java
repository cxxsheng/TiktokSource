package X;

/* renamed from: X.0tfn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678560tfn {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r4, com.ss.android.ugc.aweme.feed.model.Aweme r5, java.lang.String r6, com.ss.android.ugc.aweme.feed.model.VideoItemParams r7) {
        /*
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r5 == 0) goto L7b
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r5)
            if (r0 == 0) goto L7b
            java.lang.String r0 = r0.getMicroAppUrl()
            boolean r0 = com.ss.android.ugc.aweme.minigame_api.merge.MiniGameUtils.isMicroGameSchema(r0)
            if (r0 != 0) goto L18
            return
        L18:
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r0 = "homepage_square"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L78
            if (r7 == 0) goto L78
            androidx.fragment.app.Fragment r2 = r7.fragment
            if (r2 == 0) goto L78
            boolean r0 = r2.isAdded()
            if (r0 == 0) goto L78
            X.0Up6 r1 = X.C788130Up6.LIZ
            java.lang.Class<X.0tfo> r0 = X.InterfaceC1678570tfo.class
            r1.getClass()
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = X.C788130Up6.LJFF(r0, r2)
            X.0tmW r0 = (X.InterfaceC1682730tmW) r0
            if (r0 == 0) goto L78
            int r0 = r0.q11(r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L78
            int r0 = r0.intValue()
            if (r0 != 0) goto L78
            java.lang.String r1 = "1"
        L52:
            java.lang.String r0 = "is_outer"
            r3.put(r0, r1)
            com.ss.android.ugc.aweme.minigame_api.merge.model.event.MiniGameMobEventManager r2 = com.ss.android.ugc.aweme.minigame_api.merge.model.event.MiniGameMobEventManager.inst()
            com.ss.android.ugc.aweme.minigame_api.merge.model.event.MiniGameMobEvent$Builder r1 = new com.ss.android.ugc.aweme.minigame_api.merge.model.event.MiniGameMobEvent$Builder
            r1.<init>()
            r1.setEventType(r6)
            r1.setEventName(r4)
            r1.setParams(r5)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)
            r1.setExtra(r0)
            com.ss.android.ugc.aweme.minigame_api.merge.model.event.MiniGameMobEvent r0 = r1.build()
            r2.onMiniGameMobEvent(r0)
            return
        L78:
            java.lang.String r1 = "0"
            goto L52
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1678560tfn.LIZ(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }
}
