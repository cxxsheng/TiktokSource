package X;

/* renamed from: X.0Fv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409680Fv9 {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a A[PHI: r2 r3
      0x004a: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v5 java.lang.String) binds: [B:24:0x0047, B:8:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r3v1 com.ss.android.ugc.aweme.base.model.UrlModel) = (r3v0 com.ss.android.ugc.aweme.base.model.UrlModel), (r3v4 com.ss.android.ugc.aweme.base.model.UrlModel) binds: [B:24:0x0047, B:8:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1140380ffl LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            X.0ffl r1 = new X.0ffl
            r7 = 0
            if (r8 == 0) goto L45
            java.lang.String r2 = r8.getAid()
            com.ss.android.ugc.aweme.feed.model.Video r0 = r8.getVideo()
            if (r0 == 0) goto L46
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = r0.getOriginCover()
        L13:
            com.ss.android.ugc.aweme.profile.model.User r0 = r8.getAuthor()
            if (r0 == 0) goto L4a
            java.lang.String r4 = r0.getNickname()
        L1d:
            java.lang.String r5 = r8.getAuthorUid()
        L21:
            boolean r0 = X.C21629519e6.LJJJIL(r8)
            r6 = r0 ^ 1
            if (r8 == 0) goto L41
            com.ss.android.ugc.aweme.profile.model.User r0 = r8.getAuthor()
            if (r0 == 0) goto L41
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getAvatarMedium()
            if (r0 == 0) goto L41
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L41
            java.lang.Object r7 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r7 = (java.lang.String) r7
        L41:
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        L45:
            r2 = r7
        L46:
            r3 = r7
            if (r8 == 0) goto L4a
            goto L13
        L4a:
            r4 = r7
            if (r8 != 0) goto L1d
            r5 = r7
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C409680Fv9.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):X.0ffl");
    }
}
