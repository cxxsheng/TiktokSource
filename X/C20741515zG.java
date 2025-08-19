package X;

import android.text.TextPaint;

/* renamed from: X.15zG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20741515zG {
    public static final TextPaint LIZ = new TextPaint();

    /* JADX WARN: Removed duplicated region for block: B:29:0x0060 A[PHI: r0
      0x0060: PHI (r0v11 java.lang.String) = (r0v10 java.lang.String), (r0v15 java.lang.String) binds: [B:27:0x0059, B:21:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.util.List r5) {
        /*
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            if (r5 == 0) goto L71
            java.util.Iterator r5 = r5.iterator()
        Lb:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r3 = r5.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = (com.ss.android.ugc.aweme.feed.model.Aweme) r3
            boolean r0 = r3.isLive()
            r2 = 0
            if (r0 == 0) goto L62
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r3.getLiveRoom()
            if (r0 == 0) goto L6f
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getOwner()
            if (r0 == 0) goto L6f
            java.lang.String r0 = r0.getNickName()
        L2e:
            r4.append(r0)
            boolean r0 = r3.isLive()
            if (r0 == 0) goto L57
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r3.getLiveRoom()
            if (r0 == 0) goto L49
            com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData r0 = r0.getExposeData()
            if (r0 == 0) goto L49
            java.lang.String r0 = r0.getPreviewIntro()
            if (r0 != 0) goto L60
        L49:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r3.getLiveRoom()
            if (r0 == 0) goto L53
            java.lang.String r2 = r0.getTitle()
        L53:
            r4.append(r2)
            goto Lb
        L57:
            java.lang.String r0 = r3.previewTitle
            if (r0 != 0) goto L60
            java.lang.String r2 = r3.getDesc()
            goto L53
        L60:
            r2 = r0
            goto L53
        L62:
            com.ss.android.ugc.aweme.profile.model.User r1 = r3.getAuthor()
            if (r1 == 0) goto L6f
            java.lang.String r0 = ""
            java.lang.String r0 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZIZ(r1, r0)
            goto L2e
        L6f:
            r0 = r2
            goto L2e
        L71:
            int r0 = r4.length()
            r3 = 0
            if (r0 == 0) goto L88
            int r2 = r4.length()
            android.text.TextPaint r1 = X.C20741515zG.LIZ
            r0 = 2147483647(0x7fffffff, float:NaN)
            android.text.StaticLayout$Builder r0 = android.text.StaticLayout.Builder.obtain(r4, r3, r2, r1, r0)
            r0.build()
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20741515zG.LIZ(java.util.List):void");
    }
}
