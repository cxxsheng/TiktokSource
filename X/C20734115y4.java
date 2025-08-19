package X;

import android.os.Handler;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15y4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20734115y4 extends AbstractC20734715yA {
    public final String LJIIIZ;
    public final UrlModel LJIIJ;
    public final ImageUrlStruct LJIIJJI;
    public final Handler LJIIL;

    @Override // X.AbstractC20734715yA
    public final ImageUrlStruct LIZJ() {
        return this.LJIIJJI;
    }

    @Override // X.AbstractC20734715yA
    public final String LIZLLL() {
        return this.LJIIIZ;
    }

    @Override // X.AbstractC20734715yA
    public final UrlModel LJ() {
        return this.LJIIJ;
    }

    @Override // X.AbstractC20734715yA
    public final boolean LIZ() {
        return this.LJII.LIZIZ(this);
    }

    @Override // X.AbstractC20734715yA
    public final void LJFF(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LJIIL.post(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C20734115y4(X.C20726215wn r8, com.ss.ugc.aweme.ImageUrlStruct r9, com.ss.android.ugc.bytex.async.stack.TransmitHandler r10, X.C20733515xy r11) {
        /*
            r7 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "handler"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r7.<init>()
            java.lang.String r2 = ""
            r7.LJIIIZ = r2
            X.15yN r0 = new X.15yN
            r0.<init>(r7)
            java.lang.String r1 = "<set-?>"
            r7.LJIIIIZZ = r0
            r7.LJIIL = r10
            X.15y5 r0 = new X.InterfaceC20737215yZ() { // from class: X.15y5
                public static final java.lang.String LIZIZ = com.bytedance.android.ug.UGFileUtilsKt.getStorageDir("/share/multiImage", false);
                public static final java.lang.Object LIZJ = new java.lang.Object();

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20734215y5.<init>():void");
                }

                static {
                    /*
                        X.15y5 r0 = new X.15y5
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.15y5) X.15y5.LIZ X.15y5
                        java.lang.String r1 = "/share/multiImage"
                        r0 = 0
                        java.lang.String r0 = com.bytedance.android.ug.UGFileUtilsKt.getStorageDir(r1, r0)
                        X.C20734215y5.LIZIZ = r0
                        java.lang.Object r0 = new java.lang.Object
                        r0.<init>()
                        X.C20734215y5.LIZJ = r0
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20734215y5.<clinit>():void");
                }

                @Override // X.InterfaceC20737215yZ
                public final boolean LIZIZ(X.AbstractC20734715yA r10) {
                    /*
                        r9 = this;
                        java.lang.String r0 = "task"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                        X.15yO r0 = r10.LJIIIIZZ
                        X.15yc r1 = r0.LIZIZ
                        X.15yY r0 = X.C20737115yY.LIZ
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        r6 = 0
                        if (r0 == 0) goto Laa
                        java.lang.String r0 = "/Camera"
                        r3 = 1
                        java.lang.String r0 = com.bytedance.android.ug.UGFileUtilsKt.getExternalStorageDirectory(r0, r3, r3)
                        java.lang.Object r8 = X.C20734215y5.LIZJ
                        monitor-enter(r8)
                        java.lang.String r7 = r10.LIZJ     // Catch: java.lang.Throwable -> La7
                        java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> La7
                        r4.append(r0)     // Catch: java.lang.Throwable -> La7
                        java.lang.String r0 = java.io.File.separator     // Catch: java.lang.Throwable -> La7
                        r4.append(r0)     // Catch: java.lang.Throwable -> La7
                        java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> La7
                        long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> La7
                        r2.append(r0)     // Catch: java.lang.Throwable -> La7
                        X.15y4 r10 = (X.C20734115y4) r10     // Catch: java.lang.Throwable -> La7
                        java.lang.String r0 = r10.LJIIIZ     // Catch: java.lang.Throwable -> La7
                        r2.append(r0)     // Catch: java.lang.Throwable -> La7
                        java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Throwable -> La7
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> La7
                        java.lang.String r0 = "share_"
                        r1.append(r0)     // Catch: java.lang.Throwable -> La7
                        java.lang.String r0 = com.bytedance.common.utility.DigestUtils.md5Hex(r2)     // Catch: java.lang.Throwable -> La7
                        r1.append(r0)     // Catch: java.lang.Throwable -> La7
                        java.lang.String r0 = ".mp4"
                        r1.append(r0)     // Catch: java.lang.Throwable -> La7
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> La7
                        r4.append(r0)     // Catch: java.lang.Throwable -> La7
                        java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r4)     // Catch: java.lang.Throwable -> La7
                        com.bytedance.android.ug.UGPermissionsCert r0 = com.bytedance.android.ug.UGPermissionsCert.LIZ     // Catch: java.lang.Throwable -> La7
                        r0.getClass()     // Catch: java.lang.Throwable -> La7
                        com.bytedance.bpea.cert.token.TokenCert r0 = com.bytedance.android.ug.UGPermissionsCert.LJIJI     // Catch: java.lang.Throwable -> La7
                        boolean r4 = com.bytedance.android.ug.UGFileUtilsKt.copyFile(r7, r5, r3, r0)     // Catch: java.lang.Throwable -> La7
                        java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> La7
                        r2.<init>(r7)     // Catch: java.lang.Throwable -> La7
                        long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> La7
                        r2.setLastModified(r0)     // Catch: java.lang.Throwable -> La7
                        java.lang.String r3 = "DownLoadExecutor"
                        java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> La7
                        java.lang.String r0 = "copy isFinish: "
                        r2.append(r0)     // Catch: java.lang.Throwable -> La7
                        r2.append(r4)     // Catch: java.lang.Throwable -> La7
                        java.lang.String r0 = " src file length: "
                        r2.append(r0)     // Catch: java.lang.Throwable -> La7
                        long r0 = com.bytedance.android.ug.UGFileUtilsKt.fileLength(r7, r6)     // Catch: java.lang.Throwable -> La7
                        r2.append(r0)     // Catch: java.lang.Throwable -> La7
                        java.lang.String r0 = " dec file length: "
                        r2.append(r0)     // Catch: java.lang.Throwable -> La7
                        long r0 = com.bytedance.android.ug.UGFileUtilsKt.fileLength(r5, r6)     // Catch: java.lang.Throwable -> La7
                        r2.append(r0)     // Catch: java.lang.Throwable -> La7
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Throwable -> La7
                        r0 = 4
                        com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r3, r1)     // Catch: java.lang.Throwable -> La7
                        monitor-exit(r8)
                        return r4
                    La7:
                        r0 = move-exception
                        monitor-exit(r8)
                        throw r0
                    Laa:
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20734215y5.LIZIZ(X.15yA):boolean");
                }

                @Override // X.InterfaceC20737215yZ
                public final void LIZ(X.AbstractC20734715yA r9, X.C20736215yP r10) {
                    /*
                        r8 = this;
                        java.lang.String r0 = "task"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        com.ss.android.ugc.aweme.base.model.UrlModel r4 = r9.LJ()
                        com.ss.ugc.aweme.ImageUrlStruct r7 = r9.LIZJ()
                        java.lang.String r3 = r9.LIZLLL()
                        java.lang.String r6 = ""
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)
                        r2 = 1
                        if (r0 == 0) goto L1e
                        r10.LJ(r2, r9)
                        return
                    L1e:
                        com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager r0 = com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager.INSTANCE
                        com.ss.android.ugc.aweme.download.component_api.service.IDownloadService r0 = r0.getDownloadService()
                        com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask r5 = r0.with(r3)
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = com.bytedance.common.utility.DigestUtils.md5Hex(r3)
                        r1.append(r0)
                        java.lang.String r0 = ".temp"
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r5.name(r0)
                        java.lang.String r0 = X.C20734215y5.LIZIZ
                        r5.savePath(r0)
                        java.lang.String r0 = "ug_image_share"
                        r5.monitorScene(r0)
                        int r0 = r9.LIZIZ
                        r5.retryCount(r0)
                        X.15yI r0 = new X.15yI
                        r0.<init>(r9, r10)
                        r5.subThreadListener(r0)
                        r5.autoRemoveListener(r2)
                        if (r4 == 0) goto L9a
                        java.util.List r1 = r4.getUrlList()
                        r4 = 0
                        if (r1 == 0) goto L93
                        java.util.ArrayList r3 = new java.util.ArrayList
                        r0 = 10
                        int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
                        r3.<init>(r0)
                        java.util.Iterator r2 = r1.iterator()
                    L71:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto L92
                        java.lang.Object r0 = r2.next()
                        java.lang.String r0 = (java.lang.String) r0
                        if (r7 == 0) goto L90
                        com.ss.android.ugc.aweme.feed.model.Video r1 = r7.video
                    L81:
                        java.lang.String r0 = X.C20050113Qi.LIZJ(r0)
                        java.lang.String r0 = X.C20737715ye.LIZIZ(r0, r1)
                        if (r0 != 0) goto L8c
                        r0 = r6
                    L8c:
                        r3.add(r0)
                        goto L71
                    L90:
                        r1 = r4
                        goto L81
                    L92:
                        r4 = r3
                    L93:
                        r5.LIZJ(r4)
                        int r0 = r9.LIZIZ
                        r5.LJJIJIIJIL = r0
                    L9a:
                        com.ss.android.ugc.aweme.download.component_api.DownloadScene r0 = com.ss.android.ugc.aweme.download.component_api.DownloadScene.VIDEO
                        r5.download(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20734215y5.LIZ(X.15yA, X.15yP):void");
                }
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r7.LJII = r0
            int r0 = r8.LIZJ
            if (r0 <= 0) goto L2e
            r7.LIZIZ = r0
        L2e:
            r4 = 0
            r7.LJ = r4
            com.ss.android.ugc.aweme.feed.model.Video r3 = r9.video
            if (r3 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r6 = r3.getPlayAddrH264()
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r3.getDownloadAddr()
            r1 = 1
            if (r3 == 0) goto La0
            boolean r0 = r3.hasEndWaterMark()
            if (r0 != r1) goto L8b
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r3.getSuffixLogoDownloadAddr()
            if (r1 == 0) goto Laf
            java.util.List r0 = r1.getUrlList()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 != 0) goto Laf
            r7.LJIIJ = r1
        L58:
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r7.LJIIJ
            if (r1 == 0) goto L77
            java.util.List r0 = r1.getUrlList()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 != 0) goto L77
            java.util.List r0 = r1.getUrlList()
            if (r0 == 0) goto L74
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L75
        L74:
            r0 = r2
        L75:
            r7.LJIIIZ = r0
        L77:
            java.lang.String r0 = r7.LJIIIZ
            java.lang.String r0 = X.C20050113Qi.LIZJ(r0)
            java.lang.String r0 = X.C20737715ye.LIZIZ(r0, r3)
            if (r0 == 0) goto L84
            r2 = r0
        L84:
            r7.LJIIIZ = r2
            r7.LJIIJJI = r9
            r7.LJFF = r11
        L8a:
            return
        L8b:
            boolean r0 = r3.isHasWaterMark()
            if (r0 != r1) goto La0
            if (r5 == 0) goto Lb0
            java.util.List r0 = r5.getUrlList()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 != 0) goto Lb0
            r7.LJIIJ = r5
            goto L58
        La0:
            if (r6 == 0) goto L8a
            java.util.List r0 = r6.getUrlList()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 != 0) goto L8a
            r7.LJIIJ = r6
            goto L58
        Laf:
            return
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20734115y4.<init>(X.15wn, com.ss.ugc.aweme.ImageUrlStruct, com.ss.android.ugc.bytex.async.stack.TransmitHandler, X.15xy):void");
    }
}
