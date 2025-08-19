package com.byted.mgl.merge.ext.engine.krypton.loader;

import X.C485420Iu1;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.LinkChain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.lynx.canvas.KryptonLoaderService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import com.tt.miniapp.jsbridge.JscLoader;
import java.io.File;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS194S1200000_47;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS983S0100000_47;
import kotlin.jvm.internal.ALambdaS987S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes48.dex */
public final class LynxKryptonUnityGameLoaderService extends KryptonLoaderService {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final Lazy loader$delegate;
    public final boolean useStreamLoad;

    public static final class Companion {
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    private final JscLoader getLoader() {
        return (JscLoader) this.loader$delegate.getValue();
    }

    public LynxKryptonUnityGameLoaderService(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        appContext.getApplicationContext();
        this.useStreamLoad = C485420Iu1.LIZ(false, GameSettings.MG_ENGINE_CONFIG, GameSettings.MgEngineConfig.KRYPTON_USE_STREAM_LOAD);
        this.loader$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 2));
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public String redirectUrl(String str) {
        Uri uriLoadMedia;
        if (str == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_redirectUrl: url empty");
            return "";
        }
        BdpLogger.i("KryptonLoaderServiceImpl", "loader_redirectUrl: ", str);
        JscLoader loader = getLoader();
        if (loader == null || (uriLoadMedia = loader.loadMedia(str)) == null) {
            return "";
        }
        String string = uriLoadMedia.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        return string;
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public void loadUrlWithStreamDelegate(String str, final KryptonLoaderService.StreamDelegate streamDelegate) {
        if (streamDelegate == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithStreamDelegate delegate null");
            return;
        }
        if (str == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithStreamDelegate url empty");
            streamDelegate.onError("url empty");
            return;
        }
        if (!this.useStreamLoad || (!StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null))) {
            loadUrlWithDataResolver(str, new KryptonLoaderService.DataResolver() { // from class: com.byted.mgl.merge.ext.engine.krypton.loader.LynxKryptonUnityGameLoaderService.loadUrlWithStreamDelegate.1
                @Override // com.lynx.canvas.KryptonLoaderService.DataResolver
                public void reject(String str2) {
                    streamDelegate.onError(str2);
                }

                @Override // com.lynx.canvas.KryptonLoaderService.DataResolver
                public void resolve(byte[] bArr, int i, int i2) {
                    if (bArr != null) {
                        streamDelegate.onStart(bArr.length);
                        streamDelegate.onData(bArr, 0, bArr.length);
                        streamDelegate.onEnd();
                        return;
                    }
                    streamDelegate.onError("bytes empty");
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loader_loadUrlWithStreamDelegate, url=");
        sb.append(str);
        BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        Chain<N> map = chainCreate.map(new ALambdaS194S1200000_47(this, str, streamDelegate, 1));
        final ALambdaS983S0100000_47 aLambdaS983S0100000_47 = new ALambdaS983S0100000_47(streamDelegate, 1);
        map.catchJava(Exception.class, new ICnCall() { // from class: com.byted.mgl.merge.ext.engine.krypton.loader.LynxKryptonUnityGameLoaderService$loadUrlWithStreamDelegate$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Exception param, Flow flow) {
                Function2 function2 = aLambdaS983S0100000_47;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public void loadUrlWithDataResolver(String str, KryptonLoaderService.DataResolver dataResolver) throws IOException {
        Chain<JsLoaderBase.AsyncLoadData> chainAsyncLoadUrl;
        LinkChain map;
        if (dataResolver == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithDataResolver resolver null");
            return;
        }
        if (str == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithDataResolver url empty");
            dataResolver.reject("url empty");
            return;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) {
            try {
                BdpLogger.w("KryptonLoaderServiceImpl", "sc load pkg data");
                PathService pathService = (PathService) this.appContext.getService(PathService.class);
                File file = new File(pathService.toRealPath(str));
                if (file.exists() && file.isFile() && pathService.isReadable(file)) {
                    byte[] bytes = FilesKt__FileReadWriteKt.readBytes(file);
                    dataResolver.resolve(bytes, 0, bytes.length);
                    return;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("File not exist: ");
                    sb.append(str);
                    throw new IOException(StringBuilderCache.release(sb));
                }
            } catch (Exception e) {
                e.printStackTrace();
                BdpLogger.e("KryptonLoaderServiceImpl", Log.getStackTraceString(e));
                dataResolver.reject(e.toString());
                return;
            }
        }
        JscLoader loader = getLoader();
        if (loader != null && (chainAsyncLoadUrl = loader.asyncLoadUrl(str)) != null && (map = chainAsyncLoadUrl.map(new ALambdaS987S0100000_51(dataResolver, 0))) != null) {
            map.start();
        }
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public void loadUrlWithImageResolver(String str, final KryptonLoaderService.ImageResolver imageResolver) {
        Uri uriLoadMedia;
        if (imageResolver == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithImageResolver resolver null");
            return;
        }
        if (str == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithImageResolver url empty");
            imageResolver.reject("url empty");
            return;
        }
        JscLoader loader = getLoader();
        if (loader == null || (uriLoadMedia = loader.loadMedia(str)) == null) {
            uriLoadMedia = Uri.parse(str);
        }
        BdpLogger.i("KryptonLoaderServiceImpl", "loader_loadUrlWithImageResolver with url ", str);
        ImagePipeline imagePipeline = Fresco.getImagePipeline();
        Intrinsics.checkNotNullExpressionValue(imagePipeline, "getImagePipeline()");
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uriLoadMedia);
        imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, Float.MAX_VALUE));
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
        imageDecodeOptionsBuilderNewBuilder.setBitmapConfig(Bitmap.Config.ARGB_8888);
        imageDecodeOptionsBuilderNewBuilder.setForceStaticImage(true);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilderNewBuilder.build());
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        Intrinsics.checkNotNullExpressionValue(imageRequestBuild, "newBuilderWithSource(\n  …\n                .build()");
        DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = imagePipeline.fetchDecodedImage(imageRequestBuild, null);
        Intrinsics.checkNotNullExpressionValue(dataSourceFetchDecodedImage, "imagePipeline.fetchDecod…Image(imageRequest, null)");
        dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: com.byted.mgl.merge.ext.engine.krypton.loader.LynxKryptonUnityGameLoaderService$loadUrlWithImageResolver$subscriber$1
            @Override // com.facebook.datasource.BaseDataSubscriber
            public void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                Throwable failureCause = dataSource.getFailureCause();
                if (failureCause != null) {
                    BdpLogger.w("KryptonLoaderServiceImpl", "load image failed ", failureCause.getMessage());
                    imageResolver.reject(failureCause.getMessage());
                } else {
                    BdpLogger.w("KryptonLoaderServiceImpl", "load image failed");
                    imageResolver.reject("");
                }
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public void onNewResultImpl(Bitmap bitmap) {
                if (bitmap != null) {
                    BdpLogger.i("KryptonLoaderServiceImpl", "load image success");
                    int width = bitmap.getWidth() * 4 * bitmap.getHeight();
                    if (width != bitmap.getByteCount()) {
                        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                        if (bitmapCopy != null && width == bitmapCopy.getByteCount()) {
                            imageResolver.resolve(bitmapCopy);
                            return;
                        } else {
                            imageResolver.reject("Decode type of bitmap may not correct !!!");
                            return;
                        }
                    }
                    imageResolver.resolve(bitmap);
                    return;
                }
                BdpLogger.i("KryptonLoaderServiceImpl", "load image with empty bitmap");
                imageResolver.reject("Empty bitmap !!!");
            }
        }, CallerThreadExecutor.getInstance());
    }
}
