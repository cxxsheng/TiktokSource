package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.net.Uri;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceCreator;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity;
import com.ss.android.ugc.aweme.davinci.configs.AwemeAlbumServiceImpl;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.base.theme.resource.DownloadIconPosition;
import com.ss.ugc.android.editor.base.view.RoundedImageView;
import com.ss.ugc.android.editor.components.base.api.IAlbumService;
import com.ss.ugc.android.editor.core.EditorCoreInitializer;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0STq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726150STq {
    public static boolean LIZ;

    public static void LIZ(final Context context) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LIZ) {
            C717230Ry2 c717230Ry2 = new C717230Ry2();
            c717230Ry2.LIZ = "142710f02c3a11e8b42429f14557854a";
            c717230Ry2.LIZIZ = "1128";
            String strLIZIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAppVersion(...)");
            c717230Ry2.LIZJ = strLIZIZ;
            c717230Ry2.LIZLLL = "dy-transition";
            C717220Ry1 c717220Ry1 = new C717220Ry1(c717230Ry2);
            C726220STx c726220STx = new C726220STx();
            c726220STx.LIZJ = new C0SV7() { // from class: X.0LfW
                @Override // X.C0SV7
                public final void LIZ(Context context2, Bitmap bitmap, RoundedImageView imageView, C0LW2 option) {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    Intrinsics.checkNotNullParameter(imageView, "imageView");
                    Intrinsics.checkNotNullParameter(option, "option");
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(bitmap);
                    Intrinsics.checkNotNull(lightenImageRequestBuilderLoad);
                    C552780LfN.LIZ(option, lightenImageRequestBuilderLoad);
                    lightenImageRequestBuilderLoad.intoImageView(imageView);
                    lightenImageRequestBuilderLoad.display();
                }

                @Override // X.C0SV7
                public final void LIZLLL(Context context2, String path, ImageView imageView, C0LW2 option) {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(path, "path");
                    Intrinsics.checkNotNullParameter(imageView, "imageView");
                    Intrinsics.checkNotNullParameter(option, "option");
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(path);
                    Intrinsics.checkNotNull(lightenImageRequestBuilderLoad);
                    C552780LfN.LIZ(option, lightenImageRequestBuilderLoad);
                    lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                    lightenImageRequestBuilderLoad.with(context2);
                    lightenImageRequestBuilderLoad.intoImageView(imageView);
                    lightenImageRequestBuilderLoad.display();
                }

                @Override // X.C0SV7
                public final Bitmap LIZIZ(Context context2, Bitmap bitmap, int i, int i2) {
                    float width;
                    float height;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    List<String> list = C552880LfX.LIZ;
                    if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
                        return bitmap;
                    }
                    Matrix matrix = new Matrix();
                    float width2 = 0.0f;
                    if (bitmap.getWidth() * i2 > bitmap.getHeight() * i) {
                        width = i2 / bitmap.getHeight();
                        width2 = (i - (bitmap.getWidth() * width)) * 0.5f;
                        height = 0.0f;
                    } else {
                        width = i / bitmap.getWidth();
                        height = (i2 - (bitmap.getHeight() * width)) * 0.5f;
                    }
                    matrix.setScale(width, width);
                    matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.RGB_565);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    try {
                        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        canvas.drawBitmap(bitmap, matrix, C552880LfX.LIZIZ);
                        canvas.setBitmap(null);
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    } finally {
                        C552880LfX.LIZJ.getClass();
                    }
                }

                @Override // X.C0SV7
                public final Object LIZJ(Context context2, String str, C0LW2 c0lw2, ContinuationImpl continuationImpl) throws InterruptedException {
                    int iIntValue;
                    final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
                    Uri uriFromFile = Uri.parse(str);
                    boolean z = false;
                    if ((StringUtils.isEmpty(str) || (!StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null))) && !Intrinsics.areEqual(uriFromFile.getScheme(), MiPushMessage.KEY_CONTENT)) {
                        uriFromFile = Uri.fromFile(new File(str));
                    }
                    if (!(AppMonitor.INSTANCE.getCurrentActivity() instanceof AdvancedEditorActivity)) {
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uriFromFile);
                        Integer num = c0lw2.LIZ;
                        if (num != null && c0lw2.LIZIZ != null) {
                            Intrinsics.checkNotNull(num);
                            int iIntValue2 = num.intValue();
                            Integer num2 = c0lw2.LIZIZ;
                            Intrinsics.checkNotNull(num2);
                            imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(iIntValue2, num2.intValue()));
                        }
                        DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), this);
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        final CountDownLatch countDownLatch = new CountDownLatch(1);
                        dataSourceFetchDecodedImage.subscribe(new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0yql
                            @Override // com.facebook.datasource.BaseDataSubscriber
                            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                countDownLatch.countDown();
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:30:0x00ee  */
                            @Override // com.facebook.datasource.BaseDataSubscriber
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onNewResultImpl(com.facebook.datasource.DataSource<com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>> r15) {
                                /*
                                    Method dump skipped, instructions count: 288
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1877560yql.onNewResultImpl(com.facebook.datasource.DataSource):void");
                            }
                        }, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool());
                        countDownLatch.await();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bitmap fetch success: ");
                        if (objectRef.element != 0) {
                            z = true;
                        }
                        sb.append(z);
                        StringBuilderCache.release(sb);
                        Object obj = objectRef.element;
                        Result.m1866constructorimpl(obj);
                        safeContinuation.resumeWith(obj);
                    } else {
                        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uriFromFile);
                        Integer num3 = c0lw2.LIZ;
                        int iIntValue3 = -1;
                        if (num3 != null) {
                            iIntValue = num3.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        Integer num4 = c0lw2.LIZIZ;
                        if (num4 != null) {
                            iIntValue3 = num4.intValue();
                        }
                        lightenImageRequestBuilderLIZJ.resize(iIntValue, iIntValue3);
                        lightenImageRequestBuilderLIZJ.actualImageScaleType(ScaleType.CENTER_CROP);
                        Bitmap.Config config = c0lw2.LIZJ;
                        if (config == null) {
                            config = Bitmap.Config.RGB_565;
                        }
                        lightenImageRequestBuilderLIZJ.bitmapConfig(config);
                        lightenImageRequestBuilderLIZJ.with(context2);
                        lightenImageRequestBuilderLIZJ.loadBitmap(new DummyImageLoadListener() { // from class: X.090h
                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onCompleted(Bitmap bitmap) {
                                Continuation<Bitmap> continuation = safeContinuation;
                                Result.m1866constructorimpl(bitmap);
                                continuation.resumeWith(bitmap);
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onFailed(Throwable th) {
                                Continuation<Bitmap> continuation = safeContinuation;
                                if (th == null) {
                                    th = new Throwable();
                                }
                                Object objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                                continuation.resumeWith(objCreateFailure);
                            }
                        });
                    }
                    Object orThrow = safeContinuation.getOrThrow();
                    if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(continuationImpl);
                    }
                    return orThrow;
                }
            };
            c726220STx.LIZLLL = new C12NN() { // from class: X.12NJ
                /* JADX WARN: Removed duplicated region for block: B:26:0x00cf  */
                /* JADX WARN: Removed duplicated region for block: B:28:0x00d1 A[PHI: r3 r9
                  0x00d1: PHI (r3v8 com.bytedance.retrofit2.SsResponse<com.bytedance.retrofit2.mime.TypedInput>) = 
                  (r3v7 com.bytedance.retrofit2.SsResponse<com.bytedance.retrofit2.mime.TypedInput>)
                  (r3v10 com.bytedance.retrofit2.SsResponse<com.bytedance.retrofit2.mime.TypedInput>)
                 binds: [B:27:0x00d0, B:25:0x00cd] A[DONT_GENERATE, DONT_INLINE]
                  0x00d1: PHI (r9v3 int) = (r9v2 int), (r9v7 int) binds: [B:27:0x00d0, B:25:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.C12NN
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.C12NM LIZ(final X.C12NK r16) {
                    /*
                        Method dump skipped, instructions count: 276
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C12NJ.LIZ(X.12NK):X.12NM");
                }
            };
            c726220STx.LJ = new InterfaceC726280SUd() { // from class: X.0SUH
                {
                    new Gson();
                }
            };
            c726220STx.LJI = new C0SO9(context) { // from class: X.0SO4
                {
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // X.C0SO9
                public final void LIZ(C0SO5 kvWriter) {
                    Intrinsics.checkNotNullParameter(kvWriter, "kvWriter");
                    SettingsKey settingsKey = SettingsKey.ENABLE_LOG;
                    Boolean bool = Boolean.FALSE;
                    kvWriter.LIZ(settingsKey, bool);
                    kvWriter.LIZ(SettingsKey.ENABLE_DRAFT_BOX, bool);
                    kvWriter.LIZ(SettingsKey.IS_DEFAULT_SAVE_IN_ALBUM, bool);
                    kvWriter.LIZ(SettingsKey.IS_LOOP_PLAY_VIDEO, bool);
                    kvWriter.LIZ(SettingsKey.PICTURE_TRACK_TIME, Long.valueOf(PageSessionHandleDelay.DEFAULT));
                    SettingsKey settingsKey2 = SettingsKey.ENABLE_EFFECT_AMAZING;
                    Boolean bool2 = Boolean.TRUE;
                    kvWriter.LIZ(settingsKey2, bool2);
                    kvWriter.LIZ(SettingsKey.DOUYIN_EDIT_MODE, bool2);
                    kvWriter.LIZ(SettingsKey.ENABLE_CLICK_WHEN_DISABLE_FUNCTION_ITEM, bool2);
                    kvWriter.LIZ(SettingsKey.MAX_EDIT_VIDEO_LIMIT_TIME_MILLIS, 3600000L);
                    kvWriter.LIZ(SettingsKey.ENABLE_ACCESSIBILITY, bool2);
                }
            };
            c726220STx.LJFF = new C0SUE() { // from class: X.0SU1
                @Override // X.C0SUE
                public final void LIZLLL() {
                }

                @Override // X.C0SUE
                public final C470960ISd LIZJ() {
                    return new C470960ISd(new C470950ISc(-1, 62), 5);
                }

                @Override // X.C0SUE
                public final C0SU0 LIZ() {
                    return new C0SU0(new C724570SNo(32, 32, 10, R.color.__res_0x7f060097, 2591), new C0SOU(0), new C726410SUq(new C726470SUw(20, 20, R.drawable.__res_0x7f080350, DownloadIconPosition.RIGHT_BOTTOM, 17), new C726500SUz(0, 0, 5, 247), new C0SV1(53, 53, 0, false, 249), 423), 24);
                }

                @Override // X.C0SUE
                public final C726010STc LIZIZ() {
                    return new C726010STc(Integer.valueOf(R.drawable.__res_0x7f08032c), Integer.valueOf(R.drawable.__res_0x7f08034f), Integer.valueOf(R.drawable.__res_0x7f080351), Integer.valueOf(R.drawable.__res_0x7f08035e), Integer.valueOf(R.drawable.__res_0x7f08035f), Integer.valueOf(R.drawable.__res_0x7f08032a), Integer.valueOf(R.drawable.__res_0x7f0852f8), Integer.valueOf(R.drawable.__res_0x7f084c54), 1, Integer.valueOf(R.drawable.__res_0x7f0817c3), Integer.valueOf(R.drawable.__res_0x7f0817c5), Integer.valueOf(R.color.white), Integer.valueOf(R.color.__res_0x7f06112a), Integer.valueOf(R.color.__res_0x7f061136), Integer.valueOf(R.color.__res_0x7f061134), Integer.valueOf(R.color.__res_0x7f06112e), Integer.valueOf(R.color.__res_0x7f0602e9), Integer.valueOf(R.color.__res_0x7f06151d), 4, 50, 50, 8, 30, 4, -529915904, 63);
                }
            };
            c726220STx.LJII = new InterfaceC726270SUc() { // from class: X.0SRN
                @Override // X.InterfaceC726270SUc
                public final void LIZ() {
                    ServiceManager.registerService(IAlbumService.class, new ServiceCreator() { // from class: X.0SRM
                        @Override // com.bytedance.news.common.service.manager.ServiceCreator
                        public final Object create() {
                            return new AwemeAlbumServiceImpl();
                        }
                    });
                }
            };
            c726220STx.LIZIZ = new C2318261Fi1(c717220Ry1);
            c726220STx.LIZ = context.getApplicationContext();
            C726170STs c726170STs = new C726170STs(c726220STx);
            Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
            EditorSDK editorSDKLIZ = C723210SIi.LIZ();
            editorSDKLIZ.getClass();
            if (c726170STs.LIZIZ != null) {
                if (c726170STs.LIZJ != null) {
                    if (c726170STs.LJ != null) {
                        editorSDKLIZ.LIZIZ = c726170STs;
                        Context context2 = c726170STs.LIZIZ;
                        editorSDKLIZ.LIZ = context2;
                        if (context2 != null) {
                            Context applicationContext2 = context2.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                            C0SU7.LIZ = applicationContext2;
                        }
                        EditorCoreInitializer value = EditorCoreInitializer.LIZIZ.getValue();
                        Context context3 = editorSDKLIZ.LIZ;
                        if (context3 != null) {
                            applicationContext = context3.getApplicationContext();
                        } else {
                            applicationContext = null;
                        }
                        value.LIZ = applicationContext;
                        C0SO9 c0so9 = c726170STs.LJI;
                        if (c0so9 != null) {
                            HashMap<String, Object> map = C0SO6.LIZ;
                            c0so9.LIZ(C0SO6.LIZIZ);
                            ((Boolean) C0SO6.LIZ(SettingsKey.ENABLE_LOG, Boolean.TRUE)).booleanValue();
                            String strLIZIZ2 = GsonUtil.LIZIZ(C0SO6.LIZ);
                            if (strLIZIZ2 != null) {
                                C721270SAw.LIZIZ("KVSettings", strLIZIZ2);
                            }
                        }
                        InterfaceC726270SUc interfaceC726270SUc = c726170STs.LJII;
                        if (interfaceC726270SUc != null) {
                            interfaceC726270SUc.LIZ();
                        }
                        editorSDKLIZ.LIZJ = true;
                        C0SU7.LIZIZ = new InterfaceC726260SUb() { // from class: X.0SU4
                            public InterfaceC683340QkT LIZ;

                            @Override // X.InterfaceC726260SUb
                            public final void LIZ(String message, Context context4) {
                                Intrinsics.checkNotNullParameter(context4, "context");
                                Intrinsics.checkNotNullParameter(message, "message");
                                InterfaceC683340QkT interfaceC683340QkT = this.LIZ;
                                if (interfaceC683340QkT != null) {
                                    interfaceC683340QkT.hide();
                                    this.LIZ = null;
                                }
                                C677850Qbc c677850Qbc = new C677850Qbc();
                                C677860Qbd c677860Qbd = c677850Qbc.LIZ;
                                c677860Qbd.LJFF = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                                c677860Qbd.LIZ = message;
                                InterfaceC683340QkT interfaceC683340QkTLIZ = CreativeStyleToastFactory.LIZ(context4, c677850Qbc);
                                interfaceC683340QkTLIZ.show();
                                this.LIZ = interfaceC683340QkTLIZ;
                            }
                        };
                        LIZ = true;
                        return;
                    }
                    throw new IllegalStateException("jsonConverter is required.");
                }
                throw new IllegalStateException("image loader is null pls config it ");
            }
            throw new IllegalStateException("context is required.");
        }
    }
}
