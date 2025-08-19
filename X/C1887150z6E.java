package X;

import Y.ACallableS32S1200000_37;
import android.graphics.Bitmap;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;

/* renamed from: X.0z6E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887150z6E {
    public CountingMemoryCache<CacheKey, CloseableImage> LIZ;
    public C1889950zAk LIZIZ;
    public final int LIZJ;

    public final void LIZIZ() {
        CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache = this.LIZ;
        if (countingMemoryCache != null) {
            try {
                countingMemoryCache.clear();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lig21.loa.bit6", "evi1al", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004a A[PHI: r0
      0x004a: PHI (r0v11 int) = (r0v10 int), (r0v19 int) binds: [B:6:0x0044, B:8:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.0zAk] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1887150z6E() {
        /*
            r8 = this;
            r8.<init>()
            android.content.Context r4 = X.C1891780zDh.LIZ()
            java.lang.String r5 = "activity"
            java.lang.Object r2 = r4.getSystemService(r5)
            android.app.ActivityManager r2 = (android.app.ActivityManager) r2
            android.content.pm.ApplicationInfo r0 = r4.getApplicationInfo()
            int r1 = r0.flags
            r0 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L87
            int r2 = r2.getLargeMemoryClass()
        L1e:
            r0 = 1048576(0x100000, double:5.180654E-318)
            long r6 = (long) r2
            long r6 = r6 * r0
            r0 = 10
            long r6 = r6 / r0
            int r3 = (int) r6
            java.lang.String r0 = "window"
            java.lang.Object r0 = r4.getSystemService(r0)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.util.DisplayMetrics r2 = new android.util.DisplayMetrics
            r2.<init>()
            android.view.Display r0 = r0.getDefaultDisplay()
            r0.getMetrics(r2)
            int r1 = r2.widthPixels
            int r0 = r2.heightPixels
            int r1 = r1 * r0
            int r0 = r1 * 4
            int r0 = r0 * 4
            if (r3 > r0) goto L4a
            r0 = 6291456(0x600000, float:8.816208E-39)
            if (r3 >= r0) goto L4b
        L4a:
            r3 = r0
        L4b:
            r8.LIZJ = r3
            com.facebook.imagepipeline.cache.CountingMemoryCache r4 = new com.facebook.imagepipeline.cache.CountingMemoryCache
            X.0z6F r3 = new X.0z6F
            r3.<init>()
            X.0zBU r2 = new X.0zBU
            r2.<init>()
            X.0zAE r1 = new X.0zAE
            android.content.Context r0 = X.C1891780zDh.LIZ()
            java.lang.Object r0 = r0.getSystemService(r5)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            r1.<init>(r0)
            r4.<init>(r3, r2, r1)
            r8.LIZ = r4
            X.0zAk r2 = new X.0zAk
            com.ss.android.ugc.aweme.thread.ThreadPoolType r0 = com.ss.android.ugc.aweme.thread.ThreadPoolType.SERIAL
            com.ss.android.ugc.aweme.thread.ThreadPoolOptions$Builder r1 = com.ss.android.ugc.aweme.thread.ThreadPoolOptions.newBuilder(r0)
            java.lang.String r0 = "bitmap-cache"
            r1.LIZIZ = r0
            com.ss.android.ugc.aweme.thread.ThreadPoolOptions r0 = r1.build()
            java.util.concurrent.ExecutorService r0 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.createExecutor(r0)
            r2.<init>(r0)
            r8.LIZIZ = r2
            return
        L87:
            int r2 = r2.getMemoryClass()
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1887150z6E.<init>():void");
    }

    public final CloseableReference<Bitmap> LIZJ(String str) {
        CloseableStaticBitmap closeableStaticBitmap;
        CloseableReference<CloseableImage> closeableReference = this.LIZ.get(new SimpleCacheKey(str));
        CloseableReference<Bitmap> closeableReferenceCloneUnderlyingBitmapReference = null;
        if (closeableReference == null) {
            return null;
        }
        try {
            if (CloseableReference.isValid(closeableReference) && (closeableReference.get() instanceof CloseableStaticBitmap) && (closeableStaticBitmap = (CloseableStaticBitmap) closeableReference.get()) != null) {
                closeableReferenceCloneUnderlyingBitmapReference = closeableStaticBitmap.cloneUnderlyingBitmapReference();
            }
            return closeableReferenceCloneUnderlyingBitmapReference;
        } finally {
            CloseableReference.closeSafely(closeableReference);
        }
    }

    public final void LIZ(String str, CloseableAnimatedImage closeableAnimatedImage) {
        CloseableReference<Bitmap> previewBitmap;
        if (!TextUtils.isEmpty(str) && closeableAnimatedImage != null && closeableAnimatedImage.getImageResult() != null && (previewBitmap = closeableAnimatedImage.getImageResult().getPreviewBitmap()) != null && previewBitmap.isValid()) {
            Task.call(new ACallableS32S1200000_37(previewBitmap, this, str, 1), this.LIZIZ);
        }
    }
}
