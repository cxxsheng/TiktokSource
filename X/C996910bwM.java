package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyLynxImageMemoryPreloadExp;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0bwM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996910bwM {
    public static final boolean LIZ(UrlModel urlModel) {
        String str;
        if (urlModel == null) {
            return true;
        }
        List<String> urlList = urlModel.getUrlList();
        if (urlList == null || (str = urlList.get(0)) == null) {
            str = "";
        }
        String queryParameter = Uri.parse(str).getQueryParameter("x-expires");
        if (queryParameter == null || Long.parseLong(queryParameter) < TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis())) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(boolean z) {
        Integer numLIZLLL;
        Integer numLIZLLL2;
        Integer numLIZLLL3;
        NearbyLynxImageMemoryPreloadExp.LIZ.getClass();
        if (!NearbyLynxImageMemoryPreloadExp.LIZ() || ((numLIZLLL = NearbyLynxImageMemoryPreloadExp.LIZIZ().LIZLLL()) != null && numLIZLLL.intValue() == 0)) {
            return false;
        }
        if (z) {
            Integer numLIZLLL4 = NearbyLynxImageMemoryPreloadExp.LIZIZ().LIZLLL();
            if ((numLIZLLL4 != null && numLIZLLL4.intValue() == 1) || ((numLIZLLL3 = NearbyLynxImageMemoryPreloadExp.LIZIZ().LIZLLL()) != null && numLIZLLL3.intValue() == 3)) {
                return true;
            }
        } else {
            Integer numLIZLLL5 = NearbyLynxImageMemoryPreloadExp.LIZIZ().LIZLLL();
            if ((numLIZLLL5 != null && numLIZLLL5.intValue() == 2) || ((numLIZLLL2 = NearbyLynxImageMemoryPreloadExp.LIZIZ().LIZLLL()) != null && numLIZLLL2.intValue() == 3)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            java.lang.String r0 = "curAweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r5.isImage()
            r4 = 0
            if (r0 == 0) goto L43
            java.util.List r1 = r5.getImageInfos()
            if (r1 != 0) goto L22
            X.0cCT r3 = X.C1006900cCT.LIZLLL
        L14:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.LIZ
            X.08hE r0 = X.C2227308hI.LIZ(r0)
            com.bytedance.lighten.core.LightenImageRequestBuilder r0 = com.bytedance.lighten.core.Lighten.load(r0)
            r0.LIZIZ()
            return
        L22:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L2b
            X.0cCT r3 = X.C1006900cCT.LIZLLL
            goto L14
        L2b:
            java.lang.Object r0 = r1.get(r4)
            com.ss.android.ugc.aweme.feed.model.ImageInfo r0 = (com.ss.android.ugc.aweme.feed.model.ImageInfo) r0
            X.0cCT r3 = new X.0cCT
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = r0.getLabelLarge()
            int r1 = r0.getWidth()
            int r0 = r0.getHeight()
            r3.<init>(r1, r2, r0)
            goto L14
        L43:
            com.ss.android.ugc.aweme.feed.model.Video r3 = r5.getVideo()
            if (r3 != 0) goto L4c
            X.0cCT r3 = X.C1006900cCT.LIZLLL
            goto L14
        L4c:
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = r3.getCover()
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r3.getResetCover()
            boolean r0 = X.C996940bwP.LIZ(r1)
            if (r0 == 0) goto L5b
            r2 = r1
        L5b:
            if (r2 == 0) goto L81
            java.lang.Integer r0 = r2.getWidth()
            if (r0 == 0) goto L8f
            int r1 = r0.intValue()
        L67:
            java.lang.Integer r0 = r2.getHeight()
            if (r0 == 0) goto L71
            int r4 = r0.intValue()
        L71:
            if (r1 <= 0) goto L81
            if (r4 <= 0) goto L81
            com.ss.android.ugc.aweme.feed.model.hangout.HangoutClientExtra r0 = r5.getHangoutClientExtra()
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.feed.model.hangout.HangoutPublishInfo r0 = r0.LJFF()
            if (r0 == 0) goto L89
        L81:
            int r1 = r3.getWidth()
            int r4 = r3.getHeight()
        L89:
            X.0cCT r3 = new X.0cCT
            r3.<init>(r1, r2, r4)
            goto L14
        L8f:
            r1 = 0
            if (r2 == 0) goto L71
            goto L67
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C996910bwM.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006a A[Catch: all -> 0x009f, TryCatch #0 {all -> 0x009f, blocks: (B:8:0x001b, B:10:0x0021, B:15:0x002e, B:17:0x0034, B:18:0x003a, B:20:0x0042, B:22:0x0051, B:24:0x0059, B:26:0x0063, B:28:0x006a, B:30:0x0075, B:32:0x007b, B:33:0x0081, B:34:0x0098), top: B:38:0x001b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard r6, boolean r7) {
        /*
            java.lang.String r0 = "nearbyC2DynamicCard"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.List r0 = r6.getPreloadCovers()
            if (r0 == 0) goto Lb4
            java.util.Iterator r6 = r0.iterator()
        Lf:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lb4
            java.lang.Object r5 = r6.next()
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = (com.ss.android.ugc.aweme.base.model.UrlModel) r5
            boolean r0 = LIZ(r5)     // Catch: java.lang.Throwable -> L9f
            if (r0 != 0) goto L98
            boolean r0 = LIZLLL(r7)     // Catch: java.lang.Throwable -> L9f
            r4 = 0
            r2 = 0
            if (r0 == 0) goto L4f
            if (r5 == 0) goto L2c
            goto L2e
        L2c:
            r1 = r2
            goto L3a
        L2e:
            java.util.List r0 = r5.getUrlList()     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto L2c
            java.lang.Object r1 = r0.get(r4)     // Catch: java.lang.Throwable -> L9f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L9f
        L3a:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Throwable -> L9f
            com.facebook.datasource.DataSource r2 = com.lynx.fresco.FrescoImagePrefetchHelper.prefetchImageToBitmapCache(r1, r0, r2)     // Catch: java.lang.Throwable -> L9f
            if (r2 == 0) goto L98
            X.0bzR r1 = new X.0bzR     // Catch: java.lang.Throwable -> L9f
            r1.<init>()     // Catch: java.lang.Throwable -> L9f
            com.facebook.common.executors.UiThreadImmediateExecutorService r0 = com.facebook.common.executors.UiThreadImmediateExecutorService.getInstance()     // Catch: java.lang.Throwable -> L9f
            r2.subscribe(r1, r0)     // Catch: java.lang.Throwable -> L9f
            goto L98
        L4f:
            if (r7 != 0) goto L6a
            com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyLynxImageMemoryPreloadExp r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyLynxImageMemoryPreloadExp.LIZ     // Catch: java.lang.Throwable -> L9f
            boolean r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyLynxImageMemoryPreloadExp.LIZ()     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto L98
            X.0bZF r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyLynxImageMemoryPreloadExp.LIZIZ()     // Catch: java.lang.Throwable -> L9f
            java.lang.Integer r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto L98
            int r1 = r0.intValue()     // Catch: java.lang.Throwable -> L9f
            r0 = 1
            if (r1 != r0) goto L98
        L6a:
            java.lang.String r3 = "preloadLynxCover"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9f
            r0.<init>()     // Catch: java.lang.Throwable -> L9f
            java.lang.String r1 = "磁盘缓存，feed Lynx封面: "
            if (r5 == 0) goto L81
            java.util.List r0 = r5.getUrlList()     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto L81
            java.lang.Object r2 = r0.get(r4)     // Catch: java.lang.Throwable -> L9f
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L9f
        L81:
            java.lang.String r0 = O.O.C(r1, r2)     // Catch: java.lang.Throwable -> L9f
            com.ss.android.ugc.aweme.utils.Logger.d(r3, r0)     // Catch: java.lang.Throwable -> L9f
            X.08hE r0 = X.C2227308hI.LIZ(r5)     // Catch: java.lang.Throwable -> L9f
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)     // Catch: java.lang.Throwable -> L9f
            X.0btE r0 = new X.0btE     // Catch: java.lang.Throwable -> L9f
            r0.<init>()     // Catch: java.lang.Throwable -> L9f
            r1.loadBitmap(r0)     // Catch: java.lang.Throwable -> L9f
        L98:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9f
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L9f
            goto Lf
        L9f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.bi.c2.pre1.nea114"
            java.lang.String r0 = "prelycov"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            goto Lf
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C996910bwM.LIZJ(com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard, boolean):void");
    }
}
