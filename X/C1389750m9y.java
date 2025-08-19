package X;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.util.Consumer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.photo.PhotoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;

/* renamed from: X.0m9y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389750m9y {
    public static UrlModel LIZLLL(Uri uri) {
        if (uri == null) {
            return null;
        }
        UrlModel urlModel = new UrlModel();
        ArrayList arrayList = new ArrayList();
        arrayList.add(uri.toString());
        urlModel.setUrlList(arrayList);
        return urlModel;
    }

    public static boolean LJ(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(Consumer<Bitmap> consumer) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res://");
        sb.append(C2317371Fga.LIZ.getPackageName());
        sb.append("/");
        sb.append(R.drawable.__res_0x7f084bad);
        AVFrescoHelper.loadBitmapSynchronized(LIZLLL(Uri.parse(StringBuilderCache.release(sb))), 0, 0, consumer);
    }

    public static void LIZJ(PhotoContext photoContext, InterfaceC1389740m9x interfaceC1389740m9x) {
        if (photoContext == null) {
            interfaceC1389740m9x.onFinish(null);
        } else {
            AVFrescoHelper.loadBitmapSynchronized(LIZLLL(Uri.parse(Uri.fromFile(new File(photoContext.mPhotoLocalPath)).toString())), photoContext.mWidth, photoContext.mHeight, new C1389760m9z(interfaceC1389740m9x));
        }
    }

    public static void LIZ(final Bitmap bitmap, final Bitmap bitmap2, final InterfaceC1389740m9x interfaceC1389740m9x) {
        if (bitmap != null && bitmap2 != null) {
            int width = bitmap2.getWidth();
            int height = bitmap2.getHeight();
            int width2 = bitmap.getWidth();
            int height2 = bitmap.getHeight();
            if (width <= 0 || height <= 0 || width2 <= 0 || height2 <= 0) {
                String str = String.format(Locale.US, "ResizeBitmapSizeError width:%d height:%d photoWidth:%d photoHeight:%d", Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(width2), Integer.valueOf(height2));
                Throwable th = new Throwable();
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(th, str);
                C1G59.LJIILIIL(C433190Gry.LIZIZ, str);
                if (width <= 0 || height <= 0) {
                    if (interfaceC1389740m9x != null) {
                        interfaceC1389740m9x.onFinish(null);
                        return;
                    }
                    return;
                }
            }
            final RuntimeException runtimeException = new RuntimeException("ResizeBitmapException");
            C1301720jrz.LIZJ(new Runnable() { // from class: X.0m9v
                /* JADX WARN: Removed duplicated region for block: B:18:0x0123  */
                /* JADX WARN: Removed duplicated region for block: B:21:0x012f  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 319
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1389720m9v.run():void");
                }
            });
            return;
        }
        if (interfaceC1389740m9x != null) {
            interfaceC1389740m9x.onFinish(null);
        }
    }
}
