package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Looper;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva;
import com.ss.android.ugc.aweme.marketing.impl.utils.ImageShape;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0exn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113120exn {
    public static final ExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    public static boolean LIZLLL(Uri uri) {
        String host;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        if (Intrinsics.areEqual(host, "mall") && Intrinsics.areEqual(uri.getPath(), "/xtab")) {
            return true;
        }
        return false;
    }

    public static void LJFF(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(url);
        lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
        lightenImageRequestBuilderLoad.LIZIZ();
    }

    public static void LJI(String str) throws InterruptedException {
        if (str.length() == 0 || Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
        lightenImageRequestBuilderLoad.download(new ImageDownloadListener() { // from class: X.0ey1
            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onCanceled() {
                countDownLatch.countDown();
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onCompleted(File file) {
                countDownLatch.countDown();
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onFailed(Throwable th) {
                countDownLatch.countDown();
            }
        });
        countDownLatch.await(20L, TimeUnit.SECONDS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Bitmap LIZ(String str) throws InterruptedException {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            return null;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.08yv
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                countDownLatch.countDown();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                objectRef.element = bitmap;
                countDownLatch.countDown();
            }
        });
        countDownLatch.await(20L, TimeUnit.SECONDS);
        return (Bitmap) objectRef.element;
    }

    public static void LJII(C1113160exr c1113160exr) throws InterruptedException {
        C1113170exs c1113170exsLIZIZ;
        String strLIZ;
        String strLJI;
        String strLJFF;
        String strLIZJ;
        if (c1113160exr != null && (c1113170exsLIZIZ = c1113160exr.LIZIZ()) != null) {
            C1113180ext c1113180extLIZ = c1113170exsLIZIZ.LIZ();
            if (c1113180extLIZ != null && (strLIZJ = c1113180extLIZ.LIZJ()) != null) {
                LJI(strLIZJ);
            }
            C1113180ext c1113180extLIZ2 = c1113170exsLIZIZ.LIZ();
            if (c1113180extLIZ2 != null && (strLJFF = c1113180extLIZ2.LJFF()) != null) {
                LJI(strLJFF);
            }
            C1113190exu c1113190exuLIZJ = c1113170exsLIZIZ.LIZJ();
            if (c1113190exuLIZJ != null && (strLJI = c1113190exuLIZJ.LJI()) != null) {
                LJI(strLJI);
            }
            C0OBS c0obsLIZIZ = c1113170exsLIZIZ.LIZIZ();
            if (c0obsLIZIZ != null && (strLIZ = c0obsLIZIZ.LIZ()) != null) {
                LJI(strLIZ);
            }
        }
    }

    public static boolean LJ(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("widget_layout_version_");
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        ShoppingAppWidgetKeva.LIZ.getClass();
        if (i != ShoppingAppWidgetKeva.LIZJ().getInt(strRelease, -1)) {
            ShoppingAppWidgetKeva.LIZJ().storeInt(strRelease, i);
            return true;
        }
        return false;
    }

    public static void LIZIZ(RemoteViews remoteView, int i, String str, int i2, int i3, int i4, int i5) throws InterruptedException {
        Intrinsics.checkNotNullParameter(remoteView, "remoteView");
        Bitmap bitmapLIZ = LIZ(str);
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (bitmapLIZ == null) {
            remoteView.setImageViewResource(i, i2);
            return;
        }
        if (i3 != 0 && i4 != 0) {
            C1114360ezn c1114360ezn = C1114360ezn.LIZ;
            ImageShape imageShape = ImageShape.ROUNDRECTANGLE;
            c1114360ezn.getClass();
            remoteView.setImageViewBitmap(i, C1114360ezn.LIZ(applicationContext, bitmapLIZ, imageShape, i3, i4, i5));
            return;
        }
        remoteView.setImageViewBitmap(i, bitmapLIZ);
    }
}
