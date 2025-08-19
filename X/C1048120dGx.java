package X;

/* renamed from: X.0dGx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048120dGx implements InterfaceC1048160dH1 {
    public final /* synthetic */ C1048170dH2 LIZ;
    public final /* synthetic */ Long LIZIZ;

    public C1048120dGx(C1048170dH2 c1048170dH2, Long l) {
        this.LIZ = c1048170dH2;
        this.LIZIZ = l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
    
        if (android.text.TextUtils.equals(r2, "general_search") != false) goto L36;
     */
    @Override // X.InterfaceC1048160dH1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LIZ(long r9, com.ss.android.ugc.aweme.feed.model.Aweme r11) {
        /*
            r8 = this;
            if (r11 == 0) goto L29
            X.0dH2 r2 = r8.LIZ
            X.0dGG r0 = r2.g
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.h
            r1 = 1
            if (r0 == 0) goto L29
            boolean r0 = r0.isEnableComment()
            if (r0 != r1) goto L29
            X.0dGG r0 = r2.g
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r0.d
            boolean r0 = X.C1047100dFJ.LIZIZ(r0)
            if (r0 != 0) goto L29
            X.0dH2 r0 = r8.LIZ
            X.0dGG r0 = r0.g
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.h
            if (r0 == 0) goto L2a
            boolean r0 = r0.isCommentClose()
            if (r0 != r1) goto L2a
        L29:
            return r9
        L2a:
            java.lang.Long r0 = r8.LIZIZ
            if (r0 == 0) goto L8e
            long r6 = r0.longValue()
        L32:
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r11.getStatistics()
            r4 = 0
            if (r0 == 0) goto L8b
            long r2 = r0.getCommentCount()
        L3e:
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 >= 0) goto L47
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L88
            r6 = r2
        L47:
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r2 = 0
            if (r0 > 0) goto L6a
            boolean r0 = X.C01AU.LIZ
            boolean r0 = X.C01AU.LIZ
            if (r0 == 0) goto L29
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r11)
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.commercialize.model.AdEventData r0 = r0.getAdEventData()
            if (r0 == 0) goto L62
            java.lang.String r2 = r0.getEnterFrom()
        L62:
            java.lang.String r0 = "general_search"
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            if (r0 == 0) goto L29
        L6a:
            X.0dH2 r0 = r8.LIZ
            X.0dGG r0 = r0.g
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.h
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.commercialize.model.CommentStruct r0 = r0.getAdCommentStruct()
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r11)
            if (r0 == 0) goto L86
            boolean r0 = r0.isCommentAreaSwitch()
            if (r0 != r1) goto L86
            r4 = 1
        L86:
            long r6 = r6 + r4
            return r6
        L88:
            r6 = 0
            goto L47
        L8b:
            r2 = 0
            goto L3e
        L8e:
            r6 = -1
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1048120dGx.LIZ(long, com.ss.android.ugc.aweme.feed.model.Aweme):long");
    }
}
