package X;

/* renamed from: X.0ZxB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920540ZxB {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:55:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r9, com.ss.android.ugc.aweme.feed.model.Aweme r10) {
        /*
            r8 = 0
            if (r9 != 0) goto L4
            return r8
        L4:
            if (r10 == 0) goto Ld2
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r10)
            if (r1 == 0) goto Ld2
            androidx.fragment.app.Fragment r0 = r9.z
            if (r0 == 0) goto Lce
            android.content.Context r3 = r0.getContext()
        L14:
            boolean r0 = r1.isVrRoom()
            r2 = 2131825807(0x7f11148f, float:1.928448E38)
            r4 = 1
            if (r0 != 0) goto L7c
            boolean r0 = r1.isMergeVSRoom()
            if (r0 == 0) goto L7c
            kotlin.jvm.functions.Function3 r7 = com.ss.android.ugc.aweme.feed.VSPreviewUtils.LIZIZ()
            X.04Zt r0 = r9.ql1()
            java.lang.Object r6 = r0.getValue()
            java.lang.String r5 = r9.j
            java.lang.String r0 = "homepage_tablive"
            boolean r0 = android.text.TextUtils.equals(r5, r0)
            if (r0 != 0) goto L7a
            java.lang.String r0 = "homepage_xlive"
            boolean r0 = android.text.TextUtils.equals(r5, r0)
            if (r0 != 0) goto L7a
            r0 = 0
        L43:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Object r1 = r7.invoke(r1, r6, r0)
            java.lang.String r1 = (java.lang.String) r1
        L4d:
            X.04Zt r0 = r9.ql1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Ld1
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r10)
            if (r0 == 0) goto Ld1
            boolean r0 = r0.isAdxCoinLiveAd()
            if (r0 != r4) goto Ld1
            com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService r0 = com.ss.android.ugc.aweme.live_ad.LiveAdOuterService.LJIIL()
            boolean r0 = r0.LJI()
            if (r0 == 0) goto Ld1
            if (r3 == 0) goto L79
            java.lang.String r8 = r3.getString(r2)
        L79:
            return r8
        L7a:
            r0 = 1
            goto L43
        L7c:
            X.04Zt r0 = r9.ql1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto La5
            if (r3 == 0) goto Lcc
            com.bytedance.android.livesdkapi.depend.model.live.LiveStatusInfo r0 = r1.liveStatusInfo
            if (r0 == 0) goto La1
            int r1 = r0.getLiveStatus()
            r0 = 2
            if (r1 != r0) goto La1
            r0 = 2131841619(0x7f115253, float:1.9316551E38)
        L9c:
            java.lang.String r1 = r3.getString(r0)
            goto L4d
        La1:
            r0 = 2131841558(0x7f115216, float:1.9316427E38)
            goto L9c
        La5:
            boolean r0 = com.ss.android.ugc.aweme.live.util.VrPreviewUtils.LIZIZ(r1)
            if (r0 == 0) goto Lc5
            com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData r0 = r1.exposeData
            if (r0 == 0) goto Lbb
            com.bytedance.android.livesdkapi.depend.model.live.PreviewGuide r0 = r0.getPreviewGuide()
            if (r0 == 0) goto Lbb
            java.lang.String r1 = r0.getTip()
            if (r1 != 0) goto L4d
        Lbb:
            if (r3 == 0) goto Lcc
            r0 = 2131841511(0x7f1151e7, float:1.9316332E38)
            java.lang.String r1 = r3.getString(r0)
            goto L4d
        Lc5:
            if (r3 == 0) goto Lcc
            java.lang.String r1 = r3.getString(r2)
            goto L4d
        Lcc:
            r1 = r8
            goto L4d
        Lce:
            r3 = r8
            goto L14
        Ld1:
            return r1
        Ld2:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C920540ZxB.LIZ(com.bytedance.livesdk.preview.viewmodel.VHPreviewContext, com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }
}
