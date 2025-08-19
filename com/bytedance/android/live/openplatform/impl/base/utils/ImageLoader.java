package com.bytedance.android.live.openplatform.impl.base.utils;

import X.AbstractC1606960roJ;
import X.C04YG;
import X.C06KA;
import X.C1471890oIS;
import X.C1621630sBy;
import X.C2359291HGy;
import X.InterfaceC1470560oGJ;
import X.InterfaceC1702306eo;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.openplatform.api.utils.image.ImageTag;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.base.utils.ImageLoader;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;
import com.facebook.fresco.animation.bitmap.BitmapAnimationBackend;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.concurrent.Executor;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ImageLoader implements InterfaceC1470560oGJ {
    public static final ImageLoader LIZ = new ImageLoader();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ImageFromSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ImageFromSource[] $VALUES;
        public static final ImageFromSource DISK_CACHE;
        public static final ImageFromSource LOCAL;
        public static final ImageFromSource MEMORY_CACHE;
        public static final ImageFromSource NETWORK;
        public static final ImageFromSource UNKNOWN;

        public static EnumEntries<ImageFromSource> getEntries() {
            return $ENTRIES;
        }

        public static ImageFromSource[] values() {
            return (ImageFromSource[]) $VALUES.clone();
        }

        static {
            ImageFromSource imageFromSource = new ImageFromSource("UNKNOWN", 0);
            UNKNOWN = imageFromSource;
            ImageFromSource imageFromSource2 = new ImageFromSource("NETWORK", 1);
            NETWORK = imageFromSource2;
            ImageFromSource imageFromSource3 = new ImageFromSource("MEMORY_CACHE", 2);
            MEMORY_CACHE = imageFromSource3;
            ImageFromSource imageFromSource4 = new ImageFromSource("DISK_CACHE", 3);
            DISK_CACHE = imageFromSource4;
            ImageFromSource imageFromSource5 = new ImageFromSource("LOCAL", 4);
            LOCAL = imageFromSource5;
            ImageFromSource[] imageFromSourceArr = {imageFromSource, imageFromSource2, imageFromSource3, imageFromSource4, imageFromSource5};
            $VALUES = imageFromSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(imageFromSourceArr);
        }

        public static ImageFromSource valueOf(String str) {
            return (ImageFromSource) Enum.valueOf(ImageFromSource.class, str);
        }

        public ImageFromSource(String str, int i) {
        }
    }

    public static void LIZLLL(String str) {
        if (C06KA.LIZ.getValue().LJIIJ() != 0 && str != null && str.length() != 0) {
            ImageRequest imageRequestFromUri = ImageRequest.fromUri(str);
            if (!Fresco.getImagePipeline().isInBitmapMemoryCache(imageRequestFromUri)) {
                Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestFromUri, C1621630sBy.LJI());
            }
        }
    }

    public static void LJ(String str) {
        if (C06KA.LIZ.getValue().LJIIJ() != 0 && str.length() != 0) {
            final ImageRequest imageRequestFromUri = ImageRequest.fromUri(str);
            Fresco.getImagePipeline().isInDiskCache(imageRequestFromUri).subscribe(new AbstractC1606960roJ() { // from class: X.0roG
                @Override // X.AbstractC1606960roJ
                public final void LIZ(DataSource<Boolean> dataSource) {
                    Fresco.getImagePipeline().prefetchToDiskCache(imageRequestFromUri, C1621630sBy.LJI());
                }

                @Override // X.AbstractC1606960roJ
                public final void LIZIZ(boolean z) {
                    if (!z) {
                        Fresco.getImagePipeline().prefetchToDiskCache(imageRequestFromUri, C1621630sBy.LJI());
                    }
                }
            }, new Executor() { // from class: X.0oL3
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    if (runnable != null) {
                        runnable.run();
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1470560oGJ
    public final void LIZIZ(HSImageView hSImageView, int i, C1471890oIS c1471890oIS) {
        ImageRequestBuilder imageRequestBuilderNewBuilderWithResourceId = ImageRequestBuilder.newBuilderWithResourceId(i);
        Intrinsics.checkNotNullExpressionValue(imageRequestBuilderNewBuilderWithResourceId, "newBuilderWithResourceId(...)");
        LIZJ(hSImageView, imageRequestBuilderNewBuilderWithResourceId, c1471890oIS);
    }

    @Override // X.InterfaceC1470560oGJ
    public final void LIZ(SimpleDraweeView simpleDraweeView, String str, C1471890oIS c1471890oIS) {
        if (str != null && str.length() != 0) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            Intrinsics.checkNotNullExpressionValue(imageRequestBuilderNewBuilderWithSource, "newBuilderWithSource(...)");
            LIZJ(simpleDraweeView, imageRequestBuilderNewBuilderWithSource, c1471890oIS);
        }
    }

    public static void LIZJ(final SimpleDraweeView simpleDraweeView, ImageRequestBuilder imageRequestBuilder, final C1471890oIS c1471890oIS) {
        if (simpleDraweeView == null) {
            return;
        }
        final ImageTag imageTag = c1471890oIS.LIZ;
        if (imageTag == null) {
            imageTag = ImageTag.UNKNOWN;
        }
        final String string = imageRequestBuilder.getSourceUri().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        imageRequestBuilder.setRequestListener(new BaseRequestListener() { // from class: X.0oKr
            public long LIZ = -1;
            public String LIZIZ = "";
            public ImageLoader.ImageFromSource LIZJ = ImageLoader.ImageFromSource.UNKNOWN;

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestCancellation(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(imageTag.name());
                sb.append("-onRequestCancellation");
                C268930AZc.LIZJ("OpenPlatformImageLoader", StringBuilderCache.release(sb));
                ImageLoader.LJFF(this.LIZ, String.valueOf(imageTag.getTagInt()), string, this.LIZIZ, -2, "", this.LIZJ);
            }

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(imageTag.name());
                sb.append("-onRequestSuccess, isPrefetch: ");
                sb.append(z);
                C268930AZc.LIZJ("OpenPlatformImageLoader", StringBuilderCache.release(sb));
                ImageLoader.LJFF(this.LIZ, String.valueOf(imageTag.getTagInt()), string, this.LIZIZ, 1, "", this.LIZJ);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
            /* JADX WARN: Removed duplicated region for block: B:6:0x002f  */
            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onUltimateProducerReached(java.lang.String r3, java.lang.String r4, boolean r5) {
                /*
                    r2 = this;
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    com.bytedance.android.live.openplatform.api.utils.image.ImageTag r0 = r3
                    java.lang.String r0 = r0.name()
                    r1.append(r0)
                    java.lang.String r0 = "-onUltimateProducerReached: "
                    r1.append(r0)
                    r1.append(r4)
                    java.lang.String r0 = ", success: "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "OpenPlatformImageLoader"
                    X.C268930AZc.LIZJ(r0, r1)
                    if (r4 == 0) goto L2f
                    int r0 = r4.hashCode()
                    switch(r0) {
                        case -1683996557: goto L34;
                        case -1307634203: goto L3f;
                        case -1224383234: goto L48;
                        case 656304759: goto L53;
                        case 957714404: goto L5e;
                        default: goto L2f;
                    }
                L2f:
                    com.bytedance.android.live.openplatform.impl.base.utils.ImageLoader$ImageFromSource r0 = com.bytedance.android.live.openplatform.impl.base.utils.ImageLoader.ImageFromSource.UNKNOWN
                L31:
                    r2.LIZJ = r0
                    return
                L34:
                    java.lang.String r0 = "LocalResourceFetchProducer"
                    boolean r0 = r4.equals(r0)
                    if (r0 == 0) goto L2f
                    com.bytedance.android.live.openplatform.impl.base.utils.ImageLoader$ImageFromSource r0 = com.bytedance.android.live.openplatform.impl.base.utils.ImageLoader.ImageFromSource.LOCAL
                    goto L31
                L3f:
                    java.lang.String r0 = "EncodedMemoryCacheProducer"
                    boolean r0 = r4.equals(r0)
                    if (r0 != 0) goto L67
                    goto L2f
                L48:
                    java.lang.String r0 = "NetworkFetchProducer"
                    boolean r0 = r4.equals(r0)
                    if (r0 == 0) goto L2f
                    com.bytedance.android.live.openplatform.impl.base.utils.ImageLoader$ImageFromSource r0 = com.bytedance.android.live.openplatform.impl.base.utils.ImageLoader.ImageFromSource.NETWORK
                    goto L31
                L53:
                    java.lang.String r0 = "DiskCacheProducer"
                    boolean r0 = r4.equals(r0)
                    if (r0 == 0) goto L2f
                    com.bytedance.android.live.openplatform.impl.base.utils.ImageLoader$ImageFromSource r0 = com.bytedance.android.live.openplatform.impl.base.utils.ImageLoader.ImageFromSource.DISK_CACHE
                    goto L31
                L5e:
                    java.lang.String r0 = "BitmapMemoryCacheProducer"
                    boolean r0 = r4.equals(r0)
                    if (r0 != 0) goto L67
                    goto L2f
                L67:
                    com.bytedance.android.live.openplatform.impl.base.utils.ImageLoader$ImageFromSource r0 = com.bytedance.android.live.openplatform.impl.base.utils.ImageLoader.ImageFromSource.MEMORY_CACHE
                    goto L31
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1473380oKr.onUltimateProducerReached(java.lang.String, java.lang.String, boolean):void");
            }

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(imageTag.name());
                sb.append("-onRequestFailure, isPrefetch: ");
                sb.append(z);
                C268930AZc.LIZJ("OpenPlatformImageLoader", StringBuilderCache.release(sb));
                ImageLoader.LJFF(this.LIZ, String.valueOf(imageTag.getTagInt()), string, this.LIZIZ, -1, String.valueOf(th), this.LIZJ);
            }

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
                String str2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(imageTag.name());
                sb.append("-onRequestStart, isPrefetch: ");
                sb.append(z);
                C268930AZc.LIZJ("OpenPlatformImageLoader", StringBuilderCache.release(sb));
                this.LIZ = SystemClock.uptimeMillis();
                ImageTag imageTag2 = imageTag;
                if (imageTag2 == ImageTag.SNOW_FLAKE || imageTag2 == ImageTag.SPREAD_FLOWERS ? C1473370oKq.LIZIZ(PerformanceScene.SNOW_FLAKE).LIZJ("is_from_enter") : !((imageTag2 != ImageTag.SMALL_CARD_OUT && imageTag2 != ImageTag.EXPLAIN_CARD_COVER && imageTag2 != ImageTag.SMALL_CARD_OUT_V2) || !C1473370oKq.LIZIZ(PerformanceScene.EXPLAIN_CARD).LIZJ("is_from_enter"))) {
                    str2 = "enter";
                } else {
                    str2 = "msg";
                }
                this.LIZIZ = str2;
                this.LIZJ = ImageLoader.ImageFromSource.UNKNOWN;
            }
        });
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilder.build());
        final BaseControllerListener<ImageInfo> baseControllerListener = c1471890oIS.LIZIZ;
        if (baseControllerListener != null) {
            final String string2 = imageRequestBuilder.getSourceUri().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new ControllerListener<ImageInfo>(simpleDraweeView, baseControllerListener, string2, c1471890oIS) { // from class: X.0oPS
                public final SimpleDraweeView LIZ;
                public final BaseControllerListener<ImageInfo> LIZIZ;
                public final String LIZJ;
                public final C1471890oIS LIZLLL;

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageFailed(String str, Throwable th) {
                    this.LIZIZ.onIntermediateImageFailed(str, th);
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onRelease(String str) {
                    this.LIZIZ.onRelease(str);
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onSubmit(String str, Object obj) {
                    this.LIZIZ.onSubmit(str, obj);
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageSet(String str, ImageInfo imageInfo) {
                    this.LIZIZ.onIntermediateImageSet(str, imageInfo);
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    if (this.LIZLLL.LIZJ) {
                        DraweeController controller = this.LIZ.getController();
                        Intrinsics.checkNotNull(controller, "null cannot be cast to non-null type com.facebook.drawee.controller.AbstractDraweeController<*, com.facebook.imagepipeline.image.ImageInfo>");
                        ((AbstractDraweeController) controller).removeControllerListener(this);
                    }
                    this.LIZIZ.onFailure(str, th);
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    BitmapAnimationBackend bitmapAnimationBackend;
                    AnimationBackendDelegate animationBackendDelegate;
                    if (this.LIZLLL.LIZJ) {
                        DraweeController controller = this.LIZ.getController();
                        Intrinsics.checkNotNull(controller, "null cannot be cast to non-null type com.facebook.drawee.controller.AbstractDraweeController<*, com.facebook.imagepipeline.image.ImageInfo>");
                        ((AbstractDraweeController) controller).removeControllerListener(this);
                    }
                    C1471890oIS c1471890oIS2 = this.LIZLLL;
                    final ImageTag imageTag2 = c1471890oIS2.LIZ;
                    if (c1471890oIS2.LIZLLL) {
                        final String str2 = this.LIZJ;
                        if (animatable instanceof AnimatedDrawable2) {
                            AnimationBackend animationBackend = ((AnimatedDrawable2) animatable).getAnimationBackend();
                            AnimationBackend animationBackend2 = null;
                            if ((animationBackend instanceof AnimationBackendDelegate) && (animationBackendDelegate = (AnimationBackendDelegate) animationBackend) != null) {
                                animationBackend2 = animationBackendDelegate.getAnimationBackend();
                            }
                            if ((animationBackend2 instanceof BitmapAnimationBackend) && (bitmapAnimationBackend = (BitmapAnimationBackend) animationBackend2) != null) {
                                bitmapAnimationBackend.setFrameListener(new BitmapAnimationBackend.FrameListener() { // from class: X.0oPR
                                    public long LIZ = -1;
                                    public int LIZIZ = -1;
                                    public int LIZJ;

                                    @Override // com.facebook.fresco.animation.bitmap.BitmapAnimationBackend.FrameListener
                                    public final void onFrameDropped(BitmapAnimationBackend bitmapAnimationBackend2, int i) {
                                    }

                                    @Override // com.facebook.fresco.animation.bitmap.BitmapAnimationBackend.FrameListener
                                    public final void onDrawFrameStart(BitmapAnimationBackend bitmapAnimationBackend2, int i) {
                                        if (i == 0) {
                                            this.LIZ = SystemClock.uptimeMillis();
                                            this.LIZIZ = -1;
                                            this.LIZJ = 0;
                                        }
                                    }

                                    @Override // com.facebook.fresco.animation.bitmap.BitmapAnimationBackend.FrameListener
                                    public final void onFrameDrawn(BitmapAnimationBackend bitmapAnimationBackend2, int i, int i2) {
                                        int frameCount;
                                        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
                                        if (i == this.LIZIZ) {
                                            this.LIZJ++;
                                        }
                                        if (bitmapAnimationBackend2 != null && (frameCount = bitmapAnimationBackend2.getFrameCount()) > 0 && i == frameCount - 1) {
                                            long j = this.LIZ;
                                            String strName = imageTag2.name();
                                            String str3 = str2;
                                            int i3 = this.LIZJ;
                                            long jUptimeMillis = 0;
                                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                                            if (roomContextLIZLLL == null || (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) == null || !interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
                                                if (j != -1) {
                                                    jUptimeMillis = SystemClock.uptimeMillis() - j;
                                                }
                                                C2359291HGy.LIZLLL().sendLogWithPrefixCheck("mp_live_audience_animatable_frame_monitor", false, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("_param_for_special", "micro_app"), TuplesKt.to("image_id", strName), TuplesKt.to("image_url", str3), TuplesKt.to("frame_count", String.valueOf(frameCount)), TuplesKt.to("drop_count", String.valueOf(i3)), TuplesKt.to("duration", String.valueOf(jUptimeMillis))), Room.class);
                                            }
                                        }
                                        this.LIZIZ = i;
                                    }
                                });
                            }
                        }
                    }
                    this.LIZIZ.onFinalImageSet(str, imageInfo, animatable);
                }

                {
                    Intrinsics.checkNotNullParameter(simpleDraweeView, "view");
                    Intrinsics.checkNotNullParameter(baseControllerListener, "listener");
                    Intrinsics.checkNotNullParameter(string2, "url");
                    Intrinsics.checkNotNullParameter(c1471890oIS, "config");
                    this.LIZ = simpleDraweeView;
                    this.LIZIZ = baseControllerListener;
                    this.LIZJ = string2;
                    this.LIZLLL = c1471890oIS;
                }
            });
        }
        simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public static void LJFF(long j, String str, String str2, String str3, int i, String str4, ImageFromSource imageFromSource) {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        long jUptimeMillis = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            return;
        }
        if (j != -1) {
            jUptimeMillis = SystemClock.uptimeMillis() - j;
        }
        C2359291HGy.LIZLLL().sendLogWithPrefixCheck("mp_live_audience_image_monitor", false, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("_param_for_special", "micro_app"), TuplesKt.to("image_id", str), TuplesKt.to("image_url", str2), TuplesKt.to(Scene.SCENE_SERVICE, str3), TuplesKt.to("load_status", String.valueOf(i)), TuplesKt.to("load_status_desc", String.valueOf(str4)), TuplesKt.to("from_source", String.valueOf(imageFromSource.ordinal())), TuplesKt.to("duration", String.valueOf(jUptimeMillis))), Room.class);
    }
}
