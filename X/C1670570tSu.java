package X;

import com.ss.android.ugc.aweme.pile.SizeLimitLinkedHashMap;

/* renamed from: X.0tSu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670570tSu {
    public static final SizeLimitLinkedHashMap<String, Boolean> LIZ = new SizeLimitLinkedHashMap<>(3);

    /* JADX WARN: Removed duplicated region for block: B:43:0x008e A[PHI: r3
      0x008e: PHI (r3v1 boolean) = (r3v0 boolean), (r3v3 boolean), (r3v3 boolean), (r3v3 boolean) binds: [B:41:0x008b, B:25:0x0059, B:27:0x0063, B:29:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r7, java.lang.String r8, X.C1670580tSv r9, androidx.fragment.app.FragmentActivity r10, boolean r11) {
        /*
            java.lang.String r0 = "logData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r6 = 0
            if (r10 != 0) goto L9
            return r6
        L9:
            if (r7 == 0) goto L90
            java.lang.String r2 = r7.getAid()
            if (r2 == 0) goto L90
            if (r11 == 0) goto L28
            com.ss.android.ugc.aweme.pile.SizeLimitLinkedHashMap<java.lang.String, java.lang.Boolean> r1 = X.C1670570tSu.LIZ
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto L28
            java.lang.Object r0 = r1.get(r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L27
            boolean r6 = r0.booleanValue()
        L27:
            return r6
        L28:
            com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService r1 = com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService.INSTANCE
            java.lang.String r0 = r9.LIZJ
            boolean r5 = r1.isPinchStablePage(r10, r0)
            com.ss.android.ugc.aweme.feed.experiment.FeedVerticalColouringExperiment$VerticalColouringConfigure r4 = com.ss.android.ugc.aweme.feed.experiment.FeedVerticalColouringExperiment.LIZ()
            com.ss.android.ugc.aweme.feed.helper.FeedScreenAdaptVn r1 = com.ss.android.ugc.aweme.feed.helper.FeedScreenAdaptVn.LJII
            r1.getClass()
            if (r8 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.model.Video r0 = r7.getVideo()
            if (r0 == 0) goto L8a
            java.util.HashMap<java.lang.String, java.util.WeakHashMap<com.ss.android.ugc.aweme.feed.model.Aweme, X.13hd>> r0 = r1.LIZIZ
            java.lang.Object r0 = r0.get(r8)
            java.util.WeakHashMap r0 = (java.util.WeakHashMap) r0
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r0.get(r7)
            X.13hd r0 = (X.C20122613hd) r0
            if (r0 == 0) goto L8a
            boolean r3 = r0.LIZLLL
        L55:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r7.getVideo()
            if (r0 == 0) goto L8e
            java.util.HashMap<java.lang.String, java.util.WeakHashMap<com.ss.android.ugc.aweme.feed.model.Aweme, X.13hd>> r0 = r1.LIZIZ
            java.lang.Object r0 = r0.get(r8)
            java.util.WeakHashMap r0 = (java.util.WeakHashMap) r0
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r0.get(r7)
            X.13hd r0 = (X.C20122613hd) r0
            if (r0 == 0) goto L8e
            org.json.JSONObject r1 = r0.LJI
        L6f:
            boolean r0 = r4.getVerticalEnable()
            if (r0 == 0) goto L80
            if (r3 == 0) goto L80
            if (r5 != 0) goto L80
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.FeedColouringOptExperiment.LIZIZ(r1, r9)
            if (r0 != 0) goto L80
            r6 = 1
        L80:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r6)
            com.ss.android.ugc.aweme.pile.SizeLimitLinkedHashMap<java.lang.String, java.lang.Boolean> r0 = X.C1670570tSu.LIZ
            r0.put(r2, r1)
            return r6
        L8a:
            r3 = 0
            if (r8 == 0) goto L8e
            goto L55
        L8e:
            r1 = 0
            goto L6f
        L90:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1670570tSu.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, X.0tSv, androidx.fragment.app.FragmentActivity, boolean):boolean");
    }
}
