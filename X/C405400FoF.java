package X;

/* renamed from: X.0FoF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405400FoF {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r5 = 0
            if (r6 == 0) goto L2f
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r6.getAnchorInfo()
            if (r0 == 0) goto L2f
            java.lang.Integer r0 = r0.getType()
            if (r0 == 0) goto L2f
            int r1 = r0.intValue()
            r0 = 11
            if (r1 != r0) goto L2f
            r3 = 1
        L18:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "aLog, shouldShow= "
            r1.<init>(r0)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "YSZAnchorCommentHeaderView"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            r2 = 0
            if (r6 == 0) goto L31
            goto L33
        L2f:
            r3 = 0
            goto L18
        L31:
            r0 = r2
            goto L3d
        L33:
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r6.getAnchorInfo()     // Catch: java.lang.Exception -> L5b
            if (r0 == 0) goto L31
            java.lang.String r0 = r0.getExtra()     // Catch: java.lang.Exception -> L5b
        L3d:
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L5b
            if (r0 == 0) goto L44
            return r5
        L44:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L5b
            if (r6 == 0) goto L52
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r6.getAnchorInfo()     // Catch: java.lang.Exception -> L5b
            if (r0 == 0) goto L52
            java.lang.String r2 = r0.getExtra()     // Catch: java.lang.Exception -> L5b
        L52:
            r1.<init>(r2)     // Catch: java.lang.Exception -> L5b
            java.lang.String r0 = "ent_comment_anchor_text"
            com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r1, r0)     // Catch: java.lang.Exception -> L5b
            return r3
        L5b:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.he.ysz"
            java.lang.String r2 = "shos"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C405400FoF.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
