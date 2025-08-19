package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ppB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530620ppB implements Function1<Response, Unit> {
    public Response a;
    public final List<Function1<Response, Unit>> b = new ArrayList();
    public volatile SoftReference<DataSource<CloseableReference<CloseableImage>>> c;
    public final String d;
    public final Scene e;
    public final Function0<Unit> f;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Response response) {
        Object objCreateFailure;
        Response response2 = response;
        LogUtils logUtils = LogUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload result:");
        sb.append(response2.isSucceed());
        logUtils.e("PreLoader", StringBuilderCache.release(sb), null);
        response2.LJIILIIL(null);
        if (this.e == Scene.LYNX_IMAGE) {
            try {
                LIZ(response2, new ALambdaS556S0200000_31(this, response2, 17));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.pre1.CallbackDelegate", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                LogUtils logUtils2 = LogUtils.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("image preload failed by ");
                sb2.append(thM1869exceptionOrNullimpl);
                String strRelease = StringBuilderCache.release(sb2);
                logUtils2.getClass();
                LogUtils.LJFF("PreLoader", strRelease, false, null, "", null);
            }
        }
        this.f.invoke();
        synchronized (this) {
            this.a = response2;
            if (!((ArrayList) this.b).isEmpty()) {
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(response2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final void LIZ(final Response response, final Function0<Unit> function0) {
        final Uri uriBuild;
        String filePath;
        if (response.isSucceed() && (filePath = response.getFilePath()) != null && LoaderUtils.INSTANCE.isNotNullOrEmpty(filePath)) {
            uriBuild = new Uri.Builder().scheme("file").authority("").path(response.getFilePath()).build();
        } else {
            uriBuild = Uri.parse(response.LJIILLIIL.getOriginUrl());
        }
        DataSource<CloseableReference<CloseableImage>> dataSource = Fresco.getImagePipeline().getDataSourceSupplier(ImageRequestBuilder.newBuilderWithSource(uriBuild).build(), null, ImageRequest.RequestLevel.FULL_FETCH).get();
        this.c = new SoftReference<>(dataSource);
        dataSource.subscribe(new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0ppK
            @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
            public final void onCancellation(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                LogUtils logUtils = LogUtils.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preload image canceled, src = ");
                sb.append(this.LIZ.d);
                sb.append(", redirectTo: ");
                sb.append(uriBuild);
                logUtils.e("PreLoader", StringBuilderCache.release(sb), null);
                function0.invoke();
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                LogUtils logUtils = LogUtils.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preload image failed, src = ");
                sb.append(this.LIZ.d);
                sb.append(", redirectTo: ");
                sb.append(uriBuild);
                logUtils.e("PreLoader", StringBuilderCache.release(sb), null);
                function0.invoke();
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                if (dataSource2 != null) {
                    boolean z = true;
                    if (dataSource2.isFinished()) {
                        LogUtils logUtils = LogUtils.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("preDecode bitmap succeed, src = ");
                        sb.append(response.LJIILLIIL.getOriginUrl());
                        sb.append(", redirectTo: ");
                        sb.append(uriBuild);
                        String strRelease = StringBuilderCache.release(sb);
                        logUtils.getClass();
                        LogUtils.LJFF("PreLoader", strRelease, false, null, "", null);
                        CloseableReference<CloseableImage> result = dataSource2.getResult();
                        if (result != null && (result.get() instanceof CloseableBitmap)) {
                            response.LJIIJ = new SoftReference<>(result);
                            if (!response.isSucceed()) {
                                response.LJIILL(true);
                                Response response2 = response;
                                CloseableImage closeableImage = result.get();
                                Intrinsics.checkExpressionValueIsNotNull(closeableImage, "it.get()");
                                if (!closeableImage.isHitMemoryCache()) {
                                    CloseableImage closeableImage2 = result.get();
                                    Intrinsics.checkExpressionValueIsNotNull(closeableImage2, "it.get()");
                                    if (!closeableImage2.isHitDiskCache()) {
                                        z = false;
                                    }
                                }
                                response2.LJIIJ(z);
                                CloseableImage closeableImage3 = result.get();
                                Intrinsics.checkExpressionValueIsNotNull(closeableImage3, "it.get()");
                                if (closeableImage3.isHitMemoryCache()) {
                                    Response response3 = response;
                                    response3.LJIJI = "FrescoMemoryFetcher";
                                    response3.LJIIL(ResourceFrom.MEMORY);
                                    response.LJIILJJIL(ResourceFrom.CDN);
                                } else {
                                    CloseableImage closeableImage4 = result.get();
                                    Intrinsics.checkExpressionValueIsNotNull(closeableImage4, "it.get()");
                                    if (closeableImage4.isHitDiskCache()) {
                                        Response response4 = response;
                                        response4.LJIJI = "FrescoCDNFetcher";
                                        response4.LJIIL(ResourceFrom.CDN);
                                    }
                                }
                            }
                        }
                    }
                }
                function0.invoke();
            }
        }, new Executor() { // from class: X.0ppC
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                runnable.run();
            }
        });
    }

    public C1530620ppB(String str, Scene scene, Function0<Unit> function0) {
        this.d = str;
        this.e = scene;
        this.f = function0;
    }
}
