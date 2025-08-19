package X;

/* renamed from: X.0uC2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1698550uC2 {
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1698560uC3 LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r3 = 0
            if (r6 != 0) goto L4
            return r3
        L4:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            r5 = 0
            r4 = 1
            if (r0 == 0) goto L7a
            java.util.List r0 = r0.getBitRate()
            if (r0 == 0) goto L7a
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r4) goto L7a
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            if (r0 == 0) goto L7b
            java.util.List r0 = r0.getBitRate()
            if (r0 == 0) goto L7b
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.feed.model.BitRate r2 = (com.ss.android.ugc.aweme.feed.model.BitRate) r2
            if (r2 == 0) goto L7c
            java.lang.String r1 = r2.format
        L30:
            java.lang.String r0 = "mp4"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L7a
            X.0uC3 r3 = new X.0uC3
            r3.<init>()
            boolean r0 = r6.isSeriesAweme()
            r3.LJ = r0
            com.ss.ugc.aweme.EntVideoDetailStruct r0 = r6.entVideoDetail
            if (r0 == 0) goto L4c
            boolean r0 = r0.isEntEncryptVideo
            if (r0 != r4) goto L4c
            r5 = 1
        L4c:
            r3.LIZ = r5
            java.lang.String r1 = ""
            if (r2 == 0) goto L5e
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r2.getPlayAddr()
            if (r0 == 0) goto L5e
            java.lang.String r0 = r0.getaK()
            if (r0 != 0) goto L5f
        L5e:
            r0 = r1
        L5f:
            r3.LIZIZ = r0
            boolean r0 = X.C1693080u3D.LJIIIIZZ(r6)
            r3.LIZLLL = r0
            java.lang.String r0 = r6.getAid()
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            if (r0 == 0) goto L78
            java.lang.String r0 = r0.getVideoId()
            if (r0 == 0) goto L78
            r1 = r0
        L78:
            r3.LIZJ = r1
        L7a:
            return r3
        L7b:
            r2 = r3
        L7c:
            r1 = r3
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1698550uC2.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):X.0uC3");
    }
}
