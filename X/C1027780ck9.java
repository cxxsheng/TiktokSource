package X;

/* renamed from: X.0ck9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027780ck9 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r4, com.ss.android.ugc.aweme.feed.model.Aweme r5, java.lang.String r6, org.json.JSONObject r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /*
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = X.C015Q.LIZ()
            if (r0 != 0) goto Lc
            return
        Lc:
            X.0ck8 r1 = new X.0ck8
            r1.<init>(r4)
            r3 = 0
            if (r5 == 0) goto Ld9
            java.lang.String r0 = r5.getAid()
        L18:
            r1.LJ = r0
            r1.LJFF = r6
            if (r5 == 0) goto L30
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r5.getAnchorInfo()
            if (r0 == 0) goto L30
            java.lang.Integer r0 = r0.getType()
            if (r0 == 0) goto L30
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto L32
        L30:
            java.lang.String r0 = ""
        L32:
            r1.LJI = r0
            boolean r0 = X.C1028830clq.LJ(r7)
            if (r0 == 0) goto Ld5
            java.lang.String r0 = "comment_cart_tag"
        L3c:
            r1.LJII = r0
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r5)
            r4 = 0
            if (r0 == 0) goto Ld2
            int r0 = r0.getAdType()
        L49:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1.LJIIIIZZ = r0
            r2 = 1
            if (r5 == 0) goto Ld0
            boolean r0 = r5.isAd()
            if (r0 != r2) goto L6c
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r5)
            if (r0 == 0) goto Lce
            java.lang.Long r0 = r0.getCreativeId()
            if (r0 == 0) goto Lce
            java.lang.String r0 = r0.toString()
        L68:
            r1.LJIIIZ = r0
            if (r5 == 0) goto Ld0
        L6c:
            java.lang.String r0 = r5.getAuthorUid()
        L70:
            r1.LJIIJ = r0
            if (r5 == 0) goto L7e
            com.ss.android.ugc.aweme.commerce.model.SimplePromotion r0 = r5.getPromotion()
            if (r0 == 0) goto L7e
            java.lang.String r3 = r0.getProductId()
        L7e:
            r1.LJIIJJI = r3
            r1.LJIIL = r8
            r1.LJIILIIL = r9
            r1.LJIILJJIL = r10
            boolean r0 = X.C1027020civ.LIZ()
            if (r0 == 0) goto Lc2
            if (r5 == 0) goto Lcb
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r5.getAnchorInfo()
            if (r0 == 0) goto Lcb
            java.lang.String r0 = r0.getExtra()
            if (r0 == 0) goto Lcb
            int r0 = r0.length()
            if (r0 != 0) goto Lc9
            r0 = 1
        La1:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        La5:
            r1.LJIILLIIL = r0
            if (r5 == 0) goto Lc6
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r5.commonAnchor
            if (r0 == 0) goto Lc6
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo
            if (r0 == 0) goto Lc6
            java.lang.String r0 = r0.extra
            if (r0 == 0) goto Lc6
            int r0 = r0.length()
            if (r0 != 0) goto Lbc
            r4 = 1
        Lbc:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
        Lc0:
            r1.LJIILL = r0
        Lc2:
            r1.LJI()
            return
        Lc6:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            goto Lc0
        Lc9:
            r0 = 0
            goto La1
        Lcb:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            goto La5
        Lce:
            r0 = r3
            goto L68
        Ld0:
            r0 = r3
            goto L70
        Ld2:
            r0 = 0
            goto L49
        Ld5:
            java.lang.String r0 = "video_cart_tag"
            goto L3c
        Ld9:
            r0 = r3
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1027780ck9.LIZ(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, org.json.JSONObject, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
