package com.bytedance.android.gamecp.hybrid_impl.lynx;

import X.C1478570oTE;
import X.C1884220z1V;
import X.C1EWE;
import X.C2323621Fqf;
import X.C646030PFm;
import X.InterfaceC19606011gV;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.gamecp.common.setting.config.GamePromoteIconLocation;
import com.bytedance.android.gamecp.hybrid_api.LoadImageResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.ImageInterceptor;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class GameCpAnnieLynxViewClient extends LynxViewClient {
    public static final C2323621Fqf Companion = new Object() { // from class: X.1Fqf
    };
    public final LynxViewClient origin;
    public final Map<String, Object> params;
    public C1884220z1V preloadItemConfig;
    public final String sense;

    @Override // com.lynx.tasm.LynxViewClient
    public void onFirstLoadPerfReady(LynxPerfMetric lynxPerfMetric) {
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onFirstScreen() {
        this.origin.onFirstScreen();
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onLoadSuccess() {
        this.origin.onLoadSuccess();
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onLynxViewAndJSRuntimeDestroy() {
        this.origin.onLynxViewAndJSRuntimeDestroy();
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onPageUpdate() {
        this.origin.onPageUpdate();
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onRuntimeReady() {
        this.origin.onRuntimeReady();
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onUpdateDataWithoutChange() {
        this.origin.onUpdateDataWithoutChange();
    }

    private final boolean isGamePromoteIconSense() {
        return Intrinsics.areEqual(this.sense, GamePromoteIconLocation.GAME_PROMOTE_ICON.getLocation());
    }

    private final Triple<String, String, String> getParams() {
        Object obj = "";
        if (isGamePromoteIconSense()) {
            Object obj2 = this.params.get("room_id");
            if (!(obj2 instanceof String) || obj2 == null) {
                obj2 = "";
            }
            Object obj3 = this.params.get("unique_key");
            if (!(obj3 instanceof String) || obj3 == null) {
                obj3 = "";
            }
            Object obj4 = this.params.get("source");
            if ((obj4 instanceof String) && obj4 != null) {
                obj = obj4;
            }
            return new Triple<>(obj2, obj3, obj);
        }
        return new Triple<>("", "", "");
    }

    @Override // com.lynx.tasm.LynxViewClient
    @Deprecated(message = "Deprecated in Java")
    public void onLoadFailed(String str) {
        this.origin.onLoadFailed(str);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onPageStart(String str) {
        this.origin.onPageStart(str);
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    public void onReceivedError(LynxError lynxError) {
        this.origin.onReceivedError(lynxError);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
        this.origin.onScrollStart(scrollInfo);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
        this.origin.onScrollStop(scrollInfo);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onTimingSetup(Map<String, Object> map) {
        this.origin.onTimingSetup(map);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onUpdatePerfReady(LynxPerfMetric lynxPerfMetric) {
        this.origin.onUpdatePerfReady(lynxPerfMetric);
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
    @Deprecated(message = "Deprecated in Java")
    public String shouldRedirectImageUrl(String str) {
        return this.origin.shouldRedirectImageUrl(str);
    }

    public final void updateParams(Map<String, Object> newParams) {
        Intrinsics.checkNotNullParameter(newParams, "newParams");
        this.params.putAll(newParams);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        this.origin.onTimingUpdate(map, map2, str);
    }

    private final ImageRequest createImageRequest(String str, float f, float f2) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
            imageDecodeOptionsBuilderNewBuilder.setBitmapConfig(this.preloadItemConfig.LIZ());
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilderNewBuilder.build());
            if (this.preloadItemConfig.LJFF()) {
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(ResizeOptions.forDimensions((int) f, (int) f2));
            }
            return imageRequestBuilderNewBuilderWithSource.build();
        }
        return null;
    }

    public GameCpAnnieLynxViewClient(LynxViewClient origin, String sense, C1884220z1V preloadItemConfig, Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(preloadItemConfig, "preloadItemConfig");
        Intrinsics.checkNotNullParameter(params, "params");
        this.origin = origin;
        this.sense = sense;
        this.preloadItemConfig = preloadItemConfig;
        this.params = params;
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
    public void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler handler) {
        InterfaceC19606011gV interfaceC19606011gV;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Triple<String, String, String> params = getParams();
        String first = params.getFirst();
        String second = params.getSecond();
        String third = params.getThird();
        if (isGamePromoteIconSense() && (interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class)) != null) {
            interfaceC19606011gV.setImageLoadReason(0, null, null, null, first, second, third);
        }
        if (isGamePromoteIconSense()) {
            getCacheImage(first, handler, context, str, str2, f, f2, transformer);
        } else {
            invokeOldVersion(str2, f, f2, handler, context, str, transformer);
        }
    }

    private final void invokeOldVersion(String str, float f, float f2, ImageInterceptor.CompletionHandler completionHandler, Context context, String str2, Transformer transformer) {
        InterfaceC19606011gV interfaceC19606011gV;
        InterfaceC19606011gV interfaceC19606011gV2;
        C1EWE.LIZIZ(4, "AnnieLynxViewClient", "loadImage: invoke old version start");
        Triple<String, String, String> params = getParams();
        String first = params.getFirst();
        String second = params.getSecond();
        String third = params.getThird();
        if ((str == null || str.length() == 0) && isGamePromoteIconSense()) {
            InterfaceC19606011gV interfaceC19606011gV3 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV3 != null) {
                interfaceC19606011gV3.setImageLoadReason(5, null, null, null, first, second, third);
                return;
            }
            return;
        }
        ImageRequest imageRequestCreateImageRequest = createImageRequest(str, f, f2);
        CloseableReference<CloseableImage> cachedImage = Fresco.getImagePipeline().getCachedImage(Fresco.getImagePipeline().getCacheKey(imageRequestCreateImageRequest, null));
        if (cachedImage != null) {
            C1EWE.LIZIZ(4, "AnnieLynxViewClient", "loadImage: hit cache and callback--");
            if (isGamePromoteIconSense() && (interfaceC19606011gV2 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class)) != null) {
                interfaceC19606011gV2.setImageLoadReason(1, null, null, null, first, second, third);
            }
            C1478570oTE.LIZ().LIZIZ(new LoadImageResult(true, this.sense, str));
            completionHandler.imageLoadCompletion(cachedImage, null);
            return;
        }
        if (isGamePromoteIconSense() && (interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class)) != null) {
            interfaceC19606011gV.setImageLoadReason(2, str, null, null, first, second, third);
        }
        C1478570oTE.LIZ().LIZIZ(new LoadImageResult(false, this.sense, str));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadImage: src =");
        sb.append(str);
        sb.append(", width =");
        sb.append(f);
        sb.append(", height=");
        sb.append(f2);
        sb.append(" ,imageRequest=");
        sb.append(imageRequestCreateImageRequest);
        C1EWE.LIZIZ(4, "AnnieLynxViewClient", StringBuilderCache.release(sb));
        this.origin.loadImage(context, str2, str, f, f2, transformer, completionHandler);
    }

    private final void getCacheImage(final String str, final ImageInterceptor.CompletionHandler completionHandler, final Context context, final String str2, final String str3, final float f, final float f2, final Transformer transformer) {
        Pair<Boolean, String> cachedIconBitmap;
        String second;
        try {
            Triple<String, String, String> params = getParams();
            final String first = params.getFirst();
            final String second2 = params.getSecond();
            final String third = params.getThird();
            InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            try {
                if (interfaceC19606011gV != null) {
                    cachedIconBitmap = interfaceC19606011gV.getCachedIconBitmap(first, second2, third, new Function1<CloseableReference<CloseableImage>, Unit>() { // from class: com.bytedance.android.gamecp.hybrid_impl.lynx.GameCpAnnieLynxViewClient$getCacheImage$1$result$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(CloseableReference<CloseableImage> closeableReference) {
                            CloseableReference<CloseableImage> closeableReference2 = closeableReference;
                            if (closeableReference2 != null) {
                                InterfaceC19606011gV interfaceC19606011gV2 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                                if (interfaceC19606011gV2 != null) {
                                    interfaceC19606011gV2.setImageLoadReason(1, null, null, null, first, second2, third);
                                }
                                completionHandler.imageLoadCompletion(closeableReference2, null);
                            } else {
                                InterfaceC19606011gV interfaceC19606011gV3 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                                if (interfaceC19606011gV3 != null) {
                                    interfaceC19606011gV3.setImageLoadReason(2, null, "callback_result_empty", null, str, second2, third);
                                }
                                this.origin.loadImage(context, str2, str3, f, f2, transformer, completionHandler);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    if (cachedIconBitmap != null && !cachedIconBitmap.getFirst().booleanValue()) {
                        InterfaceC19606011gV interfaceC19606011gV2 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                        if (interfaceC19606011gV2 != null) {
                            interfaceC19606011gV2.setImageLoadReason(3, null, cachedIconBitmap.getSecond(), null, first, second2, third);
                        }
                        this.origin.loadImage(context, str2, str3, f, f2, transformer, completionHandler);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadImage end : roomID =");
                    sb.append(str);
                    sb.append(", ");
                    sb.append(second2);
                    sb.append("  ,result=");
                    sb.append(cachedIconBitmap);
                    C1EWE.LIZIZ(4, "AnnieLynxViewClient", StringBuilderCache.release(sb));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
                cachedIconBitmap = null;
                InterfaceC19606011gV interfaceC19606011gV3 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                if (interfaceC19606011gV3 != null) {
                    if (cachedIconBitmap == null) {
                        second = null;
                    } else {
                        second = cachedIconBitmap.getSecond();
                    }
                    interfaceC19606011gV3.setImageLoadReason(-1, null, null, second, first, second2, third);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadImage end : roomID =");
                sb2.append(str);
                sb2.append(", ");
                sb2.append(second2);
                sb2.append("  ,result=");
                sb2.append(cachedIconBitmap);
                C1EWE.LIZIZ(4, "AnnieLynxViewClient", StringBuilderCache.release(sb2));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.ly.gam112", "gcaim", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
