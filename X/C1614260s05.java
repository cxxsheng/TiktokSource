package X;

import com.bytedance.android.live.api.IImageModel;
import io.reactivex.ObservableOnSubscribe;

/* renamed from: X.0s05, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final /* synthetic */ class C1614260s05 implements ObservableOnSubscribe {
    public final /* synthetic */ boolean LIZ = false;
    public final /* synthetic */ IImageModel LIZIZ;
    public final /* synthetic */ int LIZJ;
    public final /* synthetic */ int LIZLLL;

    public /* synthetic */ C1614260s05(IImageModel iImageModel, int i, int i2) {
        this.LIZIZ = iImageModel;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    @Override // io.reactivex.ObservableOnSubscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void subscribe(final io.reactivex.ObservableEmitter r10) {
        /*
            r9 = this;
            boolean r0 = r9.LIZ
            com.bytedance.android.live.api.IImageModel r7 = r9.LIZIZ
            int r2 = r9.LIZJ
            int r1 = r9.LIZLLL
            r8 = 0
            if (r0 == 0) goto L1e
            com.facebook.datasource.DataSource r0 = com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LIZ(r7, r2, r1, r0, r8)
        Lf:
            if (r0 == 0) goto L55
            X.0L40 r2 = new X.0L40
            r2.<init>()
            java.util.concurrent.ExecutorService r1 = com.bytedance.common.utility.concurrent.TTExecutors.getNormalExecutor()
            r0.subscribe(r2, r1)
            return
        L1e:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            com.facebook.imagepipeline.request.ImageRequest[] r6 = com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LIZJ(r7, r2, r1, r0, r8)
            if (r6 == 0) goto L55
            int r0 = r6.length
            if (r0 == 0) goto L55
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r4 = r6.length
            r3 = 0
        L30:
            if (r3 >= r4) goto L46
            r2 = r6[r3]
            if (r2 == 0) goto L43
            com.facebook.imagepipeline.core.ImagePipeline r1 = com.facebook.drawee.backends.pipeline.Fresco.getImagePipeline()
            com.facebook.imagepipeline.request.ImageRequest$RequestLevel r0 = com.facebook.imagepipeline.request.ImageRequest.RequestLevel.FULL_FETCH
            com.facebook.common.internal.Supplier r0 = r1.getDataSourceSupplier(r2, r8, r0)
            r5.add(r0)
        L43:
            int r3 = r3 + 1
            goto L30
        L46:
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L55
            com.facebook.datasource.FirstAvailableDataSourceSupplier r0 = com.facebook.datasource.FirstAvailableDataSourceSupplier.create(r5)
            com.facebook.datasource.DataSource r0 = r0.get()
            goto Lf
        L55:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Cannot build requests from imageModel: "
            r1.append(r0)
            if (r7 == 0) goto L74
            java.lang.String r0 = r7.toString()
        L66:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            r10.onError(r2)
            return
        L74:
            java.lang.String r0 = ""
            goto L66
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1614260s05.subscribe(io.reactivex.ObservableEmitter):void");
    }
}
