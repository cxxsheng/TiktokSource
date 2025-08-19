package X;

/* renamed from: X.13Kg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20034313Kg {
    /* JADX WARN: Removed duplicated region for block: B:33:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0062 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r5 = 0
            if (r6 == 0) goto L82
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r6.commonAnchor     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L12
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L12
            int r0 = r0.type     // Catch: java.lang.Throwable -> L63
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L63
            goto L13
        L12:
            r3 = 0
        L13:
            r2 = 1
            if (r3 == 0) goto L50
            int r1 = r3.intValue()     // Catch: java.lang.Throwable -> L63
            r0 = 13010(0x32d2, float:1.8231E-41)
            if (r0 != r1) goto L1f
            return r2
        L1f:
            int r1 = r3.intValue()     // Catch: java.lang.Throwable -> L63
            r0 = 13012(0x32d4, float:1.8234E-41)
            if (r0 != r1) goto L28
            return r2
        L28:
            int r1 = r3.intValue()     // Catch: java.lang.Throwable -> L63
            r0 = 2
            if (r0 != r1) goto L50
            com.ss.android.ugc.aweme.poi.model.PoiStruct r1 = r6.getPoiAnchorStructV2()     // Catch: java.lang.Throwable -> L63
            if (r1 == 0) goto L52
            boolean r0 = r1.isCommerceIntention     // Catch: java.lang.Throwable -> L63
            if (r0 == r2) goto L4f
            com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct r0 = r1.poiJsonStruct     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct r0 = r0.getPoiItemExtStruct()     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo r0 = r0.getPoiItemAnchorInfo()     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L52
            boolean r0 = r0.isCommerceIntention()     // Catch: java.lang.Throwable -> L63
            if (r0 != r2) goto L52
        L4f:
            return r2
        L50:
            if (r6 == 0) goto L82
        L52:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r6)     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L82
            com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo r0 = r0.sceneTypeInfo     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L82
            boolean r0 = r0.isLife()     // Catch: java.lang.Throwable -> L63
            if (r0 != r2) goto L82
            return r2
        L63:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.pen.feed_vv_style.FeedVVStyleFeedComponent$Companion"
            java.lang.String r2 = "isLifeVV"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "isLifeVV err="
            r1.<init>(r0)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "FeedVVStyleFeedComponent"
            X.C779860Ubl.LIZIZ(r0, r1)
        L82:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20034313Kg.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
