package X;

/* renamed from: X.0Gdt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424460Gdt {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            r4 = 0
            if (r5 == 0) goto Lc5
            com.ss.android.ugc.aweme.feed.model.Video r0 = r5.getVideo()
            if (r0 == 0) goto Lc5
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r0 = r0.getPlayAddr()
            if (r0 == 0) goto Lc5
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto Lc5
            int r0 = r0.size()
            if (r0 <= 0) goto Lc5
            r0 = 0
            if (r5 == 0) goto L51
            com.ss.android.ugc.aweme.feed.model.Video r1 = r5.getVideo()
            if (r1 == 0) goto L51
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r1 = r1.getPlayAddr()
            if (r1 == 0) goto L51
            java.lang.String r2 = r1.getUrlKey()
        L2e:
            com.ss.android.ugc.aweme.feed.model.Video r1 = r5.getVideo()
            if (r1 == 0) goto L46
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r1 = r1.getPlayAddr()
            if (r1 == 0) goto L46
            java.util.List r1 = r1.getUrlList()
            if (r1 == 0) goto L46
            java.lang.Object r0 = r1.get(r4)
            java.lang.String r0 = (java.lang.String) r0
        L46:
            java.lang.String r0 = com.bytedance.common.utility.DigestUtils.md5Hex(r0)
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            if (r0 != 0) goto Lc5
            goto L55
        L51:
            r2 = r0
            if (r5 == 0) goto L46
            goto L2e
        L55:
            com.google.gson.Gson r2 = new com.google.gson.Gson     // Catch: java.lang.Exception -> Lb6
            r2.<init>()     // Catch: java.lang.Exception -> Lb6
            if (r5 == 0) goto L60
            java.lang.String r1 = r5.replayData     // Catch: java.lang.Exception -> Lb6
            if (r1 != 0) goto L62
        L60:
            java.lang.String r1 = ""
        L62:
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.Object r1 = r2.fromJson(r1, r0)     // Catch: java.lang.Exception -> Lb6
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Exception -> Lb6
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> Lb6
            java.lang.String r0 = "video"
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Exception -> Lb6
            if (r1 == 0) goto Lc5
            boolean r0 = r1 instanceof java.util.Map     // Catch: java.lang.Exception -> Lb6
            if (r0 == 0) goto Lc5
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Exception -> Lb6
            java.lang.String r0 = "play_url"
            java.lang.Object r3 = r1.get(r0)     // Catch: java.lang.Exception -> Lb6
            if (r3 == 0) goto Lc5
            boolean r0 = r3 instanceof java.lang.String     // Catch: java.lang.Exception -> Lb6
            if (r0 == 0) goto Lc5
            r0 = r3
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Exception -> Lb6
            int r1 = r0.length()     // Catch: java.lang.Exception -> Lb6
            r0 = 1
            if (r1 == 0) goto Lc5
            if (r5 == 0) goto Lc5
            com.ss.android.ugc.aweme.feed.model.Video r2 = r5.getVideo()     // Catch: java.lang.Exception -> Lb6
            if (r2 == 0) goto Lc5
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r1 = new com.ss.android.ugc.aweme.feed.model.VideoUrlModel     // Catch: java.lang.Exception -> Lb6
            r1.<init>()     // Catch: java.lang.Exception -> Lb6
            java.lang.String[] r0 = new java.lang.String[r0]     // Catch: java.lang.Exception -> Lb6
            r0[r4] = r3     // Catch: java.lang.Exception -> Lb6
            java.util.List r0 = kotlin.collections.CollectionsKt.mutableListOf(r0)     // Catch: java.lang.Exception -> Lb6
            r1.setUrlList(r0)     // Catch: java.lang.Exception -> Lb6
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> Lb6
            java.lang.String r0 = com.bytedance.common.utility.DigestUtils.md5Hex(r3)     // Catch: java.lang.Exception -> Lb6
            r1.setUrlKey(r0)     // Catch: java.lang.Exception -> Lb6
            r2.setPlayAddr(r1)     // Catch: java.lang.Exception -> Lb6
            return
        Lb6:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.ui.l.liv583"
            java.lang.String r2 = "buvi"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C424460Gdt.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
