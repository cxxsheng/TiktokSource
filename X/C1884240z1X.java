package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.memory.PooledByteBufferInputStream;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z1X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884240z1X {
    public static final boolean LIZ;
    public static final Integer LIZIZ;

    static {
        boolean z;
        if (Build.VERSION.SDK_INT > 26) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        LIZIZ = C407050Fqu.LIZ.getValue();
    }

    public static String LIZLLL(GameImageBundler imageBundler) {
        String originImageUrl;
        Intrinsics.checkNotNullParameter(imageBundler, "imageBundler");
        Integer num = LIZIZ;
        if (num == null || num.intValue() == 0) {
            originImageUrl = imageBundler.getOriginImageUrl();
        } else if (num.intValue() == 1) {
            originImageUrl = imageBundler.getThumbImageUrl();
        } else if (num.intValue() == 2) {
            originImageUrl = imageBundler.getThumbHeifImageUrl();
        } else {
            originImageUrl = imageBundler.getOriginImageUrl();
        }
        if (originImageUrl.length() == 0) {
            return imageBundler.getOriginImageUrl();
        }
        return originImageUrl;
    }

    public static C1884260z1Z LIZJ(String str, Map map) {
        return new C1884260z1Z(null, str, map);
    }

    public static void LIZIZ(String url, Priority priority, final Function2 onResult) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        final ImageRequest imageRequestLIZ = C677500Qb3.LIZ(url, null, priority, null, 26);
        ImagePipelineFactory.getInstance().getImagePipeline().fetchEncodedImage(imageRequestLIZ, null).subscribe(new BaseDataSubscriber<CloseableReference<PooledByteBuffer>>(onResult, imageRequestLIZ) { // from class: X.0L6W
            public final /* synthetic */ Function2<Bitmap, Rect, Unit> LIZ;

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                this.LIZ.invoke(null, null);
                if (dataSource != null) {
                    dataSource.close();
                }
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                PooledByteBuffer pooledByteBuffer;
                try {
                    if (dataSource == null) {
                        return;
                    }
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.com.ima8.GamePromoteImageLoader$getEncodedImage$1", "oneresimp", "java/lang/Exception", ProfileManager.VERSION);
                        if (dataSource == null) {
                            return;
                        }
                    }
                    if (!dataSource.isFinished()) {
                        dataSource.close();
                        return;
                    }
                    CloseableReference<PooledByteBuffer> result = dataSource.getResult();
                    if (result != null && (pooledByteBuffer = result.get()) != null) {
                        PooledByteBufferInputStream pooledByteBufferInputStream = new PooledByteBufferInputStream(pooledByteBuffer);
                        Rect rect = new Rect();
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inDensity = 640;
                        options.inTargetDensity = C826900WPd.LJ().densityDpi;
                        this.LIZ.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(pooledByteBufferInputStream, rect, options), rect);
                        dataSource.close();
                        return;
                    }
                    dataSource.close();
                } catch (Throwable th) {
                    if (dataSource != null) {
                        dataSource.close();
                    }
                    throw th;
                }
            }
        }, UiThreadImmediateExecutorService.getInstance());
    }

    public static void LIZ(SimpleDraweeView view, GameImageBundler imageBundler, Priority priority, C1884260z1Z c1884260z1Z) {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(imageBundler, "imageBundler");
        Intrinsics.checkNotNullParameter(priority, "priority");
        if (view.getContext() != null) {
            String strLIZLLL = LIZLLL(imageBundler);
            if (strLIZLLL.length() != 0) {
                ImageRequest imageRequest = C677500Qb3.LIZ(strLIZLLL, null, priority, config, 8);
                C1884250z1Y c1884250z1Y = new C1884250z1Y(view, c1884260z1Z, strLIZLLL, Fresco.getImagePipeline().isInBitmapMemoryCache(imageRequest));
                Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
                if (view.getContext() != null && !TextUtils.isEmpty(strLIZLLL)) {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequest);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setTapToRetryEnabled(true);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(c1884250z1Y);
                    AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                    Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                    view.setController(abstractDraweeControllerBuild);
                }
            }
        }
    }

    public static void LJ(String str, boolean z, long j, boolean z2, String str2, ImageInfo imageInfo, int i) {
        String str3;
        String str4;
        String str5 = "";
        if ((i & 16) != 0) {
            str2 = "";
        }
        if ((i & 32) != 0) {
            imageInfo = null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("image_url", str);
            linkedHashMap.put("duration", String.valueOf(j));
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            linkedHashMap.put("success", str3);
            if (!z2) {
                str4 = "download";
            } else {
                str4 = "cache";
            }
            linkedHashMap.put("result_from", str4);
            if (!z) {
                if (str2 != null) {
                    str5 = str2;
                }
                linkedHashMap.put("fail_reason", str5);
            }
            if (imageInfo != null) {
                linkedHashMap.put("image_width", String.valueOf(imageInfo.getWidth()));
                linkedHashMap.put("image_height", String.valueOf(imageInfo.getHeight()));
            }
            linkedHashMap.put("image_optimize_type", String.valueOf(LIZIZ));
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJJIFFI(null, "dygame_tech_cloud_image_load", linkedHashMap);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.ima8.gam30", "rcomlo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJFF(String str, boolean z, long j, boolean z2, Map map, String str2, String str3) {
        String str4;
        String str5;
        if (str != null && str.length() != 0) {
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                linkedHashMap.put("duration", String.valueOf(j));
                if (z) {
                    str4 = ProfileManager.VERSION;
                } else {
                    str4 = "0";
                }
                linkedHashMap.put("success", str4);
                if (!z2) {
                    str5 = "download";
                } else {
                    str5 = "cache";
                }
                linkedHashMap.put("result_from", str5);
                if (!z) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    linkedHashMap.put("fail_reason", str2);
                }
                linkedHashMap.put("image_optimize_type", String.valueOf(LIZIZ));
                linkedHashMap.put("url", str3);
                linkedHashMap.put("start_time", String.valueOf(System.currentTimeMillis() - j));
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GamecpTracker.LJJIFFI(null, str, linkedHashMap);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.com.ima8.gam30", "rimlo", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
