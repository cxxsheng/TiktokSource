package Y;

import java.util.concurrent.Callable;

/* loaded from: classes32.dex */
public class ACallableS66S0300000_37 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        switch (this.$t) {
            case 0:
                return call$0();
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0112, code lost:
    
        if (r0 == null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.facebook.imagepipeline.image.EncodedImage call$0() {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS66S0300000_37.call$0():com.facebook.imagepipeline.image.EncodedImage");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS66S0300000_37 r6) {
        /*
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = (com.ss.android.ugc.aweme.base.model.UrlModel) r0
            java.util.List r1 = r0.getUrlList()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r1)
            r2 = 1
            java.lang.String r4 = "LiveWallPaperHelper"
            if (r0 == 0) goto L2d
            java.lang.Object r1 = r6.l2
            X.1BrI r1 = (X.C2222091BrI) r1
            r1.getClass()
            X.0zSh r0 = new X.0zSh
            r0.<init>(r1)
            com.ss.android.cloudcontrol.library.utils.Worker.postMain(r0)
            java.lang.String r0 = "copyVideoThumbnail fail, urlList is empty"
            com.ss.android.agilelogger.ALog.i(r4, r0)
            java.lang.String r0 = "urlList is empty"
            X.C20715015uz.LJIIIIZZ(r2, r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L2d:
            java.util.Iterator r5 = r1.iterator()
        L31:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lcc
            java.lang.Object r3 = r5.next()
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L31
            java.lang.String r0 = com.bytedance.lighten.core.LightenHelper.getImageFilePath(r3)
            boolean r1 = com.ss.android.ugc.aweme.video.FileHelper.LIZ(r0)
            if (r1 != 0) goto L5b
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto Lc9
            java.lang.String r2 = "my_profile_fresco_cache"
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto Lb4
            java.lang.String r0 = com.bytedance.lighten.core.LightenHelper.getImageFilePath(r3)
        L5b:
            boolean r1 = com.ss.android.ugc.aweme.video.FileHelper.LIZ(r0)
            if (r1 == 0) goto L31
            java.lang.String r1 = "/"
            int r1 = r0.lastIndexOf(r1)
            int r2 = r1 + 1
            if (r2 < 0) goto L31
            int r1 = r0.length()
            if (r2 >= r1) goto L31
            java.lang.String r3 = r0.substring(r2)
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 != 0) goto L31
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = X.C20715015uz.LIZIZ()
            r2.append(r1)
            r2.append(r3)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            boolean r1 = com.ss.android.ugc.aweme.video.FileHelper.LIZ(r3)
            if (r1 != 0) goto L99
            boolean r0 = com.ss.android.ugc.aweme.video.FileHelper.LIZIZ(r0, r3)
            if (r0 == 0) goto L31
        L99:
            java.lang.String r0 = "startDownloadVideoForLiveWallpaper"
            com.ss.android.agilelogger.ALog.i(r4, r0)
            java.lang.Object r2 = r6.l2
            X.1BrI r2 = (X.C2222091BrI) r2
            java.lang.Object r1 = r6.l1
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            r2.getClass()
            X.15xV r0 = new X.15xV
            r0.<init>()
            com.ss.android.cloudcontrol.library.utils.Worker.postMain(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        Lb4:
            X.0hbk r1 = com.bytedance.lighten.core.Lighten.LIZ()
            if (r1 == 0) goto Lc9
            android.net.Uri r0 = android.net.Uri.parse(r3)
            java.io.File r0 = r1.LIZIZ(r0, r2)
            if (r0 == 0) goto Lc9
            java.lang.String r0 = r0.getAbsolutePath()
            goto L5b
        Lc9:
            java.lang.String r0 = ""
            goto L5b
        Lcc:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS66S0300000_37.call$1(Y.ACallableS66S0300000_37):java.lang.Object");
    }

    public ACallableS66S0300000_37(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l2 = obj;
        this.l0 = obj3;
        this.l1 = obj2;
    }
}
