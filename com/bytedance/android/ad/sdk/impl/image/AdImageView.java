package com.bytedance.android.ad.sdk.impl.image;

import X.C21391418gn;
import X.C21391618gp;
import X.C2312151FVq;
import X.C846070X0w;
import X.InterfaceC21372118dg;
import Y.ARunnableS181S0200000_50;
import Y.ARunnableS380S0100000_44;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener;
import com.bytedance.android.ad.sdk.api.image.IAdImageDownloadListener;
import com.bytedance.android.ad.sdk.api.image.IAdImageView;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.UriUtil;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.listener.AbsDiskWriteReadListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AdImageView implements IAdImageView {
    public final Context LIZ;
    public final Lazy LIZIZ;

    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageView
    public final View getView() {
        return LJI();
    }

    public final SimpleDraweeView LJI() {
        return (SimpleDraweeView) this.LIZIZ.getValue();
    }

    public AdImageView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 2));
    }

    public static Uri LJFF(AdImageParams adImageParams) {
        Uri uri = adImageParams.LIZIZ;
        if (uri == null) {
            if (TextUtils.isEmpty(adImageParams.LIZ) || (uri = Uri.parse(adImageParams.LIZ)) == null) {
                File file = adImageParams.LIZJ;
                if (file != null) {
                    return UriUtil.getUriForFile(file);
                }
                return uri;
            }
            return uri;
        }
        return uri;
    }

    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageView
    public final void setCornersRadius(float f) {
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setCornersRadius(f);
        GenericDraweeHierarchy hierarchy = LJI().getHierarchy();
        if (hierarchy != null) {
            hierarchy.setRoundingParams(roundingParams);
        }
    }

    public static ImageRequest LIZLLL(final AdImageParams adImageParams) {
        int i;
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(adImageParams.LIZIZ);
        int i2 = adImageParams.LIZLLL;
        if (i2 > 0 && (i = adImageParams.LJ) > 0) {
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(i2, i));
        }
        if (!TextUtils.isEmpty(adImageParams.LJFF)) {
            imageRequestBuilderNewBuilderWithSource.setRequestListener(new AbsDiskWriteReadListener() { // from class: X.0HUX
                @Override // com.facebook.imagepipeline.listener.AbsDiskWriteReadListener
                public final byte[] decrypt(InputStream inputStream) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    byte[] bArrDoFinal;
                    byte[] byteArray;
                    String str = adImageParams.LJFF;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[1024];
                    while (true) {
                        bArrDoFinal = null;
                        try {
                            try {
                                int i3 = inputStream.read(bArr);
                                if (i3 <= -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i3);
                            } catch (Throwable th) {
                                C0HUW.LIZ(byteArrayOutputStream);
                                throw th;
                            }
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.ad.sd.ut.dec11", "readFromRawInput", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            C0HUW.LIZ(byteArrayOutputStream);
                            byteArray = null;
                        }
                    }
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                    C0HUW.LIZ(byteArrayOutputStream);
                    byteArray = byteArrayOutputStream.toByteArray();
                    try {
                        int length = str.length() / 2;
                        byte[] bArr2 = new byte[length];
                        for (int i4 = 0; i4 < length; i4++) {
                            int i5 = i4 * 2;
                            bArr2[i4] = Integer.valueOf(str.substring(i5, i5 + 2), 16).byteValue();
                        }
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(byteArray, 12, byteArray.length);
                        IvParameterSpec ivParameterSpec = new IvParameterSpec(Arrays.copyOfRange(byteArray, 0, 12));
                        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        cipher.init(2, secretKeySpec, ivParameterSpec);
                        bArrDoFinal = cipher.doFinal(bArrCopyOfRange);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.ad.sd.ut.dec11", "dec1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "decryptStream(inputStream, params.decryptKey)");
                    return bArrDoFinal;
                }
            });
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        Intrinsics.checkNotNullExpressionValue(imageRequestBuild, "builder.build()");
        return imageRequestBuild;
    }

    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageView
    public final void LIZIZ(C2312151FVq adImageStyleParams) {
        Intrinsics.checkNotNullParameter(adImageStyleParams, "adImageStyleParams");
        RoundingParams roundingParams = new RoundingParams();
        Integer num = adImageStyleParams.LIZIZ;
        if (num != null) {
            roundingParams.setOverlayColor(num.intValue());
        }
        Float f = adImageStyleParams.LIZJ;
        if (f != null) {
            roundingParams.setBorderWidth(f.floatValue());
        }
        Float f2 = adImageStyleParams.LJ;
        if (f2 != null) {
            roundingParams.setPadding(f2.floatValue());
        }
        float[] fArr = adImageStyleParams.LJI;
        if (fArr != null) {
            roundingParams.setCornersRadii(fArr);
        }
        Boolean bool = adImageStyleParams.LIZ;
        if (bool != null) {
            roundingParams.setRoundAsCircle(bool.booleanValue());
        }
        Integer num2 = adImageStyleParams.LIZLLL;
        if (num2 != null) {
            roundingParams.setBorderColor(num2.intValue());
        }
        Boolean bool2 = adImageStyleParams.LJFF;
        if (bool2 != null) {
            roundingParams.setScaleDownInsideBorders(bool2.booleanValue());
        }
        GenericDraweeHierarchy hierarchy = LJI().getHierarchy();
        if (hierarchy != null) {
            hierarchy.setRoundingParams(roundingParams);
        }
    }

    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageView
    public final void setScaleType(ImageView.ScaleType scaleType) {
        ScalingUtils.ScaleType CENTER_INSIDE;
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        switch (C846070X0w.LIZ[scaleType.ordinal()]) {
            case 1:
                CENTER_INSIDE = ScalingUtils.ScaleType.FIT_XY;
                Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "FIT_XY");
                break;
            case 2:
                CENTER_INSIDE = ScalingUtils.ScaleType.FIT_START;
                Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "FIT_START");
                break;
            case 3:
                CENTER_INSIDE = ScalingUtils.ScaleType.FIT_CENTER;
                Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "FIT_CENTER");
                break;
            case 4:
                CENTER_INSIDE = ScalingUtils.ScaleType.FIT_END;
                Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "FIT_END");
                break;
            case 5:
                CENTER_INSIDE = ScalingUtils.ScaleType.CENTER;
                Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "CENTER");
                break;
            case 6:
                CENTER_INSIDE = ScalingUtils.ScaleType.CENTER_CROP;
                Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "CENTER_CROP");
                break;
            case 7:
                CENTER_INSIDE = ScalingUtils.ScaleType.CENTER_INSIDE;
                Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "CENTER_INSIDE");
                break;
            default:
                CENTER_INSIDE = ScalingUtils.ScaleType.FIT_XY;
                Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "{\n                // no …Type.FIT_XY\n            }");
                break;
        }
        GenericDraweeHierarchy hierarchy = LJI().getHierarchy();
        if (hierarchy != null) {
            hierarchy.setActualImageScaleType(CENTER_INSIDE);
        }
    }

    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageView
    public final void LIZJ(InterfaceC21372118dg interfaceC21372118dg, AdImageParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJ(params, interfaceC21372118dg, new C21391418gn(interfaceC21372118dg, params));
    }

    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageView
    public final void display(AdImageParams params, IAdImageDisplayListener iAdImageDisplayListener) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJ(params, iAdImageDisplayListener, new C21391618gp(iAdImageDisplayListener));
    }

    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageView
    public final void LIZ(float f, float f2) {
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setCornersRadii(f, 0.0f, 0.0f, f2);
        GenericDraweeHierarchy hierarchy = LJI().getHierarchy();
        if (hierarchy != null) {
            hierarchy.setRoundingParams(roundingParams);
        }
    }

    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageView
    public final void download(AdImageParams params, final IAdImageDownloadListener iAdImageDownloadListener) {
        Intrinsics.checkNotNullParameter(params, "params");
        Uri uriLJFF = LJFF(params);
        if (uriLJFF == null) {
            if (iAdImageDownloadListener != null) {
                iAdImageDownloadListener.onFailed();
            }
        } else {
            params.LIZIZ = uriLJFF;
            Fresco.getImagePipeline().fetchDecodedImage(LIZLLL(params), "adsdk_caller").subscribe(new BaseBitmapDataSubscriber() { // from class: X.1FVr
                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    ExtensionsKt.runOnUiThread(new ARunnableS181S0200000_50(iAdImageDownloadListener, dataSource, 1));
                }

                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                public final void onNewResultImpl(Bitmap bitmap) {
                    ExtensionsKt.runOnUiThread(new ARunnableS380S0100000_44(iAdImageDownloadListener, bitmap, 1));
                }
            }, CallerThreadExecutor.getInstance());
        }
    }

    public final void LJ(AdImageParams adImageParams, IAdImageDisplayListener iAdImageDisplayListener, C21391618gp c21391618gp) {
        Uri uriLJFF = LJFF(adImageParams);
        if (uriLJFF == null) {
            if (iAdImageDisplayListener != null) {
                iAdImageDisplayListener.onFailed("image params uri & file & uriString are null", null);
                return;
            }
            return;
        }
        adImageParams.LIZIZ = uriLJFF;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(LJI().getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) "AdImageLoader");
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(LIZLLL(adImageParams));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(c21391618gp);
        LJI().setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }
}
