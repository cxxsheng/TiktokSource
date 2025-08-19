package X;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.internal.ImmutableList;
import com.facebook.common.internal.Supplier;
import com.facebook.common.memory.NoOpMemoryTrimmableRegistry;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.drawee.backends.pipeline.PipelineDraweeController;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.bitmap.BitmapAnimationBackend;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.animated.base.AnimatedImage;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.cache.MemoryCacheParams;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.drawable.DrawableFactory;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.memory.PoolConfig;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zA6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889550zA6 {
    public static CountingMemoryCache<CacheKey, CloseableImage> LIZ;
    public static final Method LIZIZ;
    public static final Method LIZJ;
    public static final Field LIZLLL;
    public static C1889570zA8 LJ;
    public static C1890190zB8 LJFF;

    static {
        try {
            LIZIZ = ImageDecodeOptionsBuilder.class.getDeclaredMethod("setPreDecodeFrameCount", Integer.TYPE);
            ALogger.i("Fresco", "Reflect method `setPreDecodeFrameCount` success.");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.fre.fre17", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Reflect method `setPreDecodeFrameCount` failed.");
            sb.append(Log.getStackTraceString(th));
            ALogger.e("Fresco", StringBuilderCache.release(sb));
        }
        try {
            LIZJ = AnimatedDrawable2.class.getDeclaredMethod("setPrivateFrameScheduler", InterfaceC1890990zCQ.class);
            ALogger.i("Fresco", "Reflect method `setPrivateFrameScheduler` success.");
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.co.ut.fre.fre17", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            LIZJ = null;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Reflect method `setPrivateFrameScheduler` failed.");
            sb2.append(Log.getStackTraceString(th2));
            ALogger.e("Fresco", StringBuilderCache.release(sb2));
        }
        if (LIZJ == null) {
            try {
                Field declaredField = AnimatedDrawable2.class.getDeclaredField("mFrameScheduler");
                LIZLLL = declaredField;
                declaredField.setAccessible(true);
                ALogger.i("Fresco", "Reflect field `mFrameScheduler` success.");
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.a.l.co.ut.fre.fre17", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                LIZLLL = null;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Reflect field `mFrameScheduler` failed.");
                sb3.append(Log.getStackTraceString(th3));
                ALogger.e("Fresco", StringBuilderCache.release(sb3));
            }
        }
    }

    public static void LIZIZ(AnimatedDrawable2 animatedDrawable2, InterfaceC1890990zCQ interfaceC1890990zCQ) {
        if (animatedDrawable2 == null) {
            return;
        }
        Method method = LIZJ;
        if (method == null && LIZLLL == null) {
            return;
        }
        if (method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, animatedDrawable2, new Object[]{interfaceC1890990zCQ});
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.fre.fre17", "sefrasch6", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invoke setFrameScheduler failed.");
                sb.append(Log.getStackTraceString(th));
                ALogger.e("Fresco", StringBuilderCache.release(sb));
            }
        }
        Field field = LIZLLL;
        if (field != null) {
            try {
                field.set(animatedDrawable2, interfaceC1890990zCQ);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.l.co.ut.fre.fre17", "sefrasch6", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("set sFrameSchedulerField failed.");
                sb2.append(Log.getStackTraceString(th2));
                ALogger.e("Fresco", StringBuilderCache.release(sb2));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0zA8] */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0zAG] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0zAF] */
    public static void LIZ(Context context, PipelineDraweeController pipelineDraweeController, final String str, final boolean z) {
        Supplier c1889620zAD;
        if (context != null && pipelineDraweeController != null && !TextUtils.isEmpty(str)) {
            final ?? r9 = new Supplier<Integer>() { // from class: X.0zAF
                @Override // com.facebook.common.internal.Supplier
                public final Integer get() {
                    return 1;
                }
            };
            final ?? r10 = new Supplier<Integer>() { // from class: X.0zAG
                @Override // com.facebook.common.internal.Supplier
                public final Integer get() {
                    return 0;
                }
            };
            PoolConfig.Builder builderNewBuilder = PoolConfig.newBuilder();
            builderNewBuilder.setBitmapPoolType("dummy");
            final ExecutorServiceC1889930zAi executorServiceC1889930zAi = new ExecutorServiceC1889930zAi(new C1889440z9v(new C1889540zA5(builderNewBuilder.build()).getFlexByteArrayPoolMaxNumThreads()).forDecode());
            if (LIZ == null) {
                if (new SSettingKey<Boolean>() { // from class: X.0Oku
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    final ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                    c1889620zAD = new Supplier<MemoryCacheParams>(activityManager) { // from class: X.0zAC
                        public final WeakReference<ActivityManager> LIZ;

                        @Override // com.facebook.common.internal.Supplier
                        public final MemoryCacheParams get() {
                            int memoryClass;
                            int i;
                            ActivityManager activityManager2 = this.LIZ.get();
                            if (activityManager2 != null) {
                                memoryClass = activityManager2.getMemoryClass();
                            } else {
                                memoryClass = 256;
                            }
                            int iMin = Math.min(memoryClass * 1048576, UserPublishActiveness.INVALID_VALUE);
                            if (iMin < 33554432) {
                                i = 4194304;
                            } else if (iMin < 67108864) {
                                i = 6291456;
                            } else {
                                i = iMin / 4;
                            }
                            return new MemoryCacheParams(i, 256, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE);
                        }

                        {
                            Intrinsics.checkNotNullParameter(activityManager, "activityManager");
                            this.LIZ = new WeakReference<>(activityManager);
                        }
                    };
                } else {
                    c1889620zAD = new C1889620zAD((ActivityManager) context.getSystemService("activity"));
                }
                LIZ = C1888840z8x.get(c1889620zAD, NoOpMemoryTrimmableRegistry.getInstance(), new C1890410zBU());
            }
            if (LJ == null) {
                LJ = new InterfaceC1890230zBC() { // from class: X.0zA8
                    @Override // X.InterfaceC1890230zBC
                    public final InterfaceC1890100zAz get(C1889790zAU c1889790zAU, Rect rect) {
                        if (C1889550zA6.LJFF == null) {
                            C1889550zA6.LJFF = new C1890190zB8();
                        }
                        return new C1889860zAb(C1889550zA6.LJFF, c1889790zAU, rect);
                    }
                };
            }
            final C1889570zA8 c1889570zA8 = LJ;
            final UiThreadImmediateExecutorService uiThreadImmediateExecutorService = UiThreadImmediateExecutorService.getInstance();
            final RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.get();
            final PlatformBitmapFactory platformBitmapFactory = ImagePipelineFactory.getInstance().getPlatformBitmapFactory();
            final CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache = LIZ;
            pipelineDraweeController.i = ImmutableList.of((Object[]) new DrawableFactory[]{new DrawableFactory(c1889570zA8, uiThreadImmediateExecutorService, executorServiceC1889930zAi, realtimeSinceBootClock, platformBitmapFactory, countingMemoryCache, r9, r10, str, z) { // from class: X.0zAR
                public final InterfaceC1890230zBC LIZ;
                public final ScheduledExecutorService LIZIZ;
                public final ExecutorService LIZJ;
                public final InterfaceC1885000z2l LIZLLL;
                public final PlatformBitmapFactory LJ;
                public final CountingMemoryCache<CacheKey, CloseableImage> LJFF;
                public final Supplier<Integer> LJI;
                public final Supplier<Integer> LJII;
                public final String LJIIIIZZ;
                public final boolean LJIIIZ;

                @Override // com.facebook.imagepipeline.drawable.DrawableFactory
                public final boolean supportsImageType(CloseableImage closeableImage) {
                    return closeableImage instanceof CloseableAnimatedImage;
                }

                public final C1889290z9g LIZ(C1889790zAU c1889790zAU) throws Throwable {
                    String str2;
                    int iHashCode;
                    C1889290z9g c1889290z9g;
                    String str3 = this.LJIIIIZZ;
                    try {
                        if (C1890200zB9.LIZ == null) {
                            Field declaredField = C1889790zAU.class.getDeclaredField("LJ");
                            C1890200zB9.LIZ = declaredField;
                            declaredField.setAccessible(true);
                        }
                        C1890200zB9.LIZ.set(c1889790zAU, str3);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.fre.fre9", "seani2imressesouri", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    CloseableReference<CloseableImage> closeableReference = null;
                    try {
                        if (C1890200zB9.LIZ == null) {
                            Field declaredField2 = C1889790zAU.class.getDeclaredField("LJ");
                            C1890200zB9.LIZ = declaredField2;
                            declaredField2.setAccessible(true);
                        }
                        str2 = (String) C1890200zB9.LIZ.get(c1889790zAU);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.l.co.ut.fre.fre9", "gani2imresgsouri", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (str2 == null || TextUtils.isEmpty(str2)) {
                        str2 = this.LJIIIIZZ;
                    }
                    if (TextUtils.isEmpty(str2)) {
                        iHashCode = c1889790zAU.hashCode();
                    } else {
                        iHashCode = str2.hashCode();
                    }
                    if (this.LJIIIZ) {
                        c1889290z9g = new C1889290z9g(new C1777910wG2(iHashCode), this.LJFF) { // from class: X.0zA2
                            @Override // X.C1889290z9g
                            public final void clear(int i) {
                            }

                            @Override // X.C1889290z9g
                            public final CloseableReference<CloseableImage> get(int i) {
                                CloseableReference<CloseableImage> closeableReference2 = super.get(i);
                                if (closeableReference2 != null && closeableReference2.getSharedReference() != null) {
                                    closeableReference2.getSharedReference().LIZLLL();
                                }
                                return closeableReference2;
                            }
                        };
                    } else {
                        c1889290z9g = new C1889290z9g(new C1777910wG2(iHashCode), this.LJFF);
                    }
                    int decodedFrameSize = c1889790zAU.getDecodedFrameSize();
                    if (decodedFrameSize > 0) {
                        int i = 0;
                        do {
                            if (c1889790zAU.hasDecodedFrame(i)) {
                                try {
                                    CloseableReference<CloseableImage> closeableReferenceOf = CloseableReference.of(new CloseableStaticBitmap(c1889790zAU.getDecodedFrame(i), ImmutableQualityInfo.FULL_QUALITY, 0));
                                    try {
                                        c1889290z9g.cache(i, closeableReferenceOf);
                                        CloseableReference.closeSafely(closeableReferenceOf);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        closeableReference = closeableReferenceOf;
                                        CloseableReference.closeSafely(closeableReference);
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            }
                            i++;
                        } while (i < decodedFrameSize);
                    }
                    return c1889290z9g;
                }

                @Override // com.facebook.imagepipeline.drawable.DrawableFactory
                /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
                public final AnimatedDrawable2 createDrawable(CloseableImage closeableImage) {
                    InterfaceC1890070zAw c1889280z9f;
                    C1890020zAr c1890020zAr;
                    CloseableAnimatedImage closeableAnimatedImage = (CloseableAnimatedImage) closeableImage;
                    C1889790zAU imageResult = closeableAnimatedImage.getImageResult();
                    C1890030zAs c1890030zAs = null;
                    if (imageResult.getImage().getFrameCount() <= 0) {
                        return null;
                    }
                    int iIntValue = this.LJI.get().intValue();
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            if (iIntValue != 3) {
                                c1889280z9f = new C1877610yqq();
                            } else {
                                c1889280z9f = new C1886150z4c();
                            }
                        } else {
                            c1889280z9f = new C1889280z9f(LIZ(imageResult), false);
                        }
                    } else {
                        c1889280z9f = new C1889280z9f(LIZ(imageResult), true);
                    }
                    int decodeStatus = imageResult.getImage().getDecodeStatus();
                    C1889790zAU imageResult2 = closeableAnimatedImage.getImageResult();
                    AnimatedImage image = imageResult2.getImage();
                    InterfaceC1890100zAz interfaceC1890100zAz = this.LIZ.get(imageResult2, new Rect(0, 0, image.getWidth(), image.getHeight()));
                    C1889890zAe c1889890zAe = new C1889890zAe(c1889280z9f, interfaceC1890100zAz);
                    int iIntValue2 = closeableAnimatedImage.getOptions().preDecodeFrameCount;
                    if (iIntValue2 <= 0 && (iIntValue2 = this.LJII.get().intValue()) <= 0) {
                        c1890020zAr = null;
                    } else {
                        c1890030zAs = new C1890030zAs(iIntValue2);
                        c1890020zAr = new C1890020zAr(this.LJ, c1889890zAe, closeableAnimatedImage.getOptions().bitmapConfig, this.LIZJ);
                    }
                    BitmapAnimationBackend bitmapAnimationBackend = new BitmapAnimationBackend(this.LJ, c1889280z9f, new C1890120zB1(interfaceC1890100zAz), c1889890zAe, c1890030zAs, c1890020zAr);
                    bitmapAnimationBackend.LJIIJ = closeableAnimatedImage.getOptions().bitmapConfig;
                    C1890940zCL c1890940zCL = new C1890940zCL(bitmapAnimationBackend, bitmapAnimationBackend, this.LIZLLL, this.LIZIZ);
                    Object obj = closeableAnimatedImage.getOptions().decodeContext;
                    ImageFormat imageFormat = DefaultImageFormats.WEBP_ANIMATED;
                    try {
                        if (C1890200zB9.LIZIZ == null) {
                            C1890200zB9.LIZIZ = AnimatedDrawable2.class.getConstructor(AnimationBackend.class, Object.class, InterfaceC1890070zAw.class, Integer.TYPE, ImageFormat.class);
                        }
                        return C1890200zB9.LIZIZ.newInstance(c1890940zCL, obj, c1889280z9f, Integer.valueOf(decodeStatus), imageFormat);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.fre.fre9", "cani2dra8com12", "java/lang/Throwable", ProfileManager.VERSION);
                        if (C1890200zB9.LIZIZ == null) {
                            try {
                                Constructor<AnimatedDrawable2> constructor = AnimatedDrawable2.class.getConstructor(AnimationBackend.class, Object.class, InterfaceC1890070zAw.class, Integer.TYPE);
                                C1890200zB9.LIZIZ = constructor;
                                return constructor.newInstance(c1890940zCL, obj, c1889280z9f, Integer.valueOf(decodeStatus));
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.a.l.co.ut.fre.fre9", "cani2dra8com12", "java/lang/Throwable", ProfileManager.VERSION);
                                return null;
                            }
                        }
                        return null;
                    }
                }

                @Override // com.facebook.imagepipeline.drawable.DrawableFactory
                public final Drawable createDrawable(CloseableImage closeableImage, Drawable drawable) {
                    if (((CloseableAnimatedImage) closeableImage).getImageResult().getImage().getFrameCount() <= 0) {
                        return drawable;
                    }
                    return createDrawable(closeableImage);
                }

                {
                    this.LIZ = c1889570zA8;
                    this.LIZIZ = uiThreadImmediateExecutorService;
                    this.LIZJ = executorServiceC1889930zAi;
                    this.LIZLLL = realtimeSinceBootClock;
                    this.LJ = platformBitmapFactory;
                    this.LJFF = countingMemoryCache;
                    this.LJI = r9;
                    this.LJII = r10;
                    this.LJIIIIZZ = str;
                    this.LJIIIZ = z;
                }
            }});
        }
    }
}
