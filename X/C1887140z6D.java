package X;

import Y.ACallableS22S1100000_37;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.cache.MemoryCacheParams;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.emoji.emojicache.FrameBlockingQueue;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.xiaomi.clientreport.data.Config;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z6D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887140z6D {
    public static final C1887140z6D LIZ = new C1887140z6D();
    public static CountingMemoryCache<CacheKey, CloseableImage> LIZIZ;
    public static C1889940zAj LIZJ;
    public static final int LIZLLL;
    public static final AtomicInteger LJ;

    public final void LIZJ() {
        AtomicInteger atomicInteger = LJ;
        if (atomicInteger.decrementAndGet() <= 0) {
            IMLog iMLog = IMLog.LIZ;
            atomicInteger.set(0);
            try {
                CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache = LIZIZ;
                if (countingMemoryCache == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sPreviewCache");
                    countingMemoryCache = null;
                }
                countingMemoryCache.clear();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo9.emo10", "evi1al", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e(e);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0zAj] */
    static {
        int memoryClass;
        C471140ISv c471140ISv = C471150ISw.LIZ;
        int iLIZIZ = c471140ISv.LIZIZ() * 1048576;
        int iLIZ = c471140ISv.LIZ() * 1048576;
        LJ = new AtomicInteger(0);
        Context contextLIZJ = C1740710vI2.LIZJ();
        Object systemService = contextLIZJ.getSystemService("activity");
        if (systemService == null) {
            systemService = null;
        }
        ActivityManager activityManager = (ActivityManager) systemService;
        if (activityManager != null) {
            if ((1048576 & contextLIZJ.getApplicationInfo().flags) != 0) {
                memoryClass = activityManager.getLargeMemoryClass();
            } else {
                memoryClass = activityManager.getMemoryClass();
            }
            int i = (int) ((memoryClass * Config.DEFAULT_MAX_FILE_LENGTH) / 20);
            Object systemService2 = contextLIZJ.getSystemService("window");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) systemService2).getDefaultDisplay().getMetrics(displayMetrics);
            int i2 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4 * 4;
            if (i > i2) {
                iLIZIZ = i2;
            } else if (i >= iLIZIZ) {
                iLIZIZ = i;
            }
            if (iLIZIZ > iLIZ) {
                iLIZIZ = iLIZ;
            }
        }
        LIZLLL = iLIZIZ;
        InterfaceC1890710zBy<CloseableImage> interfaceC1890710zBy = new InterfaceC1890710zBy<CloseableImage>() { // from class: X.0z6G
            @Override // X.InterfaceC1890710zBy
            public final int getSizeInBytes(CloseableImage closeableImage) {
                CloseableImage value = closeableImage;
                Intrinsics.checkNotNullParameter(value, "value");
                return value.getSizeInBytes();
            }
        };
        C1890410zBU c1890410zBU = new C1890410zBU();
        final Object systemService3 = C1740710vI2.LIZJ().getSystemService("activity");
        LIZIZ = new CountingMemoryCache<>(interfaceC1890710zBy, c1890410zBU, new C1889620zAD(systemService3) { // from class: X.0zAB
            @Override // X.C1889620zAD, com.facebook.common.internal.Supplier
            public final /* bridge */ /* synthetic */ MemoryCacheParams get() {
                return get();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // X.C1889620zAD, com.facebook.common.internal.Supplier
            public final MemoryCacheParams get() {
                return new MemoryCacheParams(C1887140z6D.LIZLLL, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((ActivityManager) systemService3);
                Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.app.ActivityManager");
            }
        });
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = "emoji-bitmap-cache";
        final ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        LIZJ = new C1891140zCf(executorServiceCreateExecutor) { // from class: X.0zAj
            {
                FrameBlockingQueue frameBlockingQueue = new FrameBlockingQueue(10);
            }

            @Override // X.C1891140zCf, java.util.concurrent.Executor
            public final synchronized void execute(Runnable runnable) {
                Intrinsics.checkNotNullParameter(runnable, "runnable");
                super.execute(runnable);
            }
        };
    }

    public final CloseableReference<CloseableImage> LIZLLL(String str) {
        CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache = LIZIZ;
        if (countingMemoryCache == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sPreviewCache");
            countingMemoryCache = null;
        }
        return countingMemoryCache.get(new SimpleCacheKey(str));
    }

    public final boolean LJ(String str) {
        boolean z = false;
        if (str == null) {
            return false;
        }
        CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache = LIZIZ;
        if (countingMemoryCache == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sPreviewCache");
            countingMemoryCache = null;
        }
        CloseableReference<CloseableImage> closeableReference = countingMemoryCache.get(new SimpleCacheKey(str));
        if (closeableReference != null && closeableReference.isValid()) {
            z = true;
        }
        CloseableReference.closeSafely(closeableReference);
        return z;
    }

    public final void LIZ(CloseableReference closeableReference, String str) {
        if (!TextUtils.isEmpty(str) && closeableReference != null && !LJ(str) && closeableReference.isValid()) {
            Task.call(new ACallableS22S1100000_37(closeableReference, str, 0), LIZJ);
        }
    }

    public final void LIZIZ(String str, CloseableAnimatedImage closeableAnimatedImage) {
        CloseableReference<Bitmap> previewBitmap;
        if (!TextUtils.isEmpty(str) && closeableAnimatedImage != null && !LJ(str) && closeableAnimatedImage.getImageResult() != null && (previewBitmap = closeableAnimatedImage.getImageResult().getPreviewBitmap()) != null && previewBitmap.isValid()) {
            Task.call(new ACallableS22S1100000_37(previewBitmap, str, 1), LIZJ);
        }
    }
}
