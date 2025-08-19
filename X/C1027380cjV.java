package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0cjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027380cjV {
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;
    public static final List<Integer> LIZJ;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("video_cart_tag");
        arrayList.add("tuwen_cart_tag");
        arrayList.add("transform_card");
        arrayList.add("video_ext_card");
        arrayList.add("comment_cart_tag");
        LIZ = arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("immersive_product_flow_page");
        arrayList2.add("product_flow_page");
        LIZIZ = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(20002);
        LIZJ = arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r6, com.ss.android.ugc.aweme.feed.model.Aweme r7, java.lang.String r8, long r9) {
        /*
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.List<java.lang.String> r0 = X.C1027380cjV.LIZIZ
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r6)
            r3 = 1
            r0 = r0 ^ 1
            r2 = 0
            if (r0 == 0) goto L9a
            java.util.List<java.lang.String> r0 = X.C1027380cjV.LIZ
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r8)
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r7.getAnchorInfo()
            r4 = 0
            if (r0 == 0) goto L5f
            java.lang.String r1 = r0.getExtra()
            if (r1 == 0) goto L5f
            boolean r0 = X.C1027390cjW.LIZ(r1)
            if (r0 == 0) goto L5f
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: java.lang.Exception -> L46
            r0.<init>(r1)     // Catch: java.lang.Exception -> L46
            java.lang.Object r1 = r0.opt(r2)     // Catch: java.lang.Exception -> L46
            boolean r0 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L46
            if (r0 == 0) goto L53
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L46
            if (r1 == 0) goto L53
            java.lang.String r0 = "show_internal_flow"
            boolean r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getBoolean(r1, r0)     // Catch: java.lang.Exception -> L46
            if (r0 != r3) goto L53
            goto L5f
        L46:
            r6 = move-exception
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com2.sd.se.ent58"
            java.lang.String r0 = "isser1all8"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r5, r2)
            goto L5f
        L53:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            if (r0 == 0) goto L9a
            java.lang.String r0 = r0.getAggParams()
            if (r0 == 0) goto L9a
        L5f:
            java.util.List<java.lang.Integer> r1 = X.C1027380cjV.LIZJ
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r7.getAnchorInfo()
            if (r0 == 0) goto L98
            java.lang.Integer r0 = r0.getType()
        L6b:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L9a
            com.bytedance.android.ec.model.response.anchorv3.SourceType$Companion r0 = com.bytedance.android.ec.model.response.anchorv3.SourceType.Companion
            boolean r2 = r0.isSelfGood(r9)
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.service.IECHostService> r0 = com.bytedance.android.ec.host.api.service.IECHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.service.IECHostService r0 = (com.bytedance.android.ec.host.api.service.IECHostService) r0
            if (r0 == 0) goto L8d
            boolean r0 = r0.getRecommendStatus()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
        L8d:
            if (r2 == 0) goto L9a
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L9a
            return r3
        L98:
            r0 = r4
            goto L6b
        L9a:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1027380cjV.LIZ(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, long):boolean");
    }
}
