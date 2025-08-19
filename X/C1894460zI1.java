package X;

import Y.ACListenerS540S0100000_12;
import Y.ACallableS1S2000000_12;
import Y.AContinuationS300S0200000_12;
import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import bolts.Task;
import com.bytedance.android.ec.host.api.fresco.DownloadImageCallback;
import com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback;
import com.bytedance.android.ec.host.api.fresco.FrescoCallback;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zI1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894460zI1 implements IECHostFrescoService {
    public static final C1894460zI1 LIZ = new C1894460zI1();
    public static Boolean LIZIZ;

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final Postprocessor getHostSRProcess() {
        if (C1887080z67.LIZ == null) {
            return null;
        }
        C1887080z67.LIZ.updateScaleTypeAndEnableAllSr(32768, true);
        return C1887080z67.LIZ;
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final Boolean hostSupport64Cpu() {
        if (LIZIZ == null) {
            LIZIZ = Boolean.valueOf(Intrinsics.areEqual("arm64-v8a", C459400Ht9.LIZLLL()));
        }
        return LIZIZ;
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final boolean isDownloaded(Uri uri) {
        return FrescoHelper.isDownloaded(uri);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final String getImageFilePath(String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        String imageFilePath = FrescoHelper.getImageFilePath(imageUrl);
        Intrinsics.checkNotNullExpressionValue(imageFilePath, "getImageFilePath(...)");
        return imageFilePath;
    }

    @JvmStatic
    public static final UrlModel LIZ(ECUrlModel eCUrlModel) {
        if (eCUrlModel == null) {
            return null;
        }
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(eCUrlModel.getUri());
        urlModel.setUrlList(eCUrlModel.getUrlList());
        urlModel.setWidth(Integer.valueOf(eCUrlModel.getWidth()));
        urlModel.setHeight(Integer.valueOf(eCUrlModel.getHeight()));
        urlModel.setUrlKey(eCUrlModel.getUrlKey());
        urlModel.setSize(eCUrlModel.getSize());
        urlModel.setFileHash(eCUrlModel.getFileHash());
        return urlModel;
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final void bindImage(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel) {
        IECHostFrescoService.DefaultImpls.bindImage(this, simpleDraweeView, eCUrlModel);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final void bindImage(SimpleDraweeView simpleDraweeView, String str) {
        IECHostFrescoService.DefaultImpls.bindImage(this, simpleDraweeView, str);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final void createImageRequests(ECUrlModel eCUrlModel, final FrescoCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FrescoHelper.LJIJ(LIZ(eCUrlModel), new InterfaceC916550Zqk() { // from class: X.0zHy
            @Override // X.InterfaceC916550Zqk
            public final void onFailure(Exception exc) {
                callback.onFailure(exc);
            }

            @Override // X.InterfaceC916550Zqk
            public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                callback.onSuccess(dataSource);
            }
        });
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final void requestImage(ECUrlModel eCUrlModel, final FrescoCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FrescoHelper.LJIJ(LIZ(eCUrlModel), new InterfaceC916550Zqk() { // from class: X.0zHz
            @Override // X.InterfaceC916550Zqk
            public final void onFailure(Exception exc) {
                callback.onFailure(exc);
            }

            @Override // X.InterfaceC916550Zqk
            public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                callback.onSuccess(dataSource);
            }
        });
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final void setCallerContext(GenericDraweeView genericDraweeView, String str, String str2) {
        IECHostFrescoService.DefaultImpls.setCallerContext(this, genericDraweeView, str, str2);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final void downloadImageToCache(Activity context, final String url, final DownloadImageToCacheCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0zII
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String storageDir = UGFileUtilsKt.getStorageDir("/share/image", false);
                if (!FileHelper.LIZ(storageDir)) {
                    FileHelper.LIZJ(storageDir, false);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(new SimpleDateFormat("yyyyMMdd_HHmmssSS", Locale.US).format(new Date()));
                sb.append(".png");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(storageDir);
                sb2.append(File.separator);
                sb2.append(strRelease);
                final String strRelease2 = StringBuilderCache.release(sb2);
                C1894460zI1 c1894460zI1 = C1894460zI1.LIZ;
                Uri uri = Uri.parse(url);
                c1894460zI1.getClass();
                if (FrescoHelper.isDownloaded(uri)) {
                    if (UGFileUtilsKt.copyFile(FrescoHelper.getImageFilePath(url), strRelease2, UGPermissionsCert.LIZ.getProviderQrcodeCert())) {
                        callback.onFinish(strRelease2);
                        return;
                    } else {
                        callback.onError("图片文件路径拷贝失败");
                        return;
                    }
                }
                UrlModel urlModel = new UrlModel();
                String str = url;
                urlModel.setUrlList(new ArrayList());
                List<String> urlList = urlModel.getUrlList();
                if (urlList != null) {
                    urlList.add(str);
                }
                final DownloadImageToCacheCallback downloadImageToCacheCallback = callback;
                FrescoHelper.loadBitmapSynchronized(urlModel, -1, -1, new ConsumerC() { // from class: X.0zIJ
                    @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                    public final void accept(Object obj) {
                        Bitmap bitmap = (Bitmap) obj;
                        if (bitmap == null) {
                            downloadImageToCacheCallback.onError("图片下载失败");
                        } else if (UGFileUtilsKt.saveBitmap(bitmap, strRelease2, UGPermissionsCert.LIZ.getProviderQrcodeCert())) {
                            downloadImageToCacheCallback.onFinish(strRelease2);
                        } else {
                            downloadImageToCacheCallback.onError("图片文件路径拷贝失败");
                        }
                    }
                });
            }
        });
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final void bindImage(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel, Postprocessor postprocessor) {
        IECHostFrescoService.DefaultImpls.bindImage(this, simpleDraweeView, eCUrlModel, postprocessor);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final void downloadImage(final Activity context, final String url, final DownloadImageCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList arrayList = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                arrayList.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
            }
            arrayList.add("android.permission.READ_MEDIA_IMAGES");
            arrayList.add("android.permission.READ_MEDIA_VIDEO");
        } else {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(context, TokenCert.Companion.with("bpea-ecom_fresco_store_share"));
        ezPermissionRequestBuilderWith.permissions(arrayList);
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0L6Q
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> list, List<String> list2) {
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                Intrinsics.checkNotNullParameter(list2, "<unused var>");
                if (z) {
                    callback.onLoading();
                    String externalStorageDirectory = UGFileUtilsKt.getExternalStorageDirectory("/Camera/", true);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(new SimpleDateFormat("yyyyMMdd_HHmmssSS", Locale.US).format(new Date()));
                    sb.append(".png");
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(externalStorageDirectory);
                    sb2.append(File.separator);
                    sb2.append(strRelease);
                    Task.callInBackground(new ACallableS1S2000000_12(url, StringBuilderCache.release(sb2), 3)).continueWith(new AContinuationS300S0200000_12(context, callback, 11), Task.UI_THREAD_EXECUTOR);
                    return;
                }
                DmtDialog.Builder builder = new DmtDialog.Builder(context);
                builder.setPositiveButton(R.string.__res_0x7f111e64, new ACListenerS540S0100000_12(context, 46));
                builder.setNegativeButton(R.string.__res_0x7f110cca, new DialogInterface.OnClickListener() { // from class: X.0L6R
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        dialogInterface.dismiss();
                    }
                });
                builder.setMessage(R.string.__res_0x7f110662);
                builder.create().showDefaultDialog();
            }
        });
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final void bindImage(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel, int i, int i2) {
        IECHostFrescoService.DefaultImpls.bindImage((IECHostFrescoService) this, simpleDraweeView, eCUrlModel, i, i2);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final void bindImage(GenericDraweeView genericDraweeView, ECUrlModel eCUrlModel, int i, int i2) {
        IECHostFrescoService.DefaultImpls.bindImage(this, genericDraweeView, eCUrlModel, i, i2);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final void loadBitmapSynchronized(ECUrlModel eCUrlModel, int i, int i2, final Function1<? super Bitmap, Unit> postRunnable) {
        Intrinsics.checkNotNullParameter(postRunnable, "postRunnable");
        FrescoHelper.loadBitmapSynchronized(LIZ(eCUrlModel), i, i2, new ConsumerC(postRunnable) { // from class: X.0zI3
            public final /* synthetic */ Function1 LIZ;

            {
                Intrinsics.checkNotNullParameter(postRunnable, "function");
                this.LIZ = postRunnable;
            }

            @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
            public final /* synthetic */ void accept(Object obj) {
                this.LIZ.invoke(obj);
            }
        });
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final void bindImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2) {
        IECHostFrescoService.DefaultImpls.bindImage(this, simpleDraweeView, str, i, i2);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final void bindImage(SimpleDraweeView draweeView, ECUrlModel eCUrlModel, int i, int i2, Postprocessor postprocessor, ControllerListener<ImageInfo> controllerListener) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        FrescoHelper.LJ(draweeView, LIZ(eCUrlModel), i, i2, postprocessor, controllerListener);
    }

    @Override // com.bytedance.android.ec.host.api.fresco.IECHostFrescoService
    public final void bindImage(SimpleDraweeView draweeView, String str, int i, int i2, Bitmap.Config config, ControllerListener<ImageInfo> controllerListener) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        FrescoHelper.bindImage(draweeView, str, i, i2, config, controllerListener);
    }
}
