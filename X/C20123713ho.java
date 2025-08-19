package X;

/* renamed from: X.13ho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20123713ho {
    public static final C20123713ho LIZ = new C20123713ho();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:31:0x0063, B:36:0x007f, B:24:0x0048, B:26:0x004e, B:28:0x0054, B:32:0x006f, B:34:0x0077, B:35:0x007b), top: B:44:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c2  */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, java.lang.Object, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r8, boolean r9, X.C146D r10) {
        /*
            if (r8 != 0) goto L3
            return
        L3:
            com.ss.android.ugc.aweme.commercialize.service.IAdFeedVideoShrink r0 = com.ss.android.ugc.aweme.commercialize.service.AdFeedVideoShrinkImpl.LIZJ()
            boolean r6 = r0.LIZIZ(r8)
            java.util.List r0 = r8.getCommerceConfigDataList()
            r5 = 0
            r4 = 0
            if (r0 == 0) goto L2f
            java.util.Iterator r3 = r0.iterator()
        L17:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2f
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.feed.model.CommerceConfigData r0 = (com.ss.android.ugc.aweme.feed.model.CommerceConfigData) r0
            int r1 = r0.getType()
            r0 = 20
            if (r1 != r0) goto L17
            if (r2 == 0) goto L2f
            r5 = 1
        L2f:
            if (r6 != r5) goto L32
            return
        L32:
            java.lang.String r3 = ""
            if (r5 != 0) goto L46
            java.lang.String r7 = "commerce_config_data"
        L38:
            if (r6 != 0) goto L3c
            java.lang.String r7 = "video_meta"
        L3c:
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            r6.element = r3
            if (r9 == 0) goto L63
            goto L48
        L46:
            r7 = r3
            goto L38
        L48:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)     // Catch: java.lang.Throwable -> L85
            if (r0 == 0) goto L61
            java.lang.String r0 = r0.getLogExtra()     // Catch: java.lang.Throwable -> L85
            if (r0 == 0) goto L61
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L85
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L85
            java.lang.String r0 = "req_id"
            java.lang.String r0 = r1.optString(r0)     // Catch: java.lang.Throwable -> L85
            if (r0 != 0) goto L6f
        L61:
            r0 = r3
            goto L6f
        L63:
            java.lang.String r1 = r8.getRequestId()     // Catch: java.lang.Throwable -> L85
            java.lang.String r0 = "getRequestId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L85
            r6.element = r1     // Catch: java.lang.Throwable -> L85
            goto L7f
        L6f:
            r6.element = r0     // Catch: java.lang.Throwable -> L85
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)     // Catch: java.lang.Throwable -> L85
            if (r0 == 0) goto L7b
            java.lang.Long r4 = r0.getCreativeId()     // Catch: java.lang.Throwable -> L85
        L7b:
            java.lang.String r3 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L85
        L7f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L85
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L85
            goto L98
        L85:
            r5 = move-exception
            java.lang.String r4 = "c.s.a.u.aw.com1.cr.adp7"
            java.lang.String r2 = "chd"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r0)
        L98:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r0 = "errorType"
            r2.put(r0, r7)
            java.lang.String r1 = "isAd"
            java.lang.String r0 = java.lang.String.valueOf(r9)
            r2.put(r1, r0)
            java.lang.String r1 = "request_id"
            T r0 = r6.element
            r2.put(r1, r0)
            java.lang.String r1 = "aweme_id"
            java.lang.String r0 = r8.getAid()
            r2.put(r1, r0)
            java.lang.String r0 = "creative_id"
            r2.put(r0, r3)
            if (r10 == 0) goto Ld8
            java.lang.String r1 = "event_type"
            java.lang.String r0 = r10.getEventType()
            r2.put(r1, r0)
            int r0 = r10.getPageType()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "page_type"
            r2.put(r0, r1)
        Ld8:
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r0 = "nake 3d data error"
            r1.<init>(r0)
            java.lang.String r0 = "ad_perfect_3d"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r1, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20123713ho.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, boolean, X.146D):void");
    }
}
