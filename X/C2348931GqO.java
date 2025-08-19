package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.fresco.heif.HeifDecoder;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.QualityInfo;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonLoaderService;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.image.ImageUrlRedirectUtils;
import com.lynx.tasm.core.ResManager;
import com.lynx.tasm.provider.LynxResCallback;
import com.lynx.tasm.provider.LynxResRequest;
import com.lynx.tasm.provider.LynxResResponse;
import com.lynx.tasm.service.ILynxResourceService;
import com.lynx.tasm.service.ILynxResourceServiceResponse;
import com.lynx.tasm.service.LynxResourceServiceCallback;
import com.lynx.tasm.service.LynxResourceServiceRequestParams;
import com.lynx.tasm.service.LynxServiceCenter;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* renamed from: X.1GqO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348931GqO extends KryptonLoaderService {
    public Context LIZ;
    public WeakReference<LynxContext> LIZIZ;

    @Override // com.lynx.canvas.KryptonService
    public final void onBootstrap(KryptonApp kryptonApp) {
        this.LIZ = kryptonApp.LIZIZ;
    }

    public static int LIZ(LynxResResponse lynxResResponse) {
        try {
            Map<String, List<String>> responseHeaders = lynxResResponse.getResponseHeaders();
            if (responseHeaders != null) {
                List<String> list = responseHeaders.get("content-length");
                if (!list.isEmpty()) {
                    return Integer.valueOf(list.get(0)).intValue();
                }
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public final byte[] decodeDataUrl(String str) {
        int iIndexOf = str.indexOf("base64,");
        if (iIndexOf == -1) {
            KryptonLLog.e("KryptonCanvasLoaderService", "data url decode not base64");
            return null;
        }
        try {
            return Base64.decode(str.substring(iIndexOf + 7), 0);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("data url decode throw exception ");
            sb.append(e);
            KryptonLLog.e("KryptonCanvasLoaderService", StringBuilderCache.release(sb));
            return null;
        }
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public final byte[] loadUrlSync(String str) {
        if (str.startsWith("data:") && str.indexOf("base64,") != -1) {
            try {
                return Base64.decode(str.substring(str.indexOf("base64,") + 7), 0);
            } catch (IllegalArgumentException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("decode data url failed, throw exception: ");
                sb.append(e);
                KryptonLLog.e("KryptonCanvasLoaderService", StringBuilderCache.release(sb));
                return null;
            }
        }
        return null;
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public final String redirectUrl(String str) {
        LynxContext lynxContext = null;
        if (str == null) {
            KryptonLLog.i("KryptonCanvasLoaderService", "redirect url null");
            return null;
        }
        try {
            if (str.startsWith("assets:///")) {
                str = str.replace("assets:///", "asset:///");
            } else if (str.startsWith("assets://")) {
                str = str.replace("assets://", "asset:///");
            }
            WeakReference<LynxContext> weakReference = this.LIZIZ;
            if (weakReference != null) {
                lynxContext = weakReference.get();
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("redirect url exception: ");
            sb.append(e.toString());
            KryptonLLog.e("KryptonCanvasLoaderService", StringBuilderCache.release(sb));
        }
        if (lynxContext == null) {
            KryptonLLog.e("KryptonCanvasLoaderService", "lynx context null");
            return str;
        }
        String strRedirectUrl = ImageUrlRedirectUtils.redirectUrl(lynxContext, str);
        if (!str.equals(strRedirectUrl)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("redirect url: ");
            sb2.append(str);
            sb2.append(" to ");
            sb2.append(strRedirectUrl);
            KryptonLLog.i("KryptonCanvasLoaderService", StringBuilderCache.release(sb2));
        }
        if (strRedirectUrl != null) {
            return strRedirectUrl;
        }
        return str;
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public final void loadUrlWithStreamDelegate(String str, KryptonLoaderService.StreamDelegate streamDelegate) {
        if (streamDelegate == null) {
            KryptonLLog.e("KryptonCanvasLoaderService", "loadUrlWithStreamDelegate delegate null");
            return;
        }
        String strRedirectUrl = redirectUrl(str);
        C2348941GqP c2348941GqP = new C2348941GqP();
        c2348941GqP.LIZIZ = streamDelegate;
        if (strRedirectUrl != null && (strRedirectUrl.startsWith("http://") || strRedirectUrl.startsWith("https://"))) {
            LIZJ(strRedirectUrl, c2348941GqP);
        } else {
            LIZIZ(strRedirectUrl, c2348941GqP);
        }
    }

    public final void LIZJ(final String str, final C2348941GqP c2348941GqP) {
        LynxContext lynxContext;
        LynxResourceServiceRequestParams lynxResourceServiceRequestParams = new LynxResourceServiceRequestParams();
        ILynxResourceService iLynxResourceService = (ILynxResourceService) LynxServiceCenter.inst().getService(ILynxResourceService.class);
        if (iLynxResourceService != null && iLynxResourceService.isReady()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Load from remote by LynxResourceService with url: ");
            sb.append(str);
            KryptonLLog.i("KryptonCanvasLoaderService", StringBuilderCache.release(sb));
            iLynxResourceService.fetchResourceAsync(str, lynxResourceServiceRequestParams, new LynxResourceServiceCallback() { // from class: X.0qsN
                @Override // com.lynx.tasm.service.LynxResourceServiceCallback
                public final void onResponse(ILynxResourceServiceResponse iLynxResourceServiceResponse) throws IOException {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("LynxResourceService request success with url: ");
                    sb2.append(str);
                    KryptonLLog.i("KryptonCanvasLoaderService", StringBuilderCache.release(sb2));
                    InputStream inputStreamProvideInputStream = iLynxResourceServiceResponse.provideInputStream();
                    if (iLynxResourceServiceResponse.isSucceed().booleanValue() && inputStreamProvideInputStream != null) {
                        try {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Load response's stream from LynxResourceService with url: ");
                            sb3.append(str);
                            KryptonLLog.i("KryptonCanvasLoaderService", StringBuilderCache.release(sb3));
                            C2348931GqO c2348931GqO = this.LIZJ;
                            C2348941GqP c2348941GqP2 = c2348941GqP;
                            int iAvailable = inputStreamProvideInputStream.available();
                            c2348931GqO.getClass();
                            C2348931GqO.LIZLLL(inputStreamProvideInputStream, c2348941GqP2, iAvailable);
                            return;
                        } catch (Exception e) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("load from remote exception: ");
                            sb4.append(e.toString());
                            String strRelease = StringBuilderCache.release(sb4);
                            KryptonLLog.e("KryptonCanvasLoaderService", strRelease);
                            c2348941GqP.LIZ(strRelease);
                            return;
                        } catch (OutOfMemoryError unused) {
                            KryptonLLog.e("KryptonCanvasLoaderService", "load from remote out of memory");
                            c2348941GqP.LIZ("load from remote out of memory");
                            return;
                        }
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("request by LynxResourceService failed. ");
                    sb5.append(iLynxResourceServiceResponse.getErrorInfoString());
                    String strRelease2 = StringBuilderCache.release(sb5);
                    KryptonLLog.e("KryptonCanvasLoaderService", strRelease2);
                    c2348941GqP.LIZ(strRelease2);
                }
            });
            return;
        }
        KryptonLLog.i("KryptonCanvasLoaderService", "Load from remote by ResManager");
        WeakReference<LynxContext> weakReference = this.LIZIZ;
        Object lynxExtraData = null;
        if (weakReference != null) {
            lynxContext = weakReference.get();
        } else {
            lynxContext = null;
        }
        if (lynxContext != null) {
            lynxExtraData = lynxContext.getLynxExtraData();
        }
        ResManager.inst().requestResource(new LynxResRequest(str, lynxExtraData), new LynxResCallback() { // from class: X.0qsO
            @Override // com.lynx.tasm.provider.LynxResCallback
            public final void onFailed(LynxResResponse lynxResResponse) {
                String reasonPhrase = lynxResResponse.getReasonPhrase();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestResource error ");
                sb2.append(reasonPhrase);
                KryptonLLog.e("KryptonCanvasLoaderService", StringBuilderCache.release(sb2));
                c2348941GqP.LIZ(reasonPhrase);
            }

            @Override // com.lynx.tasm.provider.LynxResCallback
            public final void onSuccess(LynxResResponse lynxResResponse) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ResManager request success with url: ");
                sb2.append(str);
                KryptonLLog.i("KryptonCanvasLoaderService", StringBuilderCache.release(sb2));
                InputStream inputStream = lynxResResponse.getInputStream();
                try {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Load response's stream from ResManager with url: ");
                    sb3.append(str);
                    KryptonLLog.i("KryptonCanvasLoaderService", StringBuilderCache.release(sb3));
                    C2348931GqO c2348931GqO = this.LIZJ;
                    C2348941GqP c2348941GqP2 = c2348941GqP;
                    c2348931GqO.getClass();
                    C2348931GqO.LIZLLL(inputStream, c2348941GqP2, C2348931GqO.LIZ(lynxResResponse));
                } catch (Exception e) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("load from remote exception: ");
                    sb4.append(e.toString());
                    KryptonLLog.e("KryptonCanvasLoaderService", StringBuilderCache.release(sb4));
                    lynxResResponse.setReasonPhrase(e.toString());
                } catch (OutOfMemoryError e2) {
                    KryptonLLog.e("KryptonCanvasLoaderService", "load from remote out of memory");
                    lynxResResponse.setReasonPhrase(e2.toString());
                }
            }
        });
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public final void loadUrlWithDataResolver(String str, KryptonLoaderService.DataResolver dataResolver) {
        if (dataResolver == null) {
            KryptonLLog.e("KryptonCanvasLoaderService", "loadUrlWithDataResolver resolver null");
            return;
        }
        String strRedirectUrl = redirectUrl(str);
        C2348941GqP c2348941GqP = new C2348941GqP();
        c2348941GqP.LIZ = dataResolver;
        if (strRedirectUrl != null && (strRedirectUrl.startsWith("http://") || strRedirectUrl.startsWith("https://"))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Load from remote: ");
            sb.append(strRedirectUrl);
            KryptonLLog.i("KryptonCanvasLoaderService", StringBuilderCache.release(sb));
            LIZJ(strRedirectUrl, c2348941GqP);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Load from local: ");
        sb2.append(strRedirectUrl);
        KryptonLLog.i("KryptonCanvasLoaderService", StringBuilderCache.release(sb2));
        LIZIZ(strRedirectUrl, c2348941GqP);
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public final void loadUrlWithImageResolver(String str, final KryptonLoaderService.ImageResolver imageResolver) {
        if (imageResolver == null) {
            KryptonLLog.e("KryptonCanvasLoaderService", "loadUrlWithImageResolver resolver null");
            return;
        }
        String strRedirectUrl = redirectUrl(str);
        ImagePipeline imagePipeline = Fresco.getImagePipeline();
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(strRedirectUrl));
        imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, 2.14748365E9f));
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
        imageDecodeOptionsBuilderNewBuilder.setBitmapConfig(Bitmap.Config.ARGB_8888);
        imageDecodeOptionsBuilderNewBuilder.setForceStaticImage(true);
        imageDecodeOptionsBuilderNewBuilder.setCustomImageDecoder(new InterfaceC1886110z4Y() { // from class: X.0z91
            @Override // X.InterfaceC1886110z4Y
            public final CloseableImage decode(EncodedImage encodedImage, int i, QualityInfo qualityInfo, ImageDecodeOptions imageDecodeOptions) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                options.inPremultiplied = false;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UnpremultipliedDecoder.decode ");
                sb.append(encodedImage.getInputStream());
                KryptonLLog.i("KryptonCanvasLoaderService", StringBuilderCache.release(sb));
                if (encodedImage.getImageFormat().getFileExtension() == LiveAudienceAvatarConfig.V1) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = HeifDecoder.sBitmapFactory.decodeStream(encodedImage.getInputStream(), null, options);
                } else {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(encodedImage.getInputStream(), null, options);
                }
                return new CloseableStaticBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, SimpleBitmapReleaser.getInstance(), qualityInfo, encodedImage.getRotationAngle());
            }
        });
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilderNewBuilder.build());
        imagePipeline.fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), null).subscribe(new BaseBitmapDataSubscriber() { // from class: X.1GqM
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                if (dataSource.getFailureCause() != null) {
                    KryptonLLog.e("KryptonCanvasLoaderService", dataSource.getFailureCause().getMessage());
                    imageResolver.reject(dataSource.getFailureCause().getMessage());
                } else {
                    KryptonLLog.e("KryptonCanvasLoaderService", "imageLoadFailed");
                    imageResolver.reject("");
                }
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                KryptonLLog.i("KryptonCanvasLoaderService", "load image success");
                if (bitmap != null) {
                    int width = bitmap.getWidth() * 4 * bitmap.getHeight();
                    if (width != bitmap.getByteCount()) {
                        boolean z = false;
                        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                        if (bitmapCopy != null) {
                            if (width == bitmapCopy.getByteCount()) {
                                z = true;
                                imageResolver.resolve(bitmapCopy);
                            }
                            bitmapCopy.recycle();
                            if (z) {
                                return;
                            }
                        }
                        imageResolver.reject("Decode type of bitmap may not correct !!!");
                        return;
                    }
                    imageResolver.resolve(bitmap);
                    return;
                }
                imageResolver.reject("Empty bitmap !!!");
            }
        }, CallerThreadExecutor.getInstance());
    }

    public final void LIZIZ(String str, C2348941GqP c2348941GqP) {
        if (this.LIZ == null) {
            KryptonLLog.e("KryptonCanvasLoaderService", "Local Loader setup failed for mContext == null.");
            c2348941GqP.LIZ("Local Loader setup failed");
            return;
        }
        try {
            if (str.startsWith("asset:///")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load path: ");
                sb.append(str);
                sb.append(" from assert.");
                KryptonLLog.i("KryptonCanvasLoaderService", StringBuilderCache.release(sb));
                LIZLLL(this.LIZ.getResources().getAssets().open(str.substring(9)), c2348941GqP, 0);
                return;
            }
            if (str.startsWith("res:///")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("load path: ");
                sb2.append(str);
                sb2.append(" from resource.");
                KryptonLLog.i("KryptonCanvasLoaderService", StringBuilderCache.release(sb2));
                LIZLLL(this.LIZ.getResources().openRawResource(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.LIZ.getResources(), str.substring(7), "drawable", this.LIZ.getPackageCodePath())), c2348941GqP, 0);
                return;
            }
            if (str.startsWith("file://")) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("load path: ");
                sb3.append(str);
                sb3.append(" from file.");
                KryptonLLog.i("KryptonCanvasLoaderService", StringBuilderCache.release(sb3));
                String strSubstring = str.substring(7);
                if (!strSubstring.startsWith("/")) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("/");
                    sb4.append(strSubstring);
                    strSubstring = StringBuilderCache.release(sb4);
                }
                LIZLLL(new FileInputStream(new File(strSubstring)), c2348941GqP, 0);
                return;
            }
            if (str.startsWith("data:")) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("load path: ");
                sb5.append(str);
                sb5.append(" from data url.");
                KryptonLLog.i("KryptonCanvasLoaderService", StringBuilderCache.release(sb5));
                byte[] bArrDecodeDataUrl = decodeDataUrl(str);
                if (bArrDecodeDataUrl != null) {
                    c2348941GqP.LIZIZ(bArrDecodeDataUrl);
                    return;
                } else {
                    c2348941GqP.LIZ("invalid data url!");
                    return;
                }
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("load invalid path: ");
            sb6.append(str);
            KryptonLLog.e("KryptonCanvasLoaderService", StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("invalid path");
            sb7.append(str);
            c2348941GqP.LIZ(StringBuilderCache.release(sb7));
        } catch (Exception e) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("load path exception: ");
            sb8.append(e.toString());
            KryptonLLog.e("KryptonCanvasLoaderService", StringBuilderCache.release(sb8));
            c2348941GqP.LIZ(e.getMessage());
        } catch (OutOfMemoryError e2) {
            KryptonLLog.e("KryptonCanvasLoaderService", "load path out of memory");
            c2348941GqP.LIZ(e2.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f A[PHI: r12
      0x003f: PHI (r12v2 int) = (r12v1 int), (r12v4 int) binds: [B:17:0x003c, B:7:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001d A[PHI: r12
      0x001d: PHI (r12v4 int) = (r12v1 int), (r12v0 int) binds: [B:17:0x003c, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(java.io.InputStream r10, X.C2348941GqP r11, int r12) throws java.io.IOException {
        /*
            int r2 = r10.available()
            if (r2 > 0) goto L3b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "no length from stream, responseContentLength = "
            r1.append(r0)
            r1.append(r12)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "KryptonCanvasLoaderService"
            com.lynx.canvas.KryptonLLog.i(r0, r1)
            if (r12 <= 0) goto L3b
        L1d:
            com.lynx.canvas.KryptonLoaderService$StreamDelegate r0 = r11.LIZIZ
            if (r0 != 0) goto L3f
            r0 = r12
        L22:
            byte[] r7 = new byte[r0]
            com.lynx.canvas.KryptonLoaderService$StreamDelegate r0 = r11.LIZIZ
            r6 = -1
            r5 = 0
            if (r0 == 0) goto L42
            r0.onStart(r12)
        L2d:
            int r1 = r10.read(r7)
            if (r1 == r6) goto L7a
            if (r1 <= 0) goto L2d
            com.lynx.canvas.KryptonLoaderService$StreamDelegate r0 = r11.LIZIZ
            r0.onData(r7, r5, r1)
            goto L2d
        L3b:
            r12 = r2
            if (r12 <= 0) goto L3f
            goto L1d
        L3f:
            r0 = 1024(0x400, float:1.435E-42)
            goto L22
        L42:
            byte[] r9 = new byte[r5]
        L44:
            int r0 = r10.read(r7)
            if (r0 == r6) goto L73
            byte[] r1 = new byte[r0]
            java.lang.System.arraycopy(r7, r5, r1, r5, r0)
            r8 = 2
            byte[][] r4 = new byte[r8][]
            r4[r5] = r9
            r0 = 1
            r4[r0] = r1
            r2 = 0
            r1 = 0
        L59:
            r0 = r4[r2]
            int r0 = r0.length
            int r1 = r1 + r0
            int r2 = r2 + 1
            if (r2 < r8) goto L59
            byte[] r9 = new byte[r1]
            r3 = 0
            r2 = 0
        L65:
            r1 = r4[r3]
            int r0 = r1.length
            if (r0 == 0) goto L6e
            java.lang.System.arraycopy(r1, r5, r9, r2, r0)
            int r2 = r2 + r0
        L6e:
            int r3 = r3 + 1
            if (r3 >= r8) goto L44
            goto L65
        L73:
            com.lynx.canvas.KryptonLoaderService$DataResolver r1 = r11.LIZ
            int r0 = r9.length
            r1.resolve(r9, r5, r0)
            goto L7f
        L7a:
            com.lynx.canvas.KryptonLoaderService$StreamDelegate r0 = r11.LIZIZ
            r0.onEnd()
        L7f:
            r10.close()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2348931GqO.LIZLLL(java.io.InputStream, X.1GqP, int):void");
    }
}
