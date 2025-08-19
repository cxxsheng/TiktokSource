package X;

/* renamed from: X.1CjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242581CjF {
    /* JADX WARN: Removed duplicated region for block: B:22:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.os.Bundle LIZ(X.C2242671CjO r5, com.ss.android.ugc.aweme.profile.model.User r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "enterMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.List<X.1Cjh> r0 = X.C2242751CjW.LIZ
            com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r0 = r5.Q
            X.1Cjh r1 = X.C2242751CjW.LIZ(r0)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.socialnotice.view.delegate.AtNoticeTypeDelegate
            r4 = 0
            if (r0 == 0) goto L85
            com.ss.android.ugc.aweme.socialnotice.bean.AtMe r0 = r5.D
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.getAweme()
        L1f:
            com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
            com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService r2 = r0.getFamiliar24StoryService()
            java.lang.String r1 = r5.T
            if (r6 == 0) goto L83
            java.lang.String r0 = r6.getUid()
        L2d:
            boolean r0 = r2.LJIILJJIL(r3, r1, r0)
            if (r0 == 0) goto L94
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "tpsa_biz_scene"
            java.lang.String r0 = "story_24_notice"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = "enter_method"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r7)
            r0 = 1
            r2[r0] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r2)
            java.lang.String r1 = X.C028G.LIZ(r0)
            java.lang.String r0 = "original_url"
            r3.put(r0, r1)
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.util.Set r0 = r3.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L69:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L94
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt.put(r4, r1, r0)
            goto L69
        L83:
            r0 = r4
            goto L2d
        L85:
            boolean r0 = r1 instanceof X.C2242651CjM
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice r0 = r5.E
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.getAweme()
            goto L1f
        L92:
            r3 = r4
            goto L1f
        L94:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2242581CjF.LIZ(X.1CjO, com.ss.android.ugc.aweme.profile.model.User, java.lang.String):android.os.Bundle");
    }
}
