package X;

/* renamed from: X.0a25, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923580a25 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager r11) {
        /*
            java.lang.String r0 = "actionsManager"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r11.b
            java.lang.String r0 = r11.c
            java.lang.String r3 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJIII(r4, r0)
            if (r4 == 0) goto Le2
            boolean r0 = r4.isAd()
            r1 = 1
            if (r0 != r1) goto Le2
        L16:
            java.lang.String r5 = "livesdk_live_dislike_sort_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            if (r1 != 0) goto L20
            java.lang.String r3 = r11.c
        L20:
            java.lang.String r0 = "enter_from_merge"
            r2.appendParam(r0, r3)
            if (r1 == 0) goto L4d
            java.lang.String r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJIL(r4)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L3a
            java.lang.String r1 = "IESLiveEffectAdTrackExtraServiceKey"
            java.lang.String r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJIL(r4)
            r2.appendParam(r1, r0)
        L3a:
            java.lang.String r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJIIZ(r4)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L4d
            java.lang.String r1 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJIIZ(r4)
            java.lang.String r0 = "is_other_channel"
            r2.appendParam(r0, r1)
        L4d:
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "live_cell"
            r2.appendParam(r1, r0)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r11.o
            r3 = 0
            if (r0 == 0) goto Ldf
            java.lang.String r1 = r0.getOwnerUserIdString()
        L5d:
            java.lang.String r0 = "anchor_id"
            r2.appendParam(r0, r1)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r11.o
            if (r0 == 0) goto Ldd
            long r0 = r0.getId()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L6e:
            java.lang.String r0 = "room_id"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.b
            if (r0 == 0) goto Ldb
            java.lang.String r1 = r0.getRequestId()
        L7b:
            java.lang.String r0 = "request_id"
            r2.appendParam(r0, r1)
            java.lang.String r1 = "request_page"
            java.lang.String r0 = "long_press"
            r2.appendParam(r1, r0)
            java.lang.String r1 = "action_type"
            java.lang.String r0 = "click"
            r2.appendParam(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.b
            if (r0 == 0) goto Ld9
            java.lang.String r0 = r0.getAid()
        L96:
            java.lang.String r1 = X.C16EO.LJIJ(r0)
            java.lang.String r0 = "log_pb"
            r2.appendParam(r0, r1)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r11.o
            if (r0 == 0) goto Ld7
            java.lang.String r1 = r0.getOwnerUserIdString()
        La7:
            java.lang.String r0 = "to_user_id"
            r2.appendParam(r0, r1)
            if (r4 == 0) goto Lb2
            java.lang.String r3 = r4.getAid()
        Lb2:
            java.lang.String r0 = "video_id"
            r2.appendParam(r0, r3)
            java.lang.String r1 = "event_page"
            java.lang.String r0 = "live"
            r2.appendParam(r1, r0)
            java.lang.String r1 = "layer_show_page"
            java.lang.String r0 = "live_view"
            r2.appendParam(r1, r0)
            java.util.Map r6 = r2.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.notintersting.NotInterestingLiveHelper"
            java.lang.String r8 = "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.notintersting.NotInterestingLiveHelper"
            java.lang.String r9 = "mobClick"
            java.lang.String r10 = "(Lcom/ss/android/ugc/aweme/feed/ui/masklayer2/ActionsManager;)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            return
        Ld7:
            r1 = r3
            goto La7
        Ld9:
            r0 = r3
            goto L96
        Ldb:
            r1 = r3
            goto L7b
        Ldd:
            r1 = r3
            goto L6e
        Ldf:
            r1 = r3
            goto L5d
        Le2:
            r1 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C923580a25.LIZ(com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager):void");
    }
}
