package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Movie;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.animated.base.AnimatedDrawableFrameInfo;
import com.facebook.imagepipeline.animated.base.AnimatedImage;
import com.facebook.imagepipeline.animated.base.AnimatedImageFrame;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.QualityInfo;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0zBF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890260zBF implements InterfaceC1886110z4Y {
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0QBO] */
    @Override // X.InterfaceC1886110z4Y
    public final CloseableImage decode(EncodedImage encodedImage, int i, QualityInfo qualityInfo, ImageDecodeOptions imageDecodeOptions) throws IOException {
        InputStream inputStream = encodedImage.getInputStream();
        try {
            try {
                final Movie movieDecodeStream = Movie.decodeStream(inputStream);
                C1890300zBJ c1890300zBJ = new C1890300zBJ(movieDecodeStream);
                inputStream.reset();
                ?? r7 = new Object(movieDecodeStream) { // from class: X.0QBO
                    public final Movie LIZ;
                    public final List<Integer> LIZIZ = new ArrayList();

                    public final int LIZIZ() {
                        return ((ArrayList) this.LIZIZ).size();
                    }

                    public final void LIZ() {
                        Canvas canvas = new Canvas(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(1, 1, Bitmap.Config.ARGB_8888));
                        ArrayList arrayList = new ArrayList();
                        int i2 = 0;
                        for (int i3 = 0; i3 < this.LIZ.duration(); i3 += 17) {
                            if (this.LIZ.setTime(i3) || i3 == 0) {
                                this.LIZ.draw(canvas, 0.0f, 0.0f);
                                arrayList.add(Integer.valueOf(i3));
                            }
                        }
                        int size = arrayList.size() - 1;
                        while (i2 < size) {
                            int i4 = i2 + 1;
                            ((ArrayList) this.LIZIZ).add(Integer.valueOf(((Integer) arrayList.get(i4)).intValue() - ((Integer) arrayList.get(i2)).intValue()));
                            i2 = i4;
                        }
                        ((ArrayList) this.LIZIZ).add(Integer.valueOf(this.LIZ.duration() - ((Integer) arrayList.get(arrayList.size() - 1)).intValue()));
                    }

                    {
                        this.LIZ = movieDecodeStream;
                    }

                    public final int LIZJ(int i2) {
                        return ((Integer) ((ArrayList) this.LIZIZ).get(i2)).intValue();
                    }
                };
                r7.LIZ();
                int iLIZIZ = r7.LIZIZ();
                final C1890280zBH[] c1890280zBHArr = new C1890280zBH[iLIZIZ];
                int i2 = 0;
                for (int i3 = 0; i3 < iLIZIZ; i3++) {
                    int iLIZJ = r7.LIZJ(i3);
                    i2 += iLIZJ;
                    c1890280zBHArr[i3] = new C1890280zBH(c1890300zBJ, i2, iLIZJ, movieDecodeStream.width(), movieDecodeStream.height(), AnimatedDrawableFrameInfo.DisposalMethod.DISPOSE_DO_NOT);
                }
                final int size = encodedImage.getSize();
                final int iDuration = movieDecodeStream.duration();
                CloseableAnimatedImage closeableAnimatedImage = new CloseableAnimatedImage(C1889790zAU.forAnimatedImage(new AnimatedImage(c1890280zBHArr, size, iDuration) { // from class: X.0zBG
                    public final C1890280zBH[] LIZ;
                    public final int LIZIZ;
                    public final int LIZJ;
                    public final int[] LIZLLL;

                    @Override // com.facebook.imagepipeline.animated.base.AnimatedImage
                    public final AnimatedImage cloneOrNull() {
                        return null;
                    }

                    @Override // com.facebook.imagepipeline.animated.base.AnimatedImage
                    public final void dispose() {
                    }

                    @Override // com.facebook.imagepipeline.animated.base.AnimatedImage
                    public final boolean doesRenderSupportScaling() {
                        return true;
                    }

                    @Override // com.facebook.imagepipeline.animated.base.AnimatedImage
                    public final int getDecodeStatus() {
                        return 0;
                    }

                    @Override // com.facebook.imagepipeline.animated.base.AnimatedImage
                    public final int getLoopCount() {
                        return 0;
                    }

                    @Override // com.facebook.imagepipeline.animated.base.AnimatedImage
                    public final int getFrameCount() {
                        return this.LIZ.length;
                    }

                    @Override // com.facebook.imagepipeline.animated.base.AnimatedImage
                    public final int getDuration() {
                        return this.LIZJ;
                    }

                    @Override // com.facebook.imagepipeline.animated.base.AnimatedImage
                    public final int[] getFrameDurations() {
                        return this.LIZLLL;
                    }

                    @Override // com.facebook.imagepipeline.animated.base.AnimatedImage
                    public final ImageFormat getImageFormat() {
                        return DefaultImageFormats.GIF;
                    }

                    @Override // com.facebook.imagepipeline.animated.base.AnimatedImage
                    public final int getSizeInBytes() {
                        return this.LIZIZ;
                    }

                    @Override // com.facebook.imagepipeline.animated.base.AnimatedImage
                    public final int getHeight() {
                        return this.LIZ[0].LJ;
                    }

                    @Override // com.facebook.imagepipeline.animated.base.AnimatedImage
                    public final int getWidth() {
                        return this.LIZ[0].LIZLLL;
                    }

                    @Override // com.facebook.imagepipeline.animated.base.AnimatedImage
                    public final AnimatedImageFrame getFrame(int i4) {
                        return this.LIZ[i4];
                    }

                    @Override // com.facebook.imagepipeline.animated.base.AnimatedImage
                    public final AnimatedDrawableFrameInfo getFrameInfo(int i4) {
                        C1890280zBH c1890280zBH = this.LIZ[i4];
                        c1890280zBH.getClass();
                        return new AnimatedDrawableFrameInfo(i4, 0, 0, c1890280zBH.LIZLLL, c1890280zBH.LJ, AnimatedDrawableFrameInfo.BlendOperation.BLEND_WITH_PREVIOUS, this.LIZ[i4].LJFF);
                    }

                    {
                        this.LIZ = c1890280zBHArr;
                        this.LIZIZ = size;
                        this.LIZJ = iDuration;
                        this.LIZLLL = new int[c1890280zBHArr.length];
                        int length = c1890280zBHArr.length;
                        for (int i4 = 0; i4 < length; i4++) {
                            this.LIZLLL[i4] = this.LIZ[i4].LIZJ;
                        }
                    }
                }), imageDecodeOptions, encodedImage.getImageFormat());
                try {
                    inputStream.close();
                    return closeableAnimatedImage;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.se.ima.dec.GifDecoder", "dec", "java/io/IOException", ProfileManager.VERSION);
                    return closeableAnimatedImage;
                }
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ly.se.ima.dec.GifDecoder", "dec", "java/io/IOException", ProfileManager.VERSION);
                throw new RuntimeException("Error while decoding gif", e2);
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
                throw th;
            } catch (IOException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ly.se.ima.dec.GifDecoder", "dec", "java/io/IOException", ProfileManager.VERSION);
                throw th;
            }
        }
    }
}
