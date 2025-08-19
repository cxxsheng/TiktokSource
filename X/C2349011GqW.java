package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Process;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.datasource.BaseBitmapReferenceDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.lynx.animax.loader.AnimaXLoaderRequest;
import com.lynx.animax.util.AnimaXLog;

/* renamed from: X.1GqW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2349011GqW {
    public static boolean LIZ(InterfaceC2349121Gqh interfaceC2349121Gqh, InterfaceC2348971GqS interfaceC2348971GqS) {
        Uri uri;
        boolean zIs64Bit;
        AnimaXLoaderRequest animaXLoaderRequest = (AnimaXLoaderRequest) interfaceC2349121Gqh;
        C2349111Gqg c2349111GqgLIZ = animaXLoaderRequest.LIZ();
        if (c2349111GqgLIZ == null) {
            return false;
        }
        String strLIZIZ = animaXLoaderRequest.LIZIZ();
        if (strLIZIZ == null) {
            uri = null;
        } else {
            uri = Uri.parse(strLIZIZ);
        }
        int iIntValue = ((Integer) c2349111GqgLIZ.LIZ).intValue();
        int iIntValue2 = ((Integer) c2349111GqgLIZ.LIZIZ).intValue();
        final C2348981GqT c2348981GqT = new C2348981GqT(interfaceC2348971GqS);
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
        imageDecodeOptionsBuilderNewBuilder.setBitmapConfig(Bitmap.Config.ARGB_8888);
        imageDecodeOptionsBuilderNewBuilder.setForceStaticImage(true);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilderNewBuilder.build());
        imageRequestBuilderNewBuilderWithSource.setRequestPriority(Priority.HIGH);
        String str = C1783350wOo.LIZ;
        if (iIntValue >= 32 && iIntValue2 >= 32) {
            if (!C1783350wOo.LJ) {
                try {
                    zIs64Bit = Process.is64Bit();
                } catch (Exception unused) {
                    zIs64Bit = true;
                }
                C1783350wOo.LJFF = !zIs64Bit;
                C1783350wOo.LJ = true;
            }
            if (C1783350wOo.LJFF || C1783350wOo.LJII) {
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(iIntValue / 2, iIntValue2 / 2));
            }
        }
        final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), "FrescoUtil");
        dataSourceFetchDecodedImage.subscribe(new BaseBitmapReferenceDataSubscriber() { // from class: X.0zXG
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                String strRelease = "Fresco failed to load bitmap.";
                if (dataSource.getFailureCause() != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Fresco failed to load bitmap.");
                    sb.append("reason: ");
                    sb.append(dataSource.getFailureCause().getMessage());
                    strRelease = StringBuilderCache.release(sb);
                }
                ((C2348981GqT) c2348981GqT).LIZ(null, strRelease);
                dataSource.close();
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapReferenceDataSubscriber
            public final void onNewResultImpl(CloseableReference<Bitmap> closeableReference) {
                Bitmap bitmap;
                boolean z;
                if (closeableReference != null && (bitmap = closeableReference.get()) != null) {
                    if (bitmap.getWidth() * bitmap.getHeight() * 4 == bitmap.getByteCount()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        ((C2348981GqT) c2348981GqT).LIZ(new InterfaceC2348991GqU(closeableReference) { // from class: X.0zGV
                            public final CloseableReference<Bitmap> LIZ;

                            @Override // X.InterfaceC2348991GqU
                            public final void close() {
                                this.LIZ.close();
                            }

                            @Override // X.InterfaceC2348991GqU
                            public final boolean isValid() {
                                return this.LIZ.isValid();
                            }

                            @Override // X.InterfaceC2348991GqU
                            public final Bitmap get() {
                                if (this.LIZ.isValid()) {
                                    return this.LIZ.get();
                                }
                                return null;
                            }

                            {
                                this.LIZ = closeableReference.m680clone();
                            }
                        }, "");
                    } else {
                        AnimaXLog.LIZIZ("FrescoUtil", "Fresco returned a bitmap with an invalid format. Attempting to convert it to ARGB_8888.");
                        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                        if (bitmapCopy != null && bitmapCopy.getWidth() * bitmapCopy.getHeight() * 4 == bitmapCopy.getByteCount()) {
                            ((C2348981GqT) c2348981GqT).LIZ(new C1903920zXH(bitmapCopy), "");
                        } else {
                            ((C2348981GqT) c2348981GqT).LIZ(null, "Fresco returned unknown bitmap format which cannot be converted to RGBA8888.");
                        }
                    }
                } else {
                    ((C2348981GqT) c2348981GqT).LIZ(null, "Fresco returned a null bitmap on success.");
                }
                dataSourceFetchDecodedImage.close();
            }
        }, CallerThreadExecutor.getInstance());
        return true;
    }
}
