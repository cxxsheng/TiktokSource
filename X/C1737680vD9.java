package X;

/* renamed from: X.0vD9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737680vD9 {
    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.sdk.hello.SceneSayHelloInfo LIZIZ(com.bytedance.im.core.model.Conversation r7) {
        /*
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0vDA> r0 = com.ss.android.ugc.aweme.im.sdk.hello.RecResponseData.LIZ
            r5 = 0
            r6 = 0
            if (r7 == 0) goto L3f
            X.01zX r1 = com.ss.android.ugc.aweme.im.sdk.hello.RecResponseData.LIZJ     // Catch: java.lang.Exception -> L1e
            java.lang.String r0 = "getRecInfoFromResponse"
            r1.LIZ(r0, r5)     // Catch: java.lang.Exception -> L1e
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0vDA> r1 = com.ss.android.ugc.aweme.im.sdk.hello.RecResponseData.LIZ     // Catch: java.lang.Exception -> L1e
            if (r1 == 0) goto L3f
            java.lang.String r0 = r7.getConversationId()     // Catch: java.lang.Exception -> L1e
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Exception -> L1e
            X.0vDA r1 = (X.C1737690vDA) r1     // Catch: java.lang.Exception -> L1e
            if (r1 == 0) goto L3f
            goto L41
        L1e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.hel1.rec52"
            java.lang.String r2 = "grec12ifres1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getRecInfoFromResponse error "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 14
            X.C559630LqQ.LJFF(r1, r5, r5, r5, r0)
        L3f:
            r1 = r6
            goto L5c
        L41:
            java.lang.Integer r0 = r1.LIZJ()
            java.lang.Long r2 = r1.LIZIZ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            r0 = 58
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L5c:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L63
            return r6
        L63:
            com.ss.android.ugc.aweme.im.sdk.hello.SceneSayHelloInfo r5 = new com.ss.android.ugc.aweme.im.sdk.hello.SceneSayHelloInfo
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r5.<init>(r1)
            boolean r0 = r5.LIZ
            if (r0 == 0) goto L78
            long r3 = r5.LIZJ
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L78
            return r5
        L78:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1737680vD9.LIZIZ(com.bytedance.im.core.model.Conversation):com.ss.android.ugc.aweme.im.sdk.hello.SceneSayHelloInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.sdk.hello.SceneSayHelloInfo LIZ(com.bytedance.im.core.model.Conversation r12) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1737680vD9.LIZ(com.bytedance.im.core.model.Conversation):com.ss.android.ugc.aweme.im.sdk.hello.SceneSayHelloInfo");
    }
}
