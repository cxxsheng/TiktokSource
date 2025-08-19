package X;

import android.graphics.Bitmap;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0Ten, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756260Ten {
    public static C756260Ten LIZIZ;
    public final ExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(4);

    public C756260Ten() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "VideoThumbnailLoader_<init>_mHandler");
        final int i = ((int) Runtime.getRuntime().totalMemory()) / 5;
        new LruCache<String, Bitmap>(i) { // from class: X.0Kmy
            @Override // android.util.LruCache
            public final int sizeOf(String str, Bitmap bitmap) {
                Bitmap bitmap2 = bitmap;
                return bitmap2.getRowBytes() * bitmap2.getHeight();
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C2317371Fga.LIZ).getPath();
    }
}
