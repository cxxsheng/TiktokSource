package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* renamed from: X.0bwP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996940bwP {
    public static final boolean LIZ(UrlModel urlModel) {
        List<String> urlList;
        String str;
        if (urlModel == null || (urlList = urlModel.getUrlList()) == null || urlList.isEmpty() || (str = urlList.get(0)) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C1006900cCT LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            if (r5 != 0) goto L5
            X.0cCT r0 = X.C1006900cCT.LIZLLL
            return r0
        L5:
            com.ss.android.ugc.aweme.feed.model.Video r4 = r5.getVideo()
            if (r4 != 0) goto Le
            X.0cCT r0 = X.C1006900cCT.LIZLLL
            return r0
        Le:
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = r4.wannaCover
            if (r3 != 0) goto L16
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = r4.getCover()
        L16:
            r2 = 0
            if (r3 == 0) goto L3d
            java.lang.Integer r0 = r3.getWidth()
            if (r0 == 0) goto L4b
            int r1 = r0.intValue()
        L23:
            java.lang.Integer r0 = r3.getHeight()
            if (r0 == 0) goto L2d
            int r2 = r0.intValue()
        L2d:
            if (r1 <= 0) goto L3d
            if (r2 <= 0) goto L3d
            com.ss.android.ugc.aweme.feed.model.hangout.HangoutClientExtra r0 = r5.getHangoutClientExtra()
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.feed.model.hangout.HangoutPublishInfo r0 = r0.LJFF()
            if (r0 == 0) goto L45
        L3d:
            int r1 = r4.getWidth()
            int r2 = r4.getHeight()
        L45:
            X.0cCT r0 = new X.0cCT
            r0.<init>(r1, r3, r2)
            return r0
        L4b:
            r1 = 0
            if (r3 == 0) goto L2d
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C996940bwP.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme):X.0cCT");
    }
}
