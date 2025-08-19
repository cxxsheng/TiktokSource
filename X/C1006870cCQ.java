package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* renamed from: X.0cCQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1006870cCQ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(UrlModel urlModel) {
        List<String> urlList;
        String str;
        if (urlModel == null || (urlList = urlModel.getUrlList()) == null || urlList.isEmpty() || (str = urlList.get(0)) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1006880cCR LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            if (r4 != 0) goto L5
            X.0cCR r0 = X.C1006880cCR.LIZLLL
            return r0
        L5:
            com.ss.android.ugc.aweme.feed.model.Video r4 = r4.getVideo()
            if (r4 != 0) goto Le
            X.0cCR r0 = X.C1006880cCR.LIZLLL
            return r0
        Le:
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = r4.getCover()
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r4.getResetCover()
            boolean r0 = LIZ(r1)
            if (r0 == 0) goto L1d
            r3 = r1
        L1d:
            r2 = 0
            if (r3 == 0) goto L38
            java.lang.Integer r0 = r3.getWidth()
            if (r0 == 0) goto L46
            int r1 = r0.intValue()
        L2a:
            java.lang.Integer r0 = r3.getHeight()
            if (r0 == 0) goto L34
            int r2 = r0.intValue()
        L34:
            if (r1 <= 0) goto L38
            if (r2 > 0) goto L40
        L38:
            int r1 = r4.getWidth()
            int r2 = r4.getHeight()
        L40:
            X.0cCR r0 = new X.0cCR
            r0.<init>(r1, r3, r2)
            return r0
        L46:
            r1 = 0
            if (r3 == 0) goto L34
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1006870cCQ.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme):X.0cCR");
    }
}
