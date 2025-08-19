package com.bytedance.android.ec.core.imagex;

import X.AbstractC1884020z1B;
import X.AbstractC541010L3o;
import X.AbstractC541290L4q;
import X.C02YK;
import X.C02YM;
import X.C0H05;
import X.C0H08;
import X.C0OL5;
import X.C0OL8;
import X.C1355120lG7;
import X.C1884720z2J;
import X.C1885120z2x;
import X.C1886280z4p;
import X.C1886290z4q;
import X.C1886380z4z;
import X.C1886430z54;
import X.C1886470z58;
import X.C1886500z5B;
import X.C1886650z5Q;
import X.C336020Czd;
import X.C404260FmP;
import X.C616090NzI;
import X.C616100NzJ;
import X.C648502Ye;
import X.InterfaceC1884030z1C;
import X.InterfaceC1886340z4v;
import X.InterfaceC1886640z5P;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.imagex.common.ProxyRequestListener;
import com.bytedance.android.ec.core.imagex.opt.ECImageMultiSizeReuseOpt;
import com.bytedance.android.ec.core.imagex.tmplConv.TmplConvConfig;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.hybrid.ui.ECImageCustomDiskCacheHelper;
import com.bytedance.android.ec.model.ECImageLoadConfig;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS0S1600000_14;
import kotlin.jvm.internal.ALambdaS2S1510000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class ImageExtensionsKt {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final C1886470z58 LIZIZ;
    public static final List<String> LIZJ;
    public static final Lazy LIZLLL;

    public static final InterfaceC1886340z4v LJIIJ() {
        return (InterfaceC1886340z4v) LIZLLL.getValue();
    }

    public static final Postprocessor LJIIJJI() {
        IECHostFrescoService iECHostFrescoService = ECBaseHostService.INSTANCE.getIECHostFrescoService();
        if (iECHostFrescoService != null) {
            return iECHostFrescoService.getHostSRProcess();
        }
        return null;
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(ImageExtensionsKt.class, "shoppingPerfOptService", "getShoppingPerfOptService()Lcom/bytedance/android/ec/host/api/opt/IShoppingPerfOptService;", 1);
        Reflection.property0(propertyReference0Impl);
        LIZ = new KProperty[]{propertyReference0Impl};
        LIZIZ = new C1886470z58();
        LIZJ = CollectionsKt__CollectionsKt.emptyList();
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(8));
    }

    public static final C1886280z4p LIZIZ(C1886380z4z c1886380z4z) {
        if (c1886380z4z == null) {
            c1886380z4z = new C1886380z4z("", "");
        }
        return new C1886280z4p(c1886380z4z);
    }

    public static final Uri LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        ImageSettings.INSTANCE.getClass();
        if (((Boolean) ImageSettings.LJIJ.getValue()).booleanValue() && Intrinsics.areEqual(uri.getScheme(), "http") && uri.isHierarchical()) {
            Uri uriBuild = uri.buildUpon().scheme("https").build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            return uriBuild;
        }
        return uri;
    }

    public static final Object LJIIIIZZ(View genericDraweeView) {
        Intrinsics.checkNotNullParameter(genericDraweeView, "genericDraweeView");
        Object tag = genericDraweeView.getTag(R.id.gz__res_0x7f0a311b);
        if (tag == null) {
            Context context = genericDraweeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ImageCallerContextRegistry imageCallerContextRegistry = ImageCallerContextRegistry.INSTANCE;
            Map<String, C1886380z4z> map = ImageCallerContextRegistry.LIZIZ;
            ImageCallerContextRegistry.INSTANCE.getClass();
            Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
            if (activityFindActivity != null) {
                context = activityFindActivity;
            }
            return ((ConcurrentHashMap) map).get(String.valueOf(context.hashCode()));
        }
        return tag;
    }

    public static final void LJJIIZ(GenericDraweeView genericDraweeView, C1886380z4z c1886380z4z) {
        Intrinsics.checkNotNullParameter(genericDraweeView, "<this>");
        genericDraweeView.setTag(R.id.gz__res_0x7f0a311b, c1886380z4z);
    }

    public static final ResizeOptions LJII(Integer num, Integer num2) {
        if (num == null || num.intValue() <= 0) {
            num = null;
        }
        if (num2 == null || num2.intValue() <= 0) {
            num2 = null;
        }
        if (num == null || num2 == null) {
            return null;
        }
        return new ResizeOptions(num.intValue(), num2.intValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1886280z4p LJIIIZ(android.view.View r3, X.C1886380z4z r4) {
        /*
            r2 = 0
            if (r4 != 0) goto L16
            if (r3 == 0) goto L11
            java.lang.Object r4 = LJIIIIZZ(r3)
            if (r4 != 0) goto L16
            android.content.Context r0 = r3.getContext()
            if (r0 != 0) goto L12
        L11:
            r0 = r2
        L12:
            X.0z4z r4 = com.bytedance.android.ec.core.imagex.ImageCallerContextRegistry.LIZ(r0)
        L16:
            boolean r0 = r4 instanceof X.C1886380z4z
            if (r0 == 0) goto L34
            X.0z4z r4 = (X.C1886380z4z) r4
            if (r4 == 0) goto L34
            X.0z4p r1 = LIZIZ(r4)
            if (r3 == 0) goto L2b
            android.content.Context r0 = r3.getContext()
            if (r0 == 0) goto L2b
            r2 = r0
        L2b:
            r1.LJIJJLI(r2)
            if (r3 == 0) goto L33
            r1.LJJI(r3)
        L33:
            return r1
        L34:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.imagex.ImageExtensionsKt.LJIIIZ(android.view.View, X.0z4z):X.0z4p");
    }

    public static final void LJIJJLI(SimpleDraweeView simpleDraweeView, Pair pair) {
        C1886280z4p c1886280z4p;
        Intrinsics.checkNotNullParameter(simpleDraweeView, "<this>");
        if (pair != null) {
            ImageRequest[] imageRequestArr = (ImageRequest[]) pair.getSecond();
            C1886380z4z c1886380z4z = (C1886380z4z) pair.getFirst();
            if (imageRequestArr != null && imageRequestArr.length != 0) {
                if ((c1886380z4z instanceof C1886280z4p) && (c1886280z4p = (C1886280z4p) c1886380z4z) != null) {
                    c1886280z4p.LJIL();
                }
                LJIJI(simpleDraweeView, imageRequestArr, null, c1886380z4z);
            }
        }
    }

    public static final ControllerListener LJJIIJZLJL(final ControllerListener controllerListener, final List urlList, final Function2 onRetry) {
        final InterfaceC1884030z1C ecHostDynamicOptConfig;
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) LIZIZ.getValue(null, LIZ[0]);
        if (iShoppingPerfOptService != null && (ecHostDynamicOptConfig = iShoppingPerfOptService.getEcHostDynamicOptConfig()) != null && ecHostDynamicOptConfig.getEnable()) {
            return new AbstractC1884020z1B(controllerListener, urlList, ecHostDynamicOptConfig, onRetry) { // from class: X.0z1A
                public boolean LIZJ;
                public final /* synthetic */ ControllerListener<? super ImageInfo> LIZLLL;
                public final /* synthetic */ List<String> LJ;
                public final /* synthetic */ InterfaceC1884030z1C LJFF;
                public final /* synthetic */ Function2<List<String>, ControllerListener<? super ImageInfo>, Unit> LJI;

                @Override // com.bytedance.android.ec.core.imagex.common.ProxyControllerListener, com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onRelease(String str) {
                    if (!this.LIZJ) {
                        super.onRelease(str);
                    }
                }

                @Override // com.bytedance.android.ec.core.imagex.common.ProxyControllerListener, com.facebook.drawee.controller.BaseControllerListener
                public final void onRelease(String str, ImageRequest imageRequest) {
                    if (!this.LIZJ) {
                        super.onRelease(str);
                    }
                }

                @Override // com.bytedance.android.ec.core.imagex.common.ProxyControllerListener, com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    if (!LIZIZ((String) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJ), th)) {
                        super.onFailure(str, th);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x00ca  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x00f3  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZIZ(final java.lang.String r14, final java.lang.Throwable r15) {
                    /*
                        Method dump skipped, instructions count: 266
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1884010z1A.LIZIZ(java.lang.String, java.lang.Throwable):boolean");
                }

                @Override // com.bytedance.android.ec.core.imagex.common.ProxyControllerListener, com.facebook.drawee.controller.BaseControllerListener
                public final void onFailure(String str, ImageRequest imageRequest, Throwable th) {
                    String string;
                    Uri sourceUri;
                    if (imageRequest == null || (sourceUri = imageRequest.getSourceUri()) == null || (string = sourceUri.toString()) == null) {
                        string = (String) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJ);
                    }
                    if (!LIZIZ(string, th)) {
                        super.onFailure(str, imageRequest, th);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(controllerListener);
                    this.LIZLLL = controllerListener;
                    this.LJ = urlList;
                    this.LJFF = ecHostDynamicOptConfig;
                    this.LJI = onRetry;
                }
            };
        }
        return controllerListener;
    }

    public static final boolean LIZJ(String str, String str2, String str3) {
        Uri uri;
        List<C02YM> listLIZ;
        IECHostFrescoService iECHostFrescoService = ECBaseHostService.INSTANCE.getIECHostFrescoService();
        if (iECHostFrescoService != null && Intrinsics.areEqual(iECHostFrescoService.hostSupport64Cpu(), Boolean.TRUE) && str != null) {
            try {
                if (str.length() != 0 && (uri = Uri.parse(str)) != null && !uri.isOpaque()) {
                    if (Intrinsics.areEqual(uri.getQueryParameter("use_image_sr"), ProfileManager.VERSION)) {
                        return true;
                    }
                    ImageExperiments.LIZ.getClass();
                    Lazy lazy = ImageExperiments.LJIJJLI;
                    List<C02YM> listLIZ2 = ((C02YK) lazy.getValue()).LIZ();
                    if (listLIZ2 != null && !listLIZ2.isEmpty() && str != null && str.length() != 0 && (listLIZ = ((C02YK) lazy.getValue()).LIZ()) != null) {
                        Iterator<C02YM> it = listLIZ.iterator();
                        while (it.hasNext()) {
                            if (it.next().LIZ(str2, str3, str)) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ima2.ImageExtensionsKt", "enableImageSR", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x020f, code lost:
    
        if (r7 <= 0) goto L102;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x020f A[PHI: r7 r8
      0x020f: PHI (r7v3 int) = (r7v2 int), (r7v4 int) binds: [B:95:0x020d, B:99:0x021a] A[DONT_GENERATE, DONT_INLINE]
      0x020f: PHI (r8v3 int) = (r8v2 int), (r8v1 int) binds: [B:95:0x020d, B:99:0x021a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<com.facebook.imagepipeline.request.ImageRequest[], com.facebook.imagepipeline.request.ImageRequest> LJJIJ(X.C1886380z4z r18, com.facebook.imagepipeline.request.ImageRequest[] r19, com.facebook.imagepipeline.request.ImageRequest r20) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.imagex.ImageExtensionsKt.LJJIJ(X.0z4z, com.facebook.imagepipeline.request.ImageRequest[], com.facebook.imagepipeline.request.ImageRequest):kotlin.Pair");
    }

    public static final void LIZLLL(final List<? extends ImageRequest> list, final int i, final C1886380z4z c1886380z4z, final ObservableEmitter<Bitmap> observableEmitter) {
        if (i >= 0 && i < list.size()) {
            final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = ImagePipelineFactory.getInstance().getImagePipeline().fetchDecodedImage(list.get(i), c1886380z4z);
            dataSourceFetchDecodedImage.subscribe(new AbstractC541010L3o(dataSourceFetchDecodedImage, observableEmitter, i, list, c1886380z4z) { // from class: X.0L41
                public final /* synthetic */ ObservableEmitter<Bitmap> LIZIZ;
                public final /* synthetic */ int LIZJ;
                public final /* synthetic */ List<ImageRequest> LIZLLL;
                public final /* synthetic */ C1886380z4z LJ;

                @Override // X.AbstractC541010L3o
                public final void LIZ(Bitmap bitmap) {
                    ObservableEmitter<Bitmap> observableEmitter2 = this.LIZIZ;
                    int i2 = this.LIZJ;
                    List<ImageRequest> list2 = this.LIZLLL;
                    C1886380z4z c1886380z4z2 = this.LJ;
                    try {
                        if (observableEmitter2.isDisposed()) {
                            return;
                        }
                        if (bitmap == null) {
                            if (i2 < list2.size() - 1) {
                                ImageExtensionsKt.LIZLLL(list2, i2 + 1, c1886380z4z2, observableEmitter2);
                            } else {
                                observableEmitter2.onError(new Throwable());
                            }
                        } else {
                            observableEmitter2.onNext(bitmap);
                            observableEmitter2.onComplete();
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.ImageExtensionsKt$fetchDecodedImageRecursive$1$1", "ores", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    new BaseBitmapDataSubscriber(dataSourceFetchDecodedImage) { // from class: X.0L3o
                        public final DataSource<CloseableReference<CloseableImage>> LIZ;

                        public abstract void LIZ(Bitmap bitmap);

                        {
                            Intrinsics.checkNotNullParameter(dataSourceFetchDecodedImage, "dataSource");
                            this.LIZ = dataSourceFetchDecodedImage;
                        }

                        @Override // com.facebook.datasource.BaseDataSubscriber
                        public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                            try {
                                Boolean boolValueOf = null;
                                LIZ(null);
                                if (dataSource != null) {
                                    boolValueOf = Boolean.valueOf(dataSource.close());
                                }
                                Result.m1866constructorimpl(boolValueOf);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.sim25", "ofai1imp", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }

                        @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                        public final void onNewResultImpl(Bitmap bitmap) {
                            Object objValueOf;
                            try {
                                if (!this.LIZ.isFinished() || bitmap == null) {
                                    LIZ(null);
                                    objValueOf = Unit.INSTANCE;
                                } else {
                                    LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap));
                                    objValueOf = Boolean.valueOf(this.LIZ.close());
                                }
                                Result.m1866constructorimpl(objValueOf);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.sim25", "oneresimp", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    };
                    this.LIZIZ = observableEmitter;
                    this.LIZJ = i;
                    this.LIZLLL = list;
                    this.LJ = c1886380z4z;
                    Intrinsics.checkNotNull(dataSourceFetchDecodedImage);
                }
            }, CallerThreadExecutor.getInstance());
        }
    }

    public static final void LJ(final List<? extends ImageRequest> list, final int i, final C1886380z4z c1886380z4z, final ObservableEmitter<File> observableEmitter) {
        if (i >= 0 && i < list.size()) {
            final ImageRequest imageRequest = list.get(i);
            ImagePipelineFactory.getInstance().getImagePipeline().prefetchToDiskCache(imageRequest, c1886380z4z).subscribe(new AbstractC541290L4q(imageRequest, c1886380z4z, observableEmitter, i, list) { // from class: X.0L4s
                public final /* synthetic */ C1886380z4z LIZJ;
                public final /* synthetic */ ObservableEmitter<File> LIZLLL;
                public final /* synthetic */ int LJ;
                public final /* synthetic */ List<ImageRequest> LJFF;

                @Override // X.AbstractC541290L4q
                public final void LIZ(File file) {
                    if (this.LIZLLL.isDisposed()) {
                        return;
                    }
                    if (file != null) {
                        this.LIZLLL.onNext(file);
                        this.LIZLLL.onComplete();
                    } else if (this.LJ < this.LJFF.size() - 1) {
                        ImageExtensionsKt.LJ(this.LJFF, this.LJ + 1, this.LIZJ, this.LIZLLL);
                    } else {
                        this.LIZLLL.onError(new Throwable());
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.LIZJ = c1886380z4z;
                    this.LIZLLL = observableEmitter;
                    this.LJ = i;
                    this.LJFF = list;
                }
            }, CallerThreadExecutor.getInstance());
        }
    }

    public static final void LJIJI(GenericDraweeView genericDraweeView, ImageRequest[] imageRequests, ImageRequest imageRequest, C1886380z4z c1886380z4z) {
        C1886280z4p c1886280z4p;
        Intrinsics.checkNotNullParameter(genericDraweeView, "<this>");
        Intrinsics.checkNotNullParameter(imageRequests, "imageRequests");
        if ((c1886380z4z instanceof C1886280z4p) && (c1886280z4p = (C1886280z4p) c1886380z4z) != null) {
            c1886280z4p.LJIL();
        }
        LJIJJ(genericDraweeView, imageRequests, imageRequest, c1886380z4z, null, true, null);
    }

    public static ImageRequest LJJIIZI(String str, C1886380z4z c1886380z4z, Boolean bool, int i) {
        boolean z;
        C1886380z4z c1886380z4zLJIIIZ;
        String str2;
        String str3 = str;
        if ((i & 1) != 0) {
            c1886380z4z = null;
        }
        if ((i & 256) != 0) {
            bool = null;
        }
        if ((i & 512) != 0) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(str3, "<this>");
        if ((!(c1886380z4z instanceof C1886280z4p) || (c1886380z4zLJIIIZ = c1886380z4z) == null) && (c1886380z4zLJIIIZ = LJIIIZ(null, c1886380z4z)) == null) {
            c1886380z4zLJIIIZ = c1886380z4z;
        }
        if (z && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) C1886290z4q.LIZ(LJIIJ(), CollectionsKt__CollectionsJVMKt.listOf(str3), null, c1886380z4zLJIIIZ, null))) != null) {
            str3 = str2;
        }
        return LJIIL(str3, c1886380z4zLJIIIZ, null, null, null, null, null, null, null, bool);
    }

    public static final Pair<C1886380z4z, ImageRequest[]> LJJIII(List<String> list, C1886380z4z c1886380z4z, Integer num, Integer num2, boolean z) {
        boolean z2;
        C1886380z4z c1886380z4z2;
        ImageRequest imageRequest;
        if (list != null && !list.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return null;
        }
        ResizeOptions resizeOptionsLJII = LJII(num, num2);
        C1886280z4p c1886280z4pLJIIIZ = LJIIIZ(null, c1886380z4z);
        if (c1886280z4pLJIIIZ != null) {
            c1886280z4pLJIIIZ.LJJ(resizeOptionsLJII);
            c1886380z4z2 = c1886280z4pLJIIIZ;
        } else {
            c1886380z4z2 = c1886380z4z;
        }
        ImageRequest[] imageRequestArrLJIILJJIL = LJIILJJIL(C1886290z4q.LIZ(LJIIJ(), list, resizeOptionsLJII, c1886380z4z, null), c1886380z4z2, resizeOptionsLJII, null, null, null, null, null);
        if (z && imageRequestArrLJIILJJIL != null && (imageRequest = (ImageRequest) ArraysKt___ArraysKt.firstOrNull(imageRequestArrLJIILJJIL)) != null) {
            Fresco.getImagePipeline().prefetchToBitmapCache(imageRequest, c1886380z4z2);
        }
        return new Pair<>(c1886380z4z2, imageRequestArrLJIILJJIL);
    }

    public static C0OL8 LJI(List list, C1886380z4z c1886380z4z, Integer num, Integer num2, Postprocessor postprocessor, Function1 function1) {
        C1886380z4z c1886380z4z2 = c1886380z4z;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ResizeOptions resizeOptionsLJII = LJII(num, num2);
        C1886280z4p c1886280z4pLJIIIZ = LJIIIZ(null, c1886380z4z2);
        if (c1886280z4pLJIIIZ != null) {
            c1886280z4pLJIIIZ.LJIL();
            c1886280z4pLJIIIZ.LJJ(resizeOptionsLJII);
            c1886380z4z2 = c1886280z4pLJIIIZ;
        }
        C0OL8 c0ol8 = new C0OL8();
        C1886290z4q.LIZIZ(LJIIJ(), list, resizeOptionsLJII, c1886380z4z2, new ALambdaS0S1600000_14(c1886380z4z2, (C1886380z4z) resizeOptionsLJII, (ResizeOptions) postprocessor, (Postprocessor) null, (Priority) null, (String) function1, (Function1<? super Bitmap, Unit>) c0ol8, (C0OL8) 0));
        return c0ol8;
    }

    public static C0OL8 LJFF(String str, C1886380z4z c1886380z4z, Integer num, Integer num2, Postprocessor postprocessor, Function1 function1, int i) {
        C1886380z4z c1886380z4z2;
        Function1 function12 = function1;
        Postprocessor postprocessor2 = postprocessor;
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            postprocessor2 = null;
        }
        if ((i & 16) != 0) {
            function12 = null;
        }
        Intrinsics.checkNotNullParameter(str, "<this>");
        ResizeOptions resizeOptionsLJII = LJII(num, num2);
        C1886280z4p c1886280z4pLJIIIZ = LJIIIZ(null, c1886380z4z);
        if (c1886280z4pLJIIIZ != null) {
            c1886280z4pLJIIIZ.LJIL();
            c1886280z4pLJIIIZ.LJJ(resizeOptionsLJII);
            c1886380z4z2 = c1886280z4pLJIIIZ;
        } else {
            c1886380z4z2 = c1886380z4z;
        }
        C0OL8 c0ol8 = new C0OL8();
        C1886290z4q.LIZJ(LJIIJ(), str, resizeOptionsLJII, c1886380z4z2, new ALambdaS0S1600000_14(c1886380z4z2, (C1886380z4z) resizeOptionsLJII, (ResizeOptions) postprocessor2, (Postprocessor) null, (Priority) null, (String) function12, (Function1<? super Bitmap, Unit>) c0ol8, (C0OL8) 1));
        return c0ol8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LJIJJ(GenericDraweeView genericDraweeView, ImageRequest[] imageRequests, ImageRequest imageRequest, C1886380z4z c1886380z4z, ControllerListener<? super ImageInfo> controllerListener, boolean z, Function1<? super DraweeController, Unit> function1) {
        RequestListener requestListener;
        boolean z2;
        Object objLJIIIIZZ;
        String string;
        List<String> listLIZ;
        Set<C1355120lG7> set;
        Integer numValueOf;
        Integer numValueOf2;
        C1886280z4p c1886280z4p;
        AbstractC1884020z1B abstractC1884020z1B;
        C1886280z4p c1886280z4p2;
        ProxyRequestListener proxyRequestListener;
        Map<String, Object> map;
        ImageRequest imageRequest2 = imageRequest;
        Intrinsics.checkNotNullParameter(genericDraweeView, "<this>");
        Intrinsics.checkNotNullParameter(imageRequests, "imageRequests");
        if (imageRequests.length == 0 && imageRequest2 == null) {
            return;
        }
        Object tag = genericDraweeView.getTag(R.id.mxs);
        Boolean tagValue = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(tag, tagValue);
        if (zAreEqual && genericDraweeView.getTag(R.id.mup) != null) {
            imageRequest2 = (ImageRequest) genericDraweeView.getTag(R.id.mup);
        }
        if (imageRequests.length != 0) {
            genericDraweeView.setTag(R.id.mup, imageRequests[0]);
        }
        Pair<ImageRequest[], ImageRequest> pairLJJIJ = LJJIJ(c1886380z4z, imageRequests, imageRequest2);
        ImageRequest[] first = pairLJJIJ.getFirst();
        ImageRequest second = pairLJJIJ.getSecond();
        Intrinsics.checkNotNullParameter(tagValue, "tagValue");
        if (second != null) {
            requestListener = second.getRequestListener();
        } else {
            requestListener = null;
        }
        if ((requestListener instanceof ProxyRequestListener) && (proxyRequestListener = (ProxyRequestListener) requestListener) != null && (map = proxyRequestListener.LIZIZ) != null) {
            map.put("tag#low_res_image_request", tagValue);
        }
        if (zAreEqual && second != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (c1886380z4z == null) {
            objLJIIIIZZ = LJIIIIZZ(genericDraweeView);
            if (objLJIIIIZZ == null) {
                objLJIIIIZZ = ImageCallerContextRegistry.LIZ(genericDraweeView.getContext());
            }
        } else {
            objLJIIIIZZ = c1886380z4z;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(genericDraweeView.getController());
        if (first.length == 1) {
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(first[0]);
        } else if (first.length != 0) {
            Intrinsics.checkNotNull(pipelineDraweeControllerBuilderNewDraweeControllerBuilder);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setKeepFirstAvailableRequest(true);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(first);
        }
        if (second != null) {
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setLowResImageRequest(second);
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setRetainImageOnFailure(z2);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext(objLJIIIIZZ);
        if (controllerListener != null) {
            if ((controllerListener instanceof AbstractC1884020z1B) && (abstractC1884020z1B = (AbstractC1884020z1B) controllerListener) != null && (objLJIIIIZZ instanceof C1886280z4p) && (c1886280z4p2 = (C1886280z4p) objLJIIIIZZ) != null) {
                abstractC1884020z1B.LIZIZ = c1886280z4p2;
            }
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(controllerListener);
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(z);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        if ((objLJIIIIZZ instanceof C1886280z4p) && (c1886280z4p = (C1886280z4p) objLJIIIIZZ) != null) {
            c1886280z4p.LJIIIIZZ();
        }
        if (function1 != null) {
            function1.invoke(abstractDraweeControllerBuild);
        }
        genericDraweeView.setController(abstractDraweeControllerBuild);
        if (ECAppInfoService.INSTANCE.isLegou() && imageRequests.length != 0) {
            C0OL5 c0ol5 = C0OL5.LIZ;
            ImageRequest imageRequest3 = imageRequests[0];
            c0ol5.getClass();
            String str = "";
            if (imageRequest3 != null && c1886380z4z != null && ((Boolean) ImageExperimentsKt.LIZ.getValue()).booleanValue()) {
                Uri sourceUri = imageRequest3.getSourceUri();
                if (sourceUri == null || (string = sourceUri.toString()) == null) {
                    string = "";
                }
                if (C0OL5.LIZIZ != null && string.length() > 0 && Intrinsics.areEqual("ec_na_mall", c1886380z4z.LIZ) && (listLIZ = ((C648502Ye) ImageExperimentsKt.LIZIZ.getValue()).LIZ()) != null && listLIZ.contains(c1886380z4z.LIZIZ) && (set = C0OL5.LIZIZ) != null) {
                    String str2 = c1886380z4z.LIZ;
                    String str3 = c1886380z4z.LIZIZ;
                    ResizeOptions resizeOptions = imageRequest3.getResizeOptions();
                    if (resizeOptions != null) {
                        numValueOf = Integer.valueOf(resizeOptions.width);
                    } else {
                        numValueOf = null;
                    }
                    ResizeOptions resizeOptions2 = imageRequest3.getResizeOptions();
                    if (resizeOptions2 != null) {
                        numValueOf2 = Integer.valueOf(resizeOptions2.height);
                    } else {
                        numValueOf2 = null;
                    }
                    set.add(new C1355120lG7(string, str2, str3, numValueOf, numValueOf2));
                }
            }
            ImageRequest imageRequest4 = imageRequests[0];
            if (C616090NzI.LJIIJ) {
                AtomicBoolean atomicBoolean = C616090NzI.LIZ;
                if (!atomicBoolean.get()) {
                    ReentrantReadWriteLock reentrantReadWriteLock = C616090NzI.LJI;
                    reentrantReadWriteLock.readLock().lock();
                    try {
                        if (!atomicBoolean.get() && imageRequest4 != null) {
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            T t2 = str;
                            if (c1886380z4z != null) {
                                String str4 = c1886380z4z.LIZIZ;
                                t2 = str;
                                if (str4 != null) {
                                    t2 = str4;
                                }
                            }
                            objectRef.element = t2;
                            if (!C616090NzI.LJIIIZ.contains(t2)) {
                                C616090NzI.LJII.add(objectRef.element);
                                objectRef.element = "ec_na_mall_other";
                            }
                            String strValueOf = String.valueOf(objectRef.element);
                            String string2 = imageRequest4.getSourceUri().toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            C616100NzJ c616100NzJ = new C616100NzJ();
                            ConcurrentHashMap<String, C616100NzJ> concurrentHashMap = C616090NzI.LJ.get(strValueOf);
                            if (concurrentHashMap != null) {
                                concurrentHashMap.putIfAbsent(string2, c616100NzJ);
                            }
                        }
                        reentrantReadWriteLock.readLock().unlock();
                    } catch (Throwable th) {
                        C616090NzI.LJI.readLock().unlock();
                        throw th;
                    }
                }
            }
        }
    }

    public static final ImageRequest[] LJIILJJIL(List<String> list, C1886380z4z c1886380z4z, ResizeOptions resizeOptions, Bitmap.Config config, Postprocessor postprocessor, Priority priority, String str, List<ImageRequestBuilder> list2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        long jNanoTime = System.nanoTime();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ImageRequest imageRequestLJIIL = LJIIL((String) it.next(), c1886380z4z, resizeOptions, config, postprocessor, priority, str, null, list2, null);
            if (imageRequestLJIIL != null) {
                arrayList.add(imageRequestLJIIL);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        ImageRequest[] imageRequestArr = (ImageRequest[]) arrayList.toArray(new ImageRequest[0]);
        if (c1886380z4z != null) {
            c1886380z4z.LJ("ec_local_duration_request", Float.valueOf(C336020Czd.LIZ(jNanoTime)));
        }
        return imageRequestArr;
    }

    public static final void LJJIFFI(final Integer num, final Integer num2, final C1886380z4z c1886380z4z, final String str, final Postprocessor postprocessor, final Priority priority, final String str2, final RequestListener requestListener, final boolean z) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        C0H08 c0h08 = C0H05.LIZ;
        ImageExperiments.LIZ.getClass();
        if (!((Boolean) ImageExperiments.LJIIL.getValue()).booleanValue()) {
            c0h08 = C0H05.LIZLLL;
        }
        c0h08.LIZ(new Function0<Unit>() { // from class: com.bytedance.android.ec.core.imagex.ImageExtensionsKt$prefetchImageToCache$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v1, types: [X.0z4z] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C1886280z4p c1886280z4p;
                C1886280z4p c1886280z4p2;
                ResizeOptions resizeOptionsLJII = ImageExtensionsKt.LJII(num, num2);
                C1886280z4p c1886280z4pLJIIIZ = ImageExtensionsKt.LJIIIZ(null, c1886380z4z);
                if (c1886280z4pLJIIIZ != null) {
                    c1886280z4pLJIIIZ.LJIL();
                    c1886280z4pLJIIIZ.LJJ(resizeOptionsLJII);
                    c1886280z4p = c1886280z4pLJIIIZ;
                } else {
                    c1886280z4p = c1886380z4z;
                }
                if ((c1886280z4p instanceof C1886280z4p) && (c1886280z4p2 = c1886280z4p) != null) {
                    c1886280z4p2.LJIIIZ = true;
                }
                C1886290z4q.LIZJ(ImageExtensionsKt.LJIIJ(), str, resizeOptionsLJII, c1886280z4p, new ALambdaS2S1510000_14(c1886280z4p, resizeOptionsLJII, postprocessor, priority, str2, requestListener, z, 0));
                return Unit.INSTANCE;
            }
        }, true, true);
    }

    public static final ImageRequest LJIIL(String str, final C1886380z4z c1886380z4z, ResizeOptions resizeOptions, Bitmap.Config config, Postprocessor postprocessor, Priority priority, String str2, RequestListener requestListener, List<ImageRequestBuilder> list, Boolean bool) {
        final InterfaceC1886640z5P interfaceC1886640z5PLIZJ;
        C404260FmP c404260FmP;
        int iLIZIZ;
        int iLIZJ;
        C1886280z4p c1886280z4p;
        String str3;
        String str4;
        C1886280z4p c1886280z4p2;
        String str5;
        Priority requestPriority = priority;
        String strLIZ = str2;
        Intrinsics.checkNotNullParameter(str, "<this>");
        String str6 = null;
        if (StringsKt__StringsKt.isBlank(str)) {
            return null;
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Uri uriLIZ = LIZ(uri);
        if (c1886380z4z != null) {
            interfaceC1886640z5PLIZJ = C1884720z2J.LIZJ(c1886380z4z);
        } else {
            interfaceC1886640z5PLIZJ = null;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uriLIZ);
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            Intrinsics.checkNotNull(imageRequestBuilderNewBuilderWithSource);
            Intrinsics.checkNotNullParameter(imageRequestBuilderNewBuilderWithSource, "<this>");
            imageRequestBuilderNewBuilderWithSource.setFallBackToMainMemory(zBooleanValue);
        } else {
            C1886500z5B c1886500z5B = TmplConvConfig.LJIIJJI;
            c1886500z5B.getClass();
            if (TmplConvConfig.LJIJJ.getValue().booleanValue() && (c404260FmP = (C404260FmP) TmplConvConfig.LJIILLIIL.getValue(c1886500z5B, C1886500z5B.LIZ[4])) != null && C1886430z54.LIZIZ(c404260FmP, c1886380z4z, interfaceC1886640z5PLIZJ)) {
                Intrinsics.checkNotNull(imageRequestBuilderNewBuilderWithSource);
                Intrinsics.checkNotNullParameter(imageRequestBuilderNewBuilderWithSource, "<this>");
                imageRequestBuilderNewBuilderWithSource.setFallBackToMainMemory(true);
            }
        }
        if (resizeOptions != null) {
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
        } else if (interfaceC1886640z5PLIZJ != null && ECImageMultiSizeReuseOpt.LIZ.LJI()) {
            Integer value = interfaceC1886640z5PLIZJ.LJI().getValue();
            if (value != null && value.intValue() > 0) {
                iLIZIZ = value.intValue();
            } else {
                iLIZIZ = interfaceC1886640z5PLIZJ.LIZIZ();
            }
            Integer value2 = interfaceC1886640z5PLIZJ.LIZ().getValue();
            if (value2 != null && value2.intValue() > 0) {
                iLIZJ = value2.intValue();
            } else {
                iLIZJ = interfaceC1886640z5PLIZJ.LIZJ();
            }
            ResizeOptions resizeOptionsLJII = LJII(Integer.valueOf(iLIZIZ), Integer.valueOf(iLIZJ));
            if (resizeOptionsLJII != null) {
                if ((c1886380z4z instanceof C1886280z4p) && (c1886280z4p = (C1886280z4p) c1886380z4z) != null) {
                    c1886280z4p.LJJ(resizeOptionsLJII);
                }
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptionsLJII);
            }
        }
        if (postprocessor != null) {
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(postprocessor);
        } else {
            if (c1886380z4z != null) {
                str3 = c1886380z4z.LIZ;
                str4 = c1886380z4z.LIZIZ;
            } else {
                str3 = null;
                str4 = null;
            }
            if (LIZJ(str, str3, str4)) {
                imageRequestBuilderNewBuilderWithSource.setPostprocessor(LJIIJJI());
                if (c1886380z4z != null) {
                    c1886380z4z.LJ("use_image_sr", ProfileManager.VERSION);
                }
            }
        }
        if (requestPriority == null) {
            ImageExperiments imageExperiments = ImageExperiments.LIZ;
            if (c1886380z4z != null) {
                str6 = c1886380z4z.LIZ;
                str5 = c1886380z4z.LIZIZ;
            } else {
                str5 = null;
            }
            String string = uriLIZ.toString();
            imageExperiments.getClass();
            if (ImageExperiments.LIZJ(str6, str5, string)) {
                requestPriority = Priority.IMMEDIATE;
            } else {
                ImageSettings.INSTANCE.getClass();
                requestPriority = (Priority) ImageSettings.LJIIL.getValue();
            }
        }
        if ((c1886380z4z instanceof C1886280z4p) && (c1886280z4p2 = (C1886280z4p) c1886380z4z) != null) {
            Intrinsics.checkNotNullParameter(requestPriority, "requestPriority");
            c1886280z4p2.LJIIL = Integer.valueOf(requestPriority.ordinal());
        }
        imageRequestBuilderNewBuilderWithSource.setRequestPriority(requestPriority);
        if (config != null) {
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            imageDecodeOptionsBuilder.setBitmapConfig(config);
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(new ImageDecodeOptions(imageDecodeOptionsBuilder));
        } else {
            String string2 = uriLIZ.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            ImageDecodeOptions imageDecodeOptions = imageRequestBuilderNewBuilderWithSource.getImageDecodeOptions();
            Intrinsics.checkNotNullExpressionValue(imageDecodeOptions, "getImageDecodeOptions(...)");
            C1886650z5Q.LIZ(string2, interfaceC1886640z5PLIZJ, imageDecodeOptions);
        }
        if (c1886380z4z != null) {
            if ((strLIZ == null || StringsKt__StringsKt.isBlank(strLIZ)) && ((Boolean) ECImageCustomDiskCacheHelper.LIZIZ.getValue()).booleanValue()) {
                strLIZ = ECImageCustomDiskCacheHelper.LIZ(c1886380z4z.LIZ, c1886380z4z.LIZIZ, str);
            }
            if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
                imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
                imageRequestBuilderNewBuilderWithSource.setCustomCacheName(strLIZ);
            }
        }
        ImageSettings.INSTANCE.getClass();
        if (((Boolean) ImageSettings.LJIIZILJ.getValue()).booleanValue()) {
            imageRequestBuilderNewBuilderWithSource.setRotationOptions(RotationOptions.autoRotateAtRenderTime());
        }
        imageRequestBuilderNewBuilderWithSource.setRequestListener(C1885120z2x.LIZ(requestListener, new BaseRequestListener() { // from class: X.0z30
            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestSuccess(ImageRequest imageRequest, String str7, boolean z) {
                C1886280z4p c1886280z4p3;
                super.onRequestSuccess(imageRequest, str7, z);
                if (z && interfaceC1886640z5PLIZJ != null) {
                    ECImageMultiSizeReuseOpt eCImageMultiSizeReuseOpt = ECImageMultiSizeReuseOpt.LIZ;
                    C1886380z4z c1886380z4z2 = c1886380z4z;
                    if (c1886380z4z2 instanceof C1886280z4p) {
                        c1886280z4p3 = (C1886280z4p) c1886380z4z2;
                    } else {
                        c1886280z4p3 = null;
                    }
                    eCImageMultiSizeReuseOpt.getClass();
                    ECImageMultiSizeReuseOpt.LJIIJ(c1886280z4p3, imageRequest);
                }
            }

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestFailure(ImageRequest imageRequest, String str7, Throwable th, boolean z) {
                C1886280z4p c1886280z4p3;
                ProxyRequestListener proxyRequestListener;
                Map<String, Object> map;
                if (interfaceC1886640z5PLIZJ != null && imageRequest != null) {
                    if (imageRequest.getLowestPermittedRequestLevel() == null || imageRequest.getLowestPermittedRequestLevel() == ImageRequest.RequestLevel.FULL_FETCH) {
                        C1886380z4z c1886380z4z2 = c1886380z4z;
                        Object obj = null;
                        if ((c1886380z4z2 instanceof C1886280z4p) && (c1886280z4p3 = (C1886280z4p) c1886380z4z2) != null) {
                            RequestListener requestListener2 = imageRequest.getRequestListener();
                            if ((requestListener2 instanceof ProxyRequestListener) && (proxyRequestListener = (ProxyRequestListener) requestListener2) != null && (map = proxyRequestListener.LIZIZ) != null) {
                                obj = ((LinkedHashMap) map).get("tag#low_res_image_request");
                            }
                            if (!Intrinsics.areEqual(obj, Boolean.TRUE)) {
                                c1886280z4p3.LJJIII = true;
                            }
                        }
                    }
                }
            }
        }));
        if (list != null) {
            Intrinsics.checkNotNull(imageRequestBuilderNewBuilderWithSource);
            list.add(imageRequestBuilderNewBuilderWithSource);
        }
        return imageRequestBuilderNewBuilderWithSource.build();
    }

    public static final void LJIIZILJ(GenericDraweeView genericDraweeView, String url, ImageRequest imageRequest, C1886380z4z c1886380z4z, Integer num, Integer num2, Bitmap.Config config, Postprocessor postprocessor, ControllerListener<? super ImageInfo> controllerListener, boolean z, Priority priority, Function1<? super DraweeController, Unit> function1, String str) {
        Intrinsics.checkNotNullParameter(genericDraweeView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        LJIJ(genericDraweeView, CollectionsKt__CollectionsJVMKt.listOf(url), imageRequest, c1886380z4z, num, num2, config, postprocessor, controllerListener, z, priority, function1, str, null);
    }

    public static final void LJIILLIIL(GenericDraweeView genericDraweeView, ECUrlModel urlModel, ImageRequest imageRequest, C1886380z4z c1886380z4z, Integer num, Integer num2, Bitmap.Config config, Postprocessor postprocessor, ControllerListener<? super ImageInfo> controllerListener, boolean z, Priority priority, Function1<? super DraweeController, Unit> function1, String str, ECImageLoadConfig eCImageLoadConfig) {
        Intrinsics.checkNotNullParameter(genericDraweeView, "<this>");
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        List<String> urlList = urlModel.getUrlList();
        if (urlList == null) {
            urlList = LIZJ;
        }
        if (urlList.isEmpty() && imageRequest == null) {
            return;
        }
        LJIJ(genericDraweeView, urlList, imageRequest, c1886380z4z, num, num2, config, postprocessor, controllerListener, z, priority, function1, str, eCImageLoadConfig);
    }

    public static final void LJIJ(final GenericDraweeView genericDraweeView, List<String> originList, final ImageRequest imageRequest, C1886380z4z c1886380z4z, Integer num, Integer num2, final Bitmap.Config config, final Postprocessor postprocessor, ControllerListener<? super ImageInfo> controllerListener, final boolean z, final Priority priority, final Function1<? super DraweeController, Unit> function1, final String str, ECImageLoadConfig eCImageLoadConfig) {
        final C1886380z4z c1886380z4z2;
        Disposable disposable;
        Intrinsics.checkNotNullParameter(genericDraweeView, "<this>");
        Intrinsics.checkNotNullParameter(originList, "originList");
        ImageSettings.INSTANCE.getClass();
        if (((Boolean) ImageSettings.LJ.getValue()).booleanValue()) {
            Object tag = genericDraweeView.getTag(R.id.gz__res_0x7f0a311d);
            if ((tag instanceof Disposable) && (disposable = (Disposable) tag) != null) {
                if (!disposable.isDisposed()) {
                    disposable.dispose();
                }
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(genericDraweeView.getController());
                DraweeController draweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                Intrinsics.checkNotNullExpressionValue(draweeControllerBuild, "build(...)");
                genericDraweeView.setController(draweeControllerBuild);
            }
        }
        final ResizeOptions resizeOptionsLJII = LJII(num, num2);
        C1886280z4p c1886280z4pLJIIIZ = LJIIIZ(genericDraweeView, c1886380z4z);
        if (c1886280z4pLJIIIZ != null) {
            c1886280z4pLJIIIZ.LJJ(resizeOptionsLJII);
            c1886280z4pLJIIIZ.LJIL();
            c1886380z4z2 = c1886280z4pLJIIIZ;
        } else {
            c1886380z4z2 = c1886380z4z;
        }
        final Disposable disposable2 = new Disposable() { // from class: X.0z4x
            public volatile boolean a;

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                this.a = true;
            }

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                return this.a;
            }
        };
        genericDraweeView.setTag(R.id.gz__res_0x7f0a311d, disposable2);
        Function2<List<? extends String>, ControllerListener<? super ImageInfo>, Unit> function2 = new Function2<List<? extends String>, ControllerListener<? super ImageInfo>, Unit>() { // from class: com.bytedance.android.ec.core.imagex.ImageExtensionsKt$load$fetchImage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list, ControllerListener<? super ImageInfo> controllerListener2) {
                List<? extends String> urls = list;
                ControllerListener<? super ImageInfo> controllerListener3 = controllerListener2;
                Intrinsics.checkNotNullParameter(urls, "urls");
                ImageRequest[] imageRequestArrLJIILJJIL = ImageExtensionsKt.LJIILJJIL(urls, c1886380z4z2, resizeOptionsLJII, config, postprocessor, priority, str, null);
                if (imageRequestArrLJIILJJIL == null) {
                    imageRequestArrLJIILJJIL = new ImageRequest[0];
                }
                if (!disposable2.isDisposed()) {
                    ImageExtensionsKt.LJIJJ(genericDraweeView, imageRequestArrLJIILJJIL, imageRequest, c1886380z4z2, controllerListener3, z, function1);
                }
                return Unit.INSTANCE;
            }
        };
        List<String> listLIZ = C1886290z4q.LIZ(LJIIJ(), originList, resizeOptionsLJII, c1886380z4z2, eCImageLoadConfig);
        function2.invoke(listLIZ, LJJIIJZLJL(controllerListener, listLIZ, function2));
    }
}
