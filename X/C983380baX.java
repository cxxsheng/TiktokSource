package X;

/* renamed from: X.0baX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983380baX {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039 A[PHI: r4 r5
      0x0039: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:17:0x0036, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:17:0x0036, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C979930bUy LIZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r6) {
        /*
            java.lang.String r0 = "pageType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = X.C1006140cBF.LJIIL(r6)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L43
            java.lang.String r2 = X.C1006140cBF.LIZLLL(r6)
        L13:
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r0 = X.C1006140cBF.LJIIJ(r6)
            if (r0 == 0) goto L41
            r3 = 1
        L1a:
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r1 = X.C1006140cBF.LJIIJ(r6)
            java.lang.String r0 = ""
            if (r1 != 0) goto L30
            r4 = r0
        L23:
            r5 = r0
            if (r1 != 0) goto L39
            r6 = 0
        L27:
            X.0bUy r1 = new X.0bUy
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        L30:
            java.lang.String r4 = r1.getName()
            java.lang.String r5 = r1.roamCityCode
            if (r5 != 0) goto L39
            goto L23
        L39:
            boolean r0 = r1.isL3
            if (r0 == 0) goto L3f
            r6 = 3
            goto L27
        L3f:
            r6 = 2
            goto L27
        L41:
            r3 = 0
            goto L1a
        L43:
            java.lang.String r2 = X.C1006140cBF.LJIIL(r6)
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C983380baX.LIZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType):X.0bUy");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C979950bV0 LIZIZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r8, boolean r9) {
        /*
            java.lang.String r0 = "pageType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r3 = ""
            r2 = 0
            if (r9 == 0) goto Lcc
            X.0c0G r0 = X.C999330c0G.LIZ
            r0.getClass()
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            com.ss.android.ugc.aweme.feed.model.nearby.SkylightCapsule r0 = X.C999330c0G.LIZJ
            if (r0 == 0) goto L1e
            java.lang.String r1 = r0.getOuterShowReq()
            if (r1 != 0) goto L1f
        L1e:
            r1 = r3
        L1f:
            java.lang.String r0 = "outer_show_req"
            r4.put(r0, r1)
            java.lang.String r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r4)
        L28:
            boolean r0 = X.C989900bl3.LJIILIIL(r8)
            r7 = 1
            r5 = 0
            if (r0 == 0) goto La2
            X.0brK r0 = X.C989900bl3.LJIIL(r8)
            if (r0 == 0) goto La0
            int r0 = r0.LJJIJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L3c:
            int r0 = X.C547560LSt.LIZIZ(r5, r0)
            if (r0 <= 0) goto L54
            X.0brK r0 = X.C989900bl3.LJIIL(r8)
            if (r0 == 0) goto L9e
            int r0 = r0.LJJIJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L4e:
            int r6 = X.C547560LSt.LIZIZ(r5, r0)
        L52:
            if (r6 != 0) goto L64
        L54:
            X.0brK r0 = X.C989900bl3.LJIIL(r8)
            if (r0 == 0) goto L9c
            int r0 = r0.LJJIJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L60:
            int r6 = X.C547560LSt.LIZIZ(r5, r0)
        L64:
            boolean r0 = X.C989900bl3.LJIILJJIL(r8)
            if (r0 == 0) goto L9a
            X.0brK r0 = X.C989900bl3.LJIIL(r8)
            if (r0 == 0) goto L98
            java.lang.String r1 = r0.LJFF
        L72:
            if (r1 != 0) goto L75
            r1 = r3
        L75:
            int r0 = r1.length()
            if (r0 != 0) goto L96
            X.0brK r0 = X.C989900bl3.LJIIL(r8)
            if (r0 == 0) goto L86
            java.lang.String r0 = r0.LJJIL
            if (r0 == 0) goto L86
            r3 = r0
        L86:
            boolean r0 = X.C989900bl3.LJIILJJIL(r8)
            if (r0 == 0) goto L90
            java.lang.String r2 = X.C989900bl3.LIZ(r8)
        L90:
            X.0bV0 r0 = new X.0bV0
            r0.<init>(r4, r6, r3, r2)
            return r0
        L96:
            r3 = r1
            goto L86
        L98:
            r1 = r2
            goto L72
        L9a:
            r3 = r2
            goto L86
        L9c:
            r0 = r2
            goto L60
        L9e:
            r0 = r2
            goto L4e
        La0:
            r0 = r2
            goto L3c
        La2:
            r6 = 3
            boolean r0 = X.C1003980c7l.LJIIJJI(r6, r8)
            r1 = 2
            if (r0 == 0) goto Lac
            r6 = 2
            goto L64
        Lac:
            int r0 = X.C012M.LIZ
            if (r0 != r1) goto Lbb
            X.0brK r0 = X.C989900bl3.LJIIL(r8)
            if (r0 == 0) goto Lbb
            int r0 = r0.LJJI
            if (r0 != r7) goto Lbb
            goto L64
        Lbb:
            com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager r0 = com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager.LIZ
            int r0 = com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager.LJIIJJI(r8)
            boolean r0 = X.C1003980c7l.LJIIJJI(r0, r8)
            if (r0 == 0) goto L54
            int r6 = com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager.LJIIIZ(r8)
            goto L52
        Lcc:
            r4 = r2
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C983380baX.LIZIZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType, boolean):X.0bV0");
    }
}
