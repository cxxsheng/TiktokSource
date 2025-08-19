package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fresco.sr.SRPostProcessor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.MultiCacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.statfs.StatFsHelper;
import com.facebook.common.util.UriUtil;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ArrayDrawable;
import com.facebook.drawee.drawable.DrawableProperties;
import com.facebook.drawee.drawable.DrawableUtils;
import com.facebook.drawee.drawable.FadeDrawable;
import com.facebook.drawee.drawable.ForwardingDrawable;
import com.facebook.drawee.drawable.ScaleTypeDrawable;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.generic.WrappingUtils;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import com.facebook.imageformat.ImageFormatChecker;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.cache.InstrumentedMemoryCache;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.nativecode.Bitmaps;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.lynx.tasm.BehaviorClassWarmer;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable;
import com.lynx.tasm.behavior.ui.image.FlattenUIImage;
import com.lynx.tasm.behavior.ui.image.LynxImageManager;
import com.lynx.tasm.behavior.ui.image.UIImage;
import com.lynx.tasm.core.LynxThreadPool;
import com.lynx.tasm.image.AutoSizeImage;
import com.lynx.tasm.image.ImageContent;
import com.lynx.tasm.image.ImageErrorCodeUtils;
import com.lynx.tasm.image.LynxScaleTypeDrawable;
import com.lynx.tasm.image.ScalingUtils;
import com.lynx.tasm.image.model.AnimationListener;
import com.lynx.tasm.image.model.BitmapPostProcessor;
import com.lynx.tasm.image.model.ImageInfo;
import com.lynx.tasm.image.model.ImageLoadListener;
import com.lynx.tasm.image.model.ImageRequestInfo;
import com.lynx.tasm.image.model.ImageRequestInfoBuilder;
import com.lynx.tasm.service.ILynxImageService;
import com.lynx.tasm.service.IServiceProvider;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0z4O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886010z4O implements ILynxImageService {
    public static volatile C1886010z4O LJFF;
    public C1884780z2P LIZ;
    public InstrumentedMemoryCache LIZIZ;
    public final ConcurrentHashMap<ImageRequestInfo, CloseableReference<CloseableImage>> LIZJ = new ConcurrentHashMap<>();
    public Resources LIZLLL = null;
    public final UiThreadImmediateExecutorService LJ = UiThreadImmediateExecutorService.getInstance();

    @Override // com.lynx.tasm.service.ILynxImageService, com.lynx.tasm.service.IServiceProvider
    public final Class<? extends IServiceProvider> getServiceClass() {
        return ILynxImageService.class;
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public final void onLynxEnvSetup() {
        LynxThreadPool.getBriefIOExecutor().execute(new Runnable() { // from class: X.0JjH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SystemClock.uptimeMillis();
                try {
                    new BehaviorClassWarmer() { // from class: X.0z9z
                        @Override // com.lynx.tasm.BehaviorClassWarmer
                        public final void warmClass() {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FlattenUIImage.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LynxScaleTypeDrawable.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ScalingUtils.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ScalingUtils.ScaleType.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LynxImageManager.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UIImage.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1886060z4T.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AutoSizeImage.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ImageRequestInfoBuilder.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ImageRequestInfo.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1886010z4O.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1884780z2P.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AbstractC1888710z8k.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PlatformBitmapFactory.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CountingMemoryCache.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1890650zBs.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1894010zHI.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1888010z7c.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ImagePipeline.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1889770zAS.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1888670z8g.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(BufferedDiskCache.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1888020z7d.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1888590z8Y.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AnimatedFactoryV2Impl.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PipelineDraweeControllerBuilder.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(BaseControllerListener.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GenericDraweeHierarchyBuilder.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RoundingParams.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GenericDraweeHierarchy.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ForwardingDrawable.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DrawableProperties.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DrawableUtils.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(WrappingUtils.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ScaleTypeDrawable.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ArrayDrawable.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FadeDrawable.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1892320zEZ.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ImageRequestBuilder.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ImageDecodeOptionsBuilder.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ImageDecodeOptions.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ImageRequest.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ImageRequest.RequestLevel.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ImageRequest.CacheChoice.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(Priority.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RotationOptions.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ResizeOptions.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UriUtil.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1888460z8L.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1888410z8G.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1889680zAJ.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1888840z8x.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1889260z9d.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1891140zCf.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ImageFormatChecker.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1894020zHJ.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StatFsHelper.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1885130z2y.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1889070z9K.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1888380z8D.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1884150z1O.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1889340z9l.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1889210z9Y.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1888760z8p.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1888810z8u.class.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(BaseDataSubscriber.class.getName());
                            } catch (ClassNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ly.se.ima.UIImageClassWarmer", "war1cla", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }.warmClass();
                    SystemClock.uptimeMillis();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ly.se.ima.LynxImageService$8", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        });
    }

    public static C1886010z4O LIZ() {
        if (LJFF == null) {
            synchronized (C1886010z4O.class) {
                if (LJFF == null) {
                    LJFF = new C1886010z4O();
                }
            }
        }
        return LJFF;
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public final Object getImageSRPostProcessor() {
        if (C1886070z4U.LIZ == null) {
            C1886070z4U.LIZ = new SRPostProcessor(32768, true);
        }
        return C1886070z4U.LIZ;
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public final boolean pauseAnimation(Drawable drawable) {
        if (drawable instanceof AnimatedDrawable2) {
            ((AnimatedDrawable2) drawable).pause();
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.service.ILynxImageService
    public final void releaseAnimDrawable(Drawable drawable) {
        if (drawable instanceof InterfaceC1331420kdt) {
            ((InterfaceC1331420kdt) drawable).dropCaches();
        }
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public final void releaseImage(ImageRequestInfo imageRequestInfo) {
        CloseableReference<CloseableImage> closeableReferenceRemove;
        if (imageRequestInfo != null && (closeableReferenceRemove = this.LIZJ.remove(imageRequestInfo)) != null) {
            CloseableReference.closeSafely(closeableReferenceRemove);
        }
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public final boolean resumeAnimation(Drawable drawable) {
        if (drawable instanceof AnimatedDrawable2) {
            ((AnimatedDrawable2) drawable).start();
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public final void setCustomImageDecoder(Object obj) {
        if (obj instanceof ImageDecodeOptionsBuilder) {
            ((ImageDecodeOptionsBuilder) obj).setCustomImageDecoder(new C1890260zBF());
        }
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public final boolean startAnimation(Drawable drawable) {
        if (drawable instanceof AnimatedDrawable2) {
            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) drawable;
            animatedDrawable2.stop();
            animatedDrawable2.start();
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public final boolean stopAnimation(Drawable drawable) {
        if (drawable instanceof AnimatedDrawable2) {
            ((AnimatedDrawable2) drawable).stop();
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public final boolean canParseUrl(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("file://") || str.startsWith("content://") || str.startsWith("asset://") || str.startsWith("data:")) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public final void setImageCacheChoice(String str, Object obj) {
        if (obj instanceof ImageRequestBuilder) {
            ImageRequestBuilder imageRequestBuilder = (ImageRequestBuilder) obj;
            imageRequestBuilder.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
            imageRequestBuilder.setCustomCacheName(str);
        }
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public final void setImageSRSize(Object obj, View view) {
        if (obj instanceof ImageRequest) {
            ((ImageRequest) obj).setSizeDeterminer(new C1141340fhJ(view));
        }
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public final BackgroundLayerDrawable createBackgroundImageDrawable(Context context, String str) {
        if (LynxEnv.inst().getBackgroundImageLoader() != null) {
            return LynxEnv.inst().getBackgroundImageLoader().loadImage(context, str);
        }
        return null;
    }

    public static boolean LIZJ(ImageRequestInfo imageRequestInfo, Drawable drawable, final AnimationListener animationListener) {
        if (drawable instanceof AnimatedDrawable2) {
            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) drawable;
            if (animationListener != null) {
                animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0z4X
                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                        animationListener.onAnimationStart(animatedDrawable22);
                    }

                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable22) {
                        if (animatedDrawable22.isRunning()) {
                            animationListener.onAnimationCurrentLoop(animatedDrawable22);
                        }
                    }

                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                        if (animatedDrawable22.isRunning()) {
                            animationListener.onAnimationCurrentLoop(animatedDrawable22);
                            animationListener.onAnimationFinalLoop(animatedDrawable22);
                        }
                    }
                });
            }
            final AnimationBackend animationBackend = animatedDrawable2.getAnimationBackend();
            final int loopCount = imageRequestInfo.getLoopCount();
            animatedDrawable2.setAnimationBackend(new AnimationBackendDelegate(animationBackend, loopCount) { // from class: X.0z4R
                public final int LIZ;

                @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
                public final int getLoopCount() {
                    return this.LIZ;
                }

                {
                    this.LIZ = loopCount;
                }
            });
            animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(animatedDrawable2.getAnimationBackend()));
            if (imageRequestInfo.isAutoPlay()) {
                animatedDrawable2.start();
                return true;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    @Override // com.lynx.tasm.service.ILynxImageService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void prefetchImage(java.lang.String r9, java.lang.Object r10, com.lynx.react.bridge.ReadableMap r11) {
        /*
            r8 = this;
            r7 = 0
            if (r11 != 0) goto L10
            r4 = r7
            r6 = r7
        L5:
            android.net.Uri r1 = android.net.Uri.parse(r9)
            java.lang.String r0 = r1.getScheme()
            if (r0 != 0) goto L23
            return
        L10:
            java.lang.String r0 = "priority"
            java.lang.String r4 = r11.getString(r0, r7)
            java.lang.String r0 = "cacheTarget"
            java.lang.String r6 = r11.getString(r0, r7)
            java.lang.String r0 = "additional-custom-info"
            com.lynx.react.bridge.ReadableMap r7 = r11.getMap(r0, r7)
            goto L5
        L23:
            com.facebook.imagepipeline.request.ImageRequestBuilder r5 = com.facebook.imagepipeline.request.ImageRequestBuilder.newBuilderWithSource(r1)
            com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder r1 = new com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder
            r1.<init>()
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r1.setBitmapConfig(r0)
            r0 = 0
            r1.setPreDecodeFrameCount(r0)
            com.facebook.imagepipeline.common.ImageDecodeOptions r0 = r1.build()
            r5.setImageDecodeOptions(r0)
            if (r7 == 0) goto L5e
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            com.lynx.react.bridge.ReadableMapKeySetIterator r2 = r7.keySetIterator()
        L47:
            boolean r0 = r2.hasNextKey()
            if (r0 == 0) goto L5b
            java.lang.String r1 = r2.nextKey()
            java.lang.String r0 = ""
            java.lang.String r0 = r7.getString(r1, r0)
            r3.put(r1, r0)
            goto L47
        L5b:
            r5.setCustomParam(r3)
        L5e:
            if (r6 == 0) goto L74
            java.lang.String r0 = "bitmap"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L74
            com.facebook.imagepipeline.request.ImageRequest r1 = r5.build()
            com.facebook.imagepipeline.core.ImagePipeline r0 = com.facebook.drawee.backends.pipeline.Fresco.getImagePipeline()
            r0.prefetchToBitmapCache(r1, r10)
            return
        L74:
            com.facebook.imagepipeline.request.ImageRequest r2 = r5.build()
            if (r4 == 0) goto L97
            java.lang.String r0 = "high"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L8c
            com.facebook.imagepipeline.common.Priority r1 = com.facebook.imagepipeline.common.Priority.HIGH
        L84:
            com.facebook.imagepipeline.core.ImagePipeline r0 = com.facebook.drawee.backends.pipeline.Fresco.getImagePipeline()
            r0.prefetchToDiskCache(r2, r10, r1)
            return
        L8c:
            java.lang.String r0 = "medium"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L97
            com.facebook.imagepipeline.common.Priority r1 = com.facebook.imagepipeline.common.Priority.MEDIUM
            goto L84
        L97:
            com.facebook.imagepipeline.common.Priority r1 = com.facebook.imagepipeline.common.Priority.LOW
            goto L84
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1886010z4O.prefetchImage(java.lang.String, java.lang.Object, com.lynx.react.bridge.ReadableMap):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0z4P, com.facebook.datasource.DataSubscriber] */
    @Override // com.lynx.tasm.service.ILynxImageService
    public final void fetchImage(final ImageRequestInfo imageRequestInfo, final ImageLoadListener imageLoadListener, final AnimationListener animationListener, Context context) {
        CloseableReference<CloseableImage> closeableReference;
        if (this.LIZLLL == null) {
            this.LIZLLL = context.getResources();
        }
        if (this.LIZ == null) {
            this.LIZ = new C1884780z2P(this.LIZLLL, Fresco.getImagePipelineFactory().getAnimatedDrawableFactory(context));
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = Fresco.getImagePipelineFactory().getBitmapMemoryCache();
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(imageRequestInfo.getUrl()));
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setPreDecodeFrameCount(0);
        if (imageRequestInfo.getConfig() != null) {
            imageDecodeOptionsBuilder.setBitmapConfig(imageRequestInfo.getConfig());
        }
        if (imageRequestInfo.isEnableGifLiteDecoder()) {
            imageDecodeOptionsBuilder.setCustomImageDecoder(new C1890260zBF());
        }
        if (imageRequestInfo.getCustomParam() != null) {
            imageRequestBuilderNewBuilderWithSource.setCustomParam(imageRequestInfo.getCustomParam());
        }
        imageRequestBuilderNewBuilderWithSource.setAutoRotateEnabled(true);
        imageRequestBuilderNewBuilderWithSource.setProgressiveRenderingEnabled(false);
        CacheKey postprocessedBitmapCacheKey = null;
        if (!imageRequestInfo.isEnableResourceHint() && imageRequestInfo.isEnableDownSampling()) {
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(imageRequestInfo.getResizeWidth(), imageRequestInfo.getResizeHeight()));
        }
        if (imageRequestInfo.getDiskCacheChoice() != null && 1 == imageRequestInfo.getDiskCacheChoice().intValue()) {
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.SMALL);
        }
        if (imageRequestInfo.isEnableAsyncRequest()) {
            imageRequestBuilderNewBuilderWithSource.setRequestPriority(Priority.HIGH);
        }
        if (imageRequestInfo.getProcessors() != null && !imageRequestInfo.getProcessors().isEmpty()) {
            final List<BitmapPostProcessor> processors = imageRequestInfo.getProcessors();
            final Bitmap.Config config = imageRequestInfo.getConfig();
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(new Postprocessor(config, processors) { // from class: X.0wE7
                public final List<BitmapPostProcessor> LIZ;
                public final Bitmap.Config LIZIZ;

                @Override // com.facebook.imagepipeline.request.Postprocessor
                public final String getName() {
                    StringBuilder sb = new StringBuilder();
                    for (BitmapPostProcessor bitmapPostProcessor : this.LIZ) {
                        if (sb.length() > 0) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb.append(bitmapPostProcessor.getName());
                    }
                    sb.insert(0, "MultiPostProcessor (");
                    sb.append(")");
                    return sb.toString();
                }

                @Override // com.facebook.imagepipeline.request.Postprocessor
                public final CacheKey getPostprocessorCacheKey() {
                    LinkedList linkedList = new LinkedList();
                    Iterator<BitmapPostProcessor> it = this.LIZ.iterator();
                    while (it.hasNext()) {
                        linkedList.push(new SimpleCacheKey(it.next().getPostprocessorCacheKey()));
                    }
                    return new MultiCacheKey(linkedList);
                }

                {
                    this.LIZIZ = config;
                    this.LIZ = processors;
                }

                @Override // com.facebook.imagepipeline.request.Postprocessor
                public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) throws Throwable {
                    Bitmap bitmap2;
                    CloseableReference<Bitmap> closeableReference2 = null;
                    try {
                        CloseableReference<Bitmap> closeableReferenceCreateBitmapInternal = null;
                        CloseableReference closeableReferenceCloneOrNull = null;
                        for (BitmapPostProcessor bitmapPostProcessor : this.LIZ) {
                            try {
                                Bitmap.Config config2 = this.LIZIZ;
                                if (config2 == null) {
                                    config2 = bitmap.getConfig();
                                }
                                int width = bitmap.getWidth();
                                int height = bitmap.getHeight();
                                if (config2 == null) {
                                    config2 = BasePostprocessor.FALLBACK_BITMAP_CONFIGURATION;
                                }
                                closeableReferenceCreateBitmapInternal = platformBitmapFactory.createBitmapInternal(width, height, config2);
                                if (closeableReferenceCreateBitmapInternal.get().getConfig() == bitmap.getConfig()) {
                                    Bitmaps.copyBitmap(closeableReferenceCreateBitmapInternal.get(), bitmap);
                                } else {
                                    new Canvas(closeableReferenceCreateBitmapInternal.get()).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                }
                                if (closeableReferenceCloneOrNull == null) {
                                    bitmap2 = bitmap;
                                } else {
                                    bitmap2 = (Bitmap) closeableReferenceCloneOrNull.get();
                                }
                                bitmapPostProcessor.process(bitmap2, closeableReferenceCreateBitmapInternal.get());
                                CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceCloneOrNull);
                                closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceCreateBitmapInternal);
                            } catch (Throwable th) {
                                th = th;
                                closeableReference2 = closeableReferenceCreateBitmapInternal;
                                CloseableReference.closeSafely(closeableReference2);
                                throw th;
                            }
                        }
                        CloseableReference<Bitmap> closeableReferenceCloneOrNull2 = CloseableReference.cloneOrNull(closeableReferenceCreateBitmapInternal);
                        CloseableReference.closeSafely(closeableReferenceCreateBitmapInternal);
                        return closeableReferenceCloneOrNull2;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            });
        }
        final ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        InstrumentedMemoryCache instrumentedMemoryCache = this.LIZIZ;
        Object callerContext = imageRequestInfo.getCallerContext();
        if (C1886060z4T.LIZ == null) {
            C1886060z4T.LIZ = Fresco.getImagePipeline().getCacheKeyFactory();
        }
        if (C1886060z4T.LIZ != null && imageRequestBuild != null) {
            postprocessedBitmapCacheKey = imageRequestBuild.getPostprocessor() != null ? C1886060z4T.LIZ.getPostprocessedBitmapCacheKey(imageRequestBuild, callerContext) : C1886060z4T.LIZ.getBitmapCacheKey(imageRequestBuild, callerContext);
        }
        if (instrumentedMemoryCache != null && postprocessedBitmapCacheKey != null && (closeableReference = instrumentedMemoryCache.get(postprocessedBitmapCacheKey)) != null) {
            CloseableImage closeableImage = closeableReference.get();
            this.LIZJ.put(imageRequestInfo, closeableReference);
            if (closeableImage instanceof CloseableStaticBitmap) {
                imageLoadListener.onSuccess(new ImageContent(((CloseableBitmap) closeableImage).getUnderlyingBitmap()), imageRequestInfo, new ImageInfo(closeableImage.getWidth(), closeableImage.getHeight(), false));
                return;
            }
        }
        final ?? r3 = new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0z4P
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                imageLoadListener.onFailure(ImageErrorCodeUtils.checkImageException(dataSource.getFailureCause()), dataSource.getFailureCause());
            }

            /* JADX WARN: Finally extract failed */
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                ImageContent imageContent;
                boolean zLIZJ;
                C1886010z4O c1886010z4O = this.LIZLLL;
                ImageRequestInfo imageRequestInfo2 = imageRequestInfo;
                ImageLoadListener imageLoadListener2 = imageLoadListener;
                AnimationListener animationListener2 = animationListener;
                c1886010z4O.getClass();
                CloseableReference<CloseableImage> result = dataSource.getResult();
                try {
                    try {
                        CloseableImage closeableImage2 = result.get();
                        if (closeableImage2 instanceof CloseableStaticBitmap) {
                            imageContent = new ImageContent(((CloseableStaticBitmap) closeableImage2).getUnderlyingBitmap());
                            zLIZJ = false;
                        } else {
                            Drawable drawableCreateDrawable = c1886010z4O.LIZ.createDrawable(result.get());
                            imageContent = new ImageContent(drawableCreateDrawable);
                            zLIZJ = C1886010z4O.LIZJ(imageRequestInfo2, drawableCreateDrawable, animationListener2);
                        }
                        c1886010z4O.LIZJ.put(imageRequestInfo2, result.m680clone());
                        imageLoadListener2.onSuccess(imageContent, imageRequestInfo2, new ImageInfo(closeableImage2.getWidth(), closeableImage2.getHeight(), zLIZJ));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ly.se.ima.LynxImageService", "handleImageLoadSuccess", "java/lang/Exception", ProfileManager.VERSION);
                        CloseableReference.closeSafely(result);
                        imageLoadListener2.onFailure(30102, e);
                    }
                    CloseableReference.closeSafely(result);
                } catch (Throwable th) {
                    CloseableReference.closeSafely(result);
                    throw th;
                }
            }
        };
        if (imageRequestInfo.isEnableAsyncRequest()) {
            LynxThreadPool.getImageRequestExecutor().execute(new Runnable() { // from class: X.0z4Q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuild, imageRequestInfo.getCallerContext()).subscribe(r3, this.d.LJ);
                }
            });
        } else {
            Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuild, imageRequestInfo.getCallerContext()).subscribe(r3, this.LJ);
        }
    }

    public static void LIZIZ(final Bitmap bitmap, final GenericDraweeHierarchy genericDraweeHierarchy, final ImageRequest imageRequest, ScalingUtils.ScaleType scaleType, final long j, int i, int i2, String str) {
        if (genericDraweeHierarchy != null && imageRequest != null) {
            if (bitmap != null && !bitmap.isRecycled()) {
                final C1620730sAW c1620730sAW = new C1620730sAW(bitmap, i, i2, scaleType);
                UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: X.0z3f
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Bitmap bitmap2 = bitmap;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            imageRequest.setPreviewDecodeTime(jUptimeMillis - j);
                            imageRequest.setPreviewDecodeEnd(jUptimeMillis);
                            genericDraweeHierarchy.setPlaceholderImage(c1620730sAW, ScalingUtils.ScaleType.FIT_XY);
                        }
                    }
                });
            } else {
                imageRequest.setPreviewError(str);
            }
        }
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public final void setImagePlaceHolderHash(final Object obj, final Object obj2, final Object obj3, final String str, String str2, int i, int i2, int i3, int i4, boolean z) {
        if ((obj2 instanceof ImageRequest) && (obj instanceof GenericDraweeHierarchy) && (obj3 instanceof ScalingUtils.ScaleType)) {
            if (!z) {
                ImageRequest imageRequest = (ImageRequest) obj2;
                imageRequest.setPreviewUsed(true);
                imageRequest.setPreviewAlgo(1);
                final C1884810z2S c1884810z2S = new C1884810z2S(i, i2);
                final long jUptimeMillis = SystemClock.uptimeMillis();
                new C1884830z2U(str, c1884810z2S, new InterfaceC1884840z2V() { // from class: X.0z3g
                    @Override // X.InterfaceC1884840z2V
                    public final void decodeResult(Bitmap bitmap) {
                        C1886010z4O c1886010z4O = this.LJI;
                        GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) obj;
                        ImageRequest imageRequest2 = (ImageRequest) obj2;
                        ScalingUtils.ScaleType scaleType = (ScalingUtils.ScaleType) obj3;
                        long j = jUptimeMillis;
                        int targetWidth = c1884810z2S.getTargetWidth();
                        int targetHeight = c1884810z2S.getTargetHeight();
                        String str3 = str;
                        c1886010z4O.getClass();
                        C1886010z4O.LIZIZ(bitmap, genericDraweeHierarchy, imageRequest2, scaleType, j, targetWidth, targetHeight, str3);
                    }
                });
                return;
            }
            ImageRequest imageRequest2 = (ImageRequest) obj2;
            imageRequest2.setPreviewUsed(true);
            imageRequest2.setPreviewAlgo(2);
            final long jUptimeMillis2 = SystemClock.uptimeMillis();
            final C1885490z3Y c1885490z3Y = new C1885490z3Y(i4, i3, i, i2);
            if (!TextUtils.isEmpty(str2)) {
                new C1885470z3W(str, str2, c1885490z3Y, new InterfaceC1885460z3V() { // from class: X.0z3h
                    @Override // X.InterfaceC1885460z3V
                    public final void decodeResult(Bitmap bitmap) {
                        C1886010z4O c1886010z4O = this.LJI;
                        GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) obj;
                        ImageRequest imageRequest3 = (ImageRequest) obj2;
                        ScalingUtils.ScaleType scaleType = (ScalingUtils.ScaleType) obj3;
                        long j = jUptimeMillis2;
                        int width = c1885490z3Y.getWidth();
                        int height = c1885490z3Y.getHeight();
                        String str3 = str;
                        c1886010z4O.getClass();
                        C1886010z4O.LIZIZ(bitmap, genericDraweeHierarchy, imageRequest3, scaleType, j, width, height, str3);
                    }
                });
            } else {
                new C1885470z3W(str, c1885490z3Y, new InterfaceC1885460z3V() { // from class: X.0z3i
                    @Override // X.InterfaceC1885460z3V
                    public final void decodeResult(Bitmap bitmap) {
                        C1886010z4O c1886010z4O = this.LJI;
                        GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) obj;
                        ImageRequest imageRequest3 = (ImageRequest) obj2;
                        ScalingUtils.ScaleType scaleType = (ScalingUtils.ScaleType) obj3;
                        long j = jUptimeMillis2;
                        int width = c1885490z3Y.getWidth();
                        int height = c1885490z3Y.getHeight();
                        String str3 = str;
                        c1886010z4O.getClass();
                        C1886010z4O.LIZIZ(bitmap, genericDraweeHierarchy, imageRequest3, scaleType, j, width, height, str3);
                    }
                });
            }
        }
    }
}
