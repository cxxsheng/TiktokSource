package X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hBd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1198580hBd {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final InterfaceC1894670zIM callback, final String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1198670hBm.LIZ.getClass();
        ExecutorService executorServiceLIZ = C1198670hBm.LIZ();
        if (executorServiceLIZ != null) {
            executorServiceLIZ.execute(new Runnable() { // from class: X.0zIK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String storageDir = UGFileUtilsKt.getStorageDir("/share/image", false);
                    if (!FileHelper.LIZ(storageDir)) {
                        FileHelper.LIZJ(storageDir, false);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(Md5Utils.hexDigest(url));
                    sb.append(".png");
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(storageDir);
                    sb2.append(File.separator);
                    sb2.append(strRelease);
                    final String strRelease2 = StringBuilderCache.release(sb2);
                    if (FrescoHelper.isDownloaded(Uri.parse(url))) {
                        if (UGFileUtilsKt.copyFile(FrescoHelper.getImageFilePath(url), strRelease2, UGPermissionsCert.LIZ.getProviderQrcodeCert())) {
                            callback.onFinish(strRelease2);
                            return;
                        } else {
                            callback.onError();
                            return;
                        }
                    }
                    UrlModel urlModel = new UrlModel();
                    String str = url;
                    urlModel.setUrlList(new ArrayList());
                    List<String> urlList = urlModel.getUrlList();
                    if (urlList != null) {
                        urlList.add(str);
                    }
                    final InterfaceC1894670zIM interfaceC1894670zIM = callback;
                    FrescoHelper.loadBitmapSynchronized(urlModel, -1, -1, new ConsumerC() { // from class: X.0zIL
                        @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                        public final void accept(Object obj) {
                            Bitmap bitmap = (Bitmap) obj;
                            if (bitmap == null) {
                                interfaceC1894670zIM.onError();
                            } else if (UGFileUtilsKt.saveBitmap(bitmap, strRelease2, UGPermissionsCert.LIZ.getProviderQrcodeCert())) {
                                interfaceC1894670zIM.onFinish(strRelease2);
                            } else {
                                interfaceC1894670zIM.onError();
                            }
                        }
                    });
                }
            });
        }
    }
}
