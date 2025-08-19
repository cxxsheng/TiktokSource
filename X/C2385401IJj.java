package X;

import X.C2385401IJj;
import X.InterfaceC1101530ef6;
import X.InterfaceC2385461IJp;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.IMInlineSetting;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.RequestLevel;
import java.io.File;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS248S0300000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385401IJj implements InterfaceC2385431IJm<byte[]> {
    public final InterfaceC2385431IJm<String> LIZ;

    public C2385401IJj(InterfaceC2385431IJm<String> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
    }

    @Override // X.InterfaceC2385431IJm
    public final void LIZ(final InterfaceC1101530ef6<byte[]> consumer, final InterfaceC2385461IJp context, RequestLevel requestLevel) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestLevel, "requestLevel");
        this.LIZ.LIZ(new InterfaceC1101530ef6<String>() { // from class: X.0z18
            @Override // X.InterfaceC1101530ef6
            public final void onResult(String str) {
                int i;
                String str2 = str;
                if (str2 == null) {
                    context.LIZ("BitmapScaleProducer return null");
                    consumer.onResult(null);
                    return;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str2, options);
                if (options.outWidth != 0 && options.outHeight != 0) {
                    final int iLJIIJ = C1745420vPd.LJIIJ(str2);
                    C2385401IJj c2385401IJj = this;
                    int i2 = options.outWidth;
                    int i3 = options.outHeight;
                    int iLIZJ = IMInlineSetting.LIZ().LIZJ();
                    c2385401IJj.getClass();
                    if (i2 > i3) {
                        i = (iLIZJ * i2) / i3;
                    } else {
                        i = iLIZJ;
                    }
                    if (i2 <= i3) {
                        iLIZJ = (iLIZJ * i3) / i2;
                    }
                    Pair pair = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(iLIZJ));
                    final int iIntValue = ((Number) pair.getFirst()).intValue();
                    final int iIntValue2 = ((Number) pair.getSecond()).intValue();
                    InterfaceC2385461IJp interfaceC2385461IJp = context;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("BitmapScaleProducer before compile targetWidth = ");
                    sb.append(iIntValue);
                    sb.append(", targetHeight = ");
                    sb.append(iIntValue2);
                    interfaceC2385461IJp.LIZ(StringBuilderCache.release(sb));
                    C2385401IJj c2385401IJj2 = this;
                    Uri uriFromFile = Uri.fromFile(new File(str2));
                    Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
                    final InterfaceC2385461IJp interfaceC2385461IJp2 = context;
                    final InterfaceC1101530ef6<byte[]> interfaceC1101530ef6 = consumer;
                    final C2385401IJj c2385401IJj3 = this;
                    final Function1<Bitmap, Unit> function1 = new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.BitmapScaleProducer$produceResult$1$onResult$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                            Integer numValueOf;
                            Integer numValueOf2;
                            Bitmap bitmapRotateBitmap = bitmap;
                            InterfaceC2385461IJp interfaceC2385461IJp3 = interfaceC2385461IJp2;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("BitmapScaleProducer after compile ");
                            if (bitmapRotateBitmap != null) {
                                numValueOf = Integer.valueOf(bitmapRotateBitmap.getWidth());
                            } else {
                                numValueOf = null;
                            }
                            sb2.append(numValueOf);
                            sb2.append(", ");
                            if (bitmapRotateBitmap != null) {
                                numValueOf2 = Integer.valueOf(bitmapRotateBitmap.getHeight());
                            } else {
                                numValueOf2 = null;
                            }
                            sb2.append(numValueOf2);
                            interfaceC2385461IJp3.LIZ(StringBuilderCache.release(sb2));
                            if (bitmapRotateBitmap == null) {
                                interfaceC1101530ef6.onResult(null);
                            } else {
                                if (IMInlineSetting.LIZ().LJFF()) {
                                    C2385401IJj c2385401IJj4 = c2385401IJj3;
                                    int i4 = iIntValue;
                                    int i5 = iIntValue2;
                                    c2385401IJj4.getClass();
                                    bitmapRotateBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapRotateBitmap, i4, i5, true);
                                    Intrinsics.checkNotNullExpressionValue(bitmapRotateBitmap, "createScaledBitmap(...)");
                                }
                                int i6 = iLJIIJ;
                                if (i6 > 0) {
                                    bitmapRotateBitmap = BitmapUtils.rotateBitmap(bitmapRotateBitmap, i6);
                                    Intrinsics.checkNotNull(bitmapRotateBitmap);
                                }
                                C2385401IJj c2385401IJj5 = c2385401IJj3;
                                final InterfaceC2385461IJp interfaceC2385461IJp4 = interfaceC2385461IJp2;
                                final InterfaceC1101530ef6<byte[]> interfaceC1101530ef62 = interfaceC1101530ef6;
                                InterfaceC1101530ef6<byte[]> interfaceC1101530ef63 = new InterfaceC1101530ef6<byte[]>() { // from class: X.0ef8
                                    @Override // X.InterfaceC1101530ef6
                                    public final void onResult(byte[] bArr) {
                                        Integer numValueOf3;
                                        byte[] bArr2 = bArr;
                                        InterfaceC2385461IJp interfaceC2385461IJp5 = interfaceC2385461IJp4;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("BitmapScaleProducer onResult ");
                                        if (bArr2 != null) {
                                            numValueOf3 = Integer.valueOf(bArr2.length);
                                        } else {
                                            numValueOf3 = null;
                                        }
                                        sb3.append(numValueOf3);
                                        interfaceC2385461IJp5.LIZ(StringBuilderCache.release(sb3));
                                        interfaceC1101530ef62.onResult(bArr2);
                                    }
                                };
                                c2385401IJj5.getClass();
                                int iLIZIZ = IMInlineSetting.LIZ().LIZIZ();
                                ALambdaS248S0300000_25 aLambdaS248S0300000_25 = new ALambdaS248S0300000_25(c2385401IJj5, bitmapRotateBitmap, interfaceC2385461IJp4, 7);
                                int iLJ = IMInlineSetting.LIZ().LJ();
                                int iLIZ = IMInlineSetting.LIZ().LIZ();
                                int length = Integer.MIN_VALUE;
                                byte[] bArr = null;
                                while (iLJ <= iLIZ) {
                                    int i7 = ((iLIZ - iLJ) / 2) + iLJ;
                                    byte[] bArr2 = (byte[]) aLambdaS248S0300000_25.invoke(Integer.valueOf(i7));
                                    if (bArr2.length <= iLIZIZ && bArr2.length > length) {
                                        length = bArr2.length;
                                        bArr = bArr2;
                                    }
                                    if (bArr2.length <= iLIZIZ) {
                                        iLJ = i7 + 1;
                                    } else {
                                        iLIZ = i7 - 1;
                                    }
                                }
                                if (bArr == null) {
                                    interfaceC2385461IJp4.LIZ("BitmapScaleProducer compress return null");
                                    interfaceC1101530ef63.onResult(null);
                                } else if (bArr.length <= IMInlineSetting.LIZ().LIZIZ()) {
                                    interfaceC2385461IJp4.LIZ("BitmapScaleProducer compress success");
                                    interfaceC1101530ef63.onResult(bArr);
                                } else {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("BitmapScaleProducer compress exceeding bitmapBytes = ");
                                    sb3.append(bArr.length);
                                    interfaceC2385461IJp4.LIZ(StringBuilderCache.release(sb3));
                                    interfaceC1101530ef63.onResult(null);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    c2385401IJj2.getClass();
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uriFromFile);
                    imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(iIntValue, iIntValue2));
                    ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
                    imageDecodeOptionsBuilderNewBuilder.setDecodeAllFrames(false);
                    imageDecodeOptionsBuilderNewBuilder.setForceStaticImage(true);
                    imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilderNewBuilder.build());
                    imageRequestBuilderNewBuilderWithSource.disableDiskCache();
                    imageRequestBuilderNewBuilderWithSource.disableMemoryCache();
                    imageRequestBuilderNewBuilderWithSource.setLowestPermittedRequestLevel(ImageRequest.RequestLevel.FULL_FETCH);
                    DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), null);
                    Intrinsics.checkNotNullExpressionValue(dataSourceFetchDecodedImage, "fetchDecodedImage(...)");
                    dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.06zF
                        @Override // com.facebook.datasource.BaseDataSubscriber
                        public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                            function1.invoke(null);
                        }

                        @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                        public final void onNewResultImpl(Bitmap bitmap) {
                            function1.invoke(bitmap);
                        }
                    }, CallerThreadExecutor.getInstance());
                    return;
                }
                context.LIZ("BitmapScaleProducer bitmap get WH zero");
                consumer.onResult(null);
            }
        }, context, requestLevel);
    }
}
