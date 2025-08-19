package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppBrandLogger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0J9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491500J9d {
    public static final Object LIZ = new Object();
    public static final Object LIZIZ = new Object();
    public static final AtomicInteger LIZJ = new AtomicInteger(0);
    public static final SparseArray<WeakReference<Bitmap>> LIZLLL = new SparseArray<>();

    public static void LIZ() {
        AppBrandLogger.d("SnapshotManager", "clearCacheSnapshot");
        synchronized (LIZIZ) {
            LIZLLL.clear();
        }
    }

    public static String LJII() throws IOException {
        String processIdentify = ProcessUtils.getProcessIdentify();
        processIdentify.getClass();
        switch (processIdentify.hashCode()) {
            case -1995059827:
                if (!processIdentify.equals(":minigame0")) {
                    return "";
                }
                return ".m0";
            case -1995059826:
                if (!processIdentify.equals(":minigame1")) {
                    return "";
                }
                return ".m1";
            case -1995059825:
                if (!processIdentify.equals(":minigame2")) {
                    return "";
                }
                return ".m2";
            case -1995059824:
                if (!processIdentify.equals(":minigame3")) {
                    return "";
                }
                return ".m3";
            case -1995059823:
                if (!processIdentify.equals(":minigame4")) {
                    return "";
                }
                return ".m4";
            case 1716294567:
                if (!processIdentify.equals("hostProcess")) {
                    return "";
                }
                return ".h";
            default:
                return "";
        }
    }

    public static File LJFF(Context context) {
        File ctxCacheDir = MglStorageUtils.getCtxCacheDir(context, "mgl-snapshot");
        if (!ctxCacheDir.exists()) {
            ctxCacheDir.mkdirs();
        }
        return ctxCacheDir;
    }

    public static byte[] LIZIZ(Bitmap bitmap) {
        byte[] byteArray;
        if (bitmap == null) {
            return null;
        }
        int i = 100;
        do {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
            i -= 20;
            if (byteArray.length < 524288) {
                break;
            }
        } while (i > 60);
        return byteArray;
    }

    public static Bitmap LJ(Activity activity) {
        if (activity == null) {
            AppBrandLogger.e("SnapshotManager", "getSnapshot activity == null");
            return null;
        }
        return LIZJ(activity, true);
    }

    public static Bitmap LJI(Activity activity) {
        if (activity == null) {
            AppBrandLogger.e("SnapshotManager", "getSnapshot activity == null");
            return null;
        }
        return LIZJ(activity, false);
    }

    public static int LJIIIIZZ(final Activity activity) {
        AppBrandLogger.d("SnapshotManager", "preloadSnapshot activity:", activity);
        final int iAddAndGet = LIZJ.addAndGet(1);
        C0J9U.LJFF(new Runnable() { // from class: X.0J9c
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmapLIZJ = C491500J9d.LIZJ(activity, true);
                synchronized (C491500J9d.LIZIZ) {
                    C491500J9d.LIZLLL.put(iAddAndGet, new WeakReference<>(bitmapLIZJ));
                }
            }
        }, ThreadPools.longIO(), true);
        return iAddAndGet;
    }

    public static Bitmap LIZLLL(String str, boolean z) {
        byte[] bytes = IOUtils.readBytes(str);
        if (bytes == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bytes, 0, bytes.length, options);
        if (z) {
            IOUtils.delete(new File(str));
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
    }

    public static File LJIIIZ(Activity activity, byte[] bArr) {
        if (activity != null && bArr != null) {
            File fileLJFF = LJFF(activity);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(LJII());
            File file = new File(fileLJFF, StringBuilderCache.release(sb));
            try {
                IOUtils.writeBytesToFile(file.getAbsolutePath(), bArr);
                return file;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.man.SnapshotManager", "saveSnapshotFile", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static Bitmap LIZJ(final Activity activity, boolean z) {
        Bitmap bitmap;
        AppBrandLogger.i("SnapshotManager", "generateCacheSnapshot activity:", activity);
        if (activity instanceof ActivityC489520J1n) {
            InterfaceC489530J1o interfaceC489530J1o = ((ActivityC489520J1n) activity).c;
            if (interfaceC489530J1o instanceof InterfaceC473960IbX) {
                return ((InterfaceC473960IbX) interfaceC489530J1o).getSnapshot(z);
            }
        }
        Object obj = LIZ;
        synchronized (obj) {
            final Bitmap[] bitmapArr = {null};
            C0J9U.LIZLLL(new Runnable() { // from class: X.0J9e
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
                    ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                    if (Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != 0) {
                        viewGroup = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    }
                    int measuredWidth = viewGroup.getMeasuredWidth();
                    int measuredHeight = viewGroup.getMeasuredHeight();
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        try {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(measuredWidth, measuredHeight, Bitmap.Config.RGB_565);
                            viewGroup.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.mi.me.m.man.SnapshotManager$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            AppBrandLogger.e("SnapshotManager", "generateCacheSnapshot error:", th);
                        }
                    }
                    AppBrandLogger.d("SnapshotManager", "generatedCacheSnapshot activity:", activity);
                    Object obj2 = C491500J9d.LIZ;
                    synchronized (obj2) {
                        Bitmap[] bitmapArr2 = bitmapArr;
                        if (bitmapArr2.length == 1) {
                            bitmapArr2[0] = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                        }
                        obj2.notifyAll();
                    }
                }
            }, true);
            try {
                obj.wait();
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.man.SnapshotManager", "generateSnapshot", "java/lang/InterruptedException", ProfileManager.VERSION);
                AppBrandLogger.e("SnapshotManager", "generateCacheSnapshot", e);
            }
            bitmap = bitmapArr[0];
        }
        return bitmap;
    }
}
