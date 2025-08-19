package X;

import Y.ACallableS3S2100000_13;
import Y.AContinuationS99S0101000_37;
import android.graphics.Bitmap;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.im.sdk.utils.ImageSaveHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;

/* renamed from: X.0zG3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893240zG3 implements InterfaceC1893280zG7 {
    public final /* synthetic */ Boolean LIZ;
    public final /* synthetic */ String LIZIZ = null;
    public final /* synthetic */ ImageSaveHelper.SaveImageListener LIZJ;

    public C1893240zG3(Boolean bool, ImageSaveHelper.SaveImageListener saveImageListener) {
        this.LIZ = bool;
        this.LIZJ = saveImageListener;
    }

    public final void LIZ(String str, DataSource<CloseableReference<CloseableImage>> dataSource) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imageAbsolutePath: ");
            sb.append(str);
            IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb));
            ImTask.callInBackground("ImageSaveHelper_onSuccess", new ACallableS3S2100000_13(this.LIZ, str, this.LIZIZ, 1)).continueWith(new AContinuationS99S0101000_37(this.LIZJ, -1, 1), Task.UI_THREAD_EXECUTOR);
            return;
        }
        IMLog.i("ImageSaveHelper", "get image from disk fail");
        if (dataSource != null && dataSource.getResult() != null) {
            CloseableImage closeableImage = dataSource.getResult().get();
            if (closeableImage instanceof CloseableBitmap) {
                Bitmap underlyingBitmap = ((CloseableBitmap) closeableImage).getUnderlyingBitmap();
                String fileExtension = closeableImage.getImageFormat().getFileExtension();
                if (fileExtension != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(".");
                    sb2.append(fileExtension);
                    fileExtension = StringBuilderCache.release(sb2);
                }
                if (underlyingBitmap != null) {
                    ImTask.callInBackground("ImageSaveHelper_onSuccess", new ACallableS3S2100000_13(underlyingBitmap, fileExtension, this.LIZIZ, 0)).continueWith(new AContinuationS99S0101000_37(this.LIZJ, -1, 0), Task.UI_THREAD_EXECUTOR);
                    return;
                }
            }
            ImageSaveHelper.SaveImageListener saveImageListener = this.LIZJ;
            C1893270zG6 c1893270zG6 = new C1893270zG6(-1, 0, 0, 0);
            String str2 = ImageSaveHelper.LIZ;
            Worker.postMain(new RunnableC1893260zG5(saveImageListener, c1893270zG6));
            IMLog.i("ImageSaveHelper", "the bitmap from dataSource is null");
            return;
        }
        ImageSaveHelper.SaveImageListener saveImageListener2 = this.LIZJ;
        C1893270zG6 c1893270zG62 = new C1893270zG6(-1, 0, 0, 0);
        String str3 = ImageSaveHelper.LIZ;
        Worker.postMain(new RunnableC1893260zG5(saveImageListener2, c1893270zG62));
        IMLog.i("ImageSaveHelper", "dataSource is null");
    }
}
