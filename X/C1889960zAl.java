package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.render.animation.IAnimationRender;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.references.ResourceReleaser;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.animated.base.AnimatedImage;
import com.facebook.imagepipeline.animated.base.AnimatedImageFrame;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.image.QualityInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExecutorsKt;

/* renamed from: X.0zAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889960zAl implements IAnimationRender {
    public final Function0<Unit> LIZ;
    public volatile boolean LIZIZ;
    public volatile long LIZJ;
    public volatile int LIZLLL;
    public volatile DataSource<CloseableReference<CloseableImage>> LJ;
    public volatile CloseableReference<CloseableImage> LJFF;
    public final C1889980zAn LJI;
    public volatile int LJII;
    public volatile int LJIIIIZZ;
    public final Rect LJIIIZ;
    public final Rect LJIIJ;

    @Override // com.bytedance.common.ultra.danmaku.render.animation.IAnimationRender
    public final boolean getAnimationReady() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.animation.IAnimationRender
    public final long getDuration() {
        return this.LIZJ;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.animation.IAnimationRender
    public final int getFrameCount() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.animation.IAnimationRender
    public final int getHeight() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.animation.IAnimationRender
    public final int getWidth() {
        return this.LJII;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.animation.IAnimationRender
    public final void destroy() {
        this.LIZIZ = false;
        C1889980zAn c1889980zAn = this.LJI;
        CloseableReference<CloseableImage> closeableReference = c1889980zAn.LIZJ;
        if (closeableReference != null) {
            closeableReference.close();
        }
        c1889980zAn.LIZJ = null;
        ((ArrayList) c1889980zAn.LIZIZ).clear();
        DataSource<CloseableReference<CloseableImage>> dataSource = this.LJ;
        if (dataSource != null) {
            dataSource.close();
        }
        CloseableReference<CloseableImage> closeableReference2 = this.LJFF;
        if (closeableReference2 != null) {
            closeableReference2.close();
        }
    }

    public C1889960zAl(final String url, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = function0;
        this.LIZJ = 1L;
        this.LJI = new C1889980zAn();
        this.LJII = 1;
        this.LJIIIIZZ = 1;
        Fresco.getImagePipeline().fetchDecodedImage(ImageRequest.fromUri(url), this).subscribe(new DataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0zAm
            @Override // com.facebook.datasource.DataSubscriber
            public final void onProgressUpdate(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            }

            @Override // com.facebook.datasource.DataSubscriber
            public final void onCancellation(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                dataSource.close();
            }

            @Override // com.facebook.datasource.DataSubscriber
            public final void onFailure(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                dataSource.close();
            }

            @Override // com.facebook.datasource.DataSubscriber
            public final void onNewResult(DataSource<CloseableReference<CloseableImage>> dataSource) {
                CloseableAnimatedImage closeableAnimatedImage;
                CloseableAnimatedImage closeableAnimatedImage2;
                int frameCount;
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                if (!dataSource.isClosed() && dataSource.hasResult()) {
                    CloseableReference<CloseableImage> imageRef = dataSource.getResult();
                    CloseableImage closeableImage = null;
                    if (imageRef != null && CloseableReference.isValid(imageRef)) {
                        closeableImage = imageRef.get();
                    }
                    if ((closeableImage instanceof CloseableAnimatedImage) && (closeableAnimatedImage = (CloseableAnimatedImage) closeableImage) != null) {
                        AnimatedImage image = closeableAnimatedImage.getImage();
                        if (image == null) {
                            dataSource.close();
                            return;
                        }
                        this.LIZ.LJII = image.getWidth();
                        this.LIZ.LJIIIIZZ = image.getHeight();
                        C1889980zAn c1889980zAn = this.LIZ.LJI;
                        String label = url;
                        c1889980zAn.getClass();
                        Intrinsics.checkNotNullParameter(label, "label");
                        Intrinsics.checkNotNullParameter(imageRef, "imageRef");
                        CloseableReference<CloseableImage> closeableReferenceM680clone = imageRef.m680clone();
                        CloseableImage closeableImage2 = closeableReferenceM680clone.get();
                        if ((closeableImage2 instanceof CloseableAnimatedImage) && (closeableAnimatedImage2 = (CloseableAnimatedImage) closeableImage2) != null) {
                            AnimatedImage image2 = closeableAnimatedImage2.getImage();
                            if (image2 != null) {
                                frameCount = image2.getFrameCount();
                            } else {
                                frameCount = 0;
                            }
                            c1889980zAn.LIZ = frameCount;
                            int i = c1889980zAn.LIZ;
                            for (int i2 = 0; i2 < i; i2++) {
                                ((ArrayList) c1889980zAn.LIZIZ).add(new CacheKey(label, i2) { // from class: X.0L4x
                                    public final Uri LIZ;

                                    @Override // com.facebook.cache.common.CacheKey
                                    public final String getUriString() {
                                        String string = this.LIZ.toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        return string;
                                    }

                                    @Override // com.facebook.cache.common.CacheKey
                                    public final int hashCode() {
                                        Uri uri = this.LIZ;
                                        if (uri != null) {
                                            return uri.hashCode();
                                        }
                                        return 0;
                                    }

                                    @Override // com.facebook.cache.common.CacheKey
                                    public final boolean equals(Object obj) {
                                        if ((obj instanceof C541360L4x) && Intrinsics.areEqual(((C541360L4x) obj).LIZ, this.LIZ)) {
                                            return true;
                                        }
                                        return false;
                                    }

                                    @Override // com.facebook.cache.common.CacheKey
                                    public final boolean containsUri(Uri uri) {
                                        if (uri != null && Intrinsics.areEqual(uri.getScheme(), this.LIZ.getScheme()) && Intrinsics.areEqual(uri.getPath(), this.LIZ.getPath()) && Intrinsics.areEqual(uri.getQueryParameter("url"), this.LIZ.getQueryParameter("url"))) {
                                            return true;
                                        }
                                        return false;
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(label, "label");
                                        this.LIZ = new Uri.Builder().scheme("animation").path("frame-cache").appendQueryParameter("label", label).appendQueryParameter("index", String.valueOf(i2)).build();
                                    }
                                });
                            }
                        }
                        c1889980zAn.LIZJ = closeableReferenceM680clone;
                        this.LIZ.LJ = dataSource;
                        this.LIZ.LJFF = imageRef;
                        this.LIZ.LIZLLL = image.getFrameCount();
                        this.LIZ.LIZJ = image.getDuration();
                        this.LIZ.LIZIZ = true;
                        Function0<Unit> function02 = this.LIZ.LIZ;
                        if (function02 != null) {
                            function02.invoke();
                            return;
                        }
                        return;
                    }
                    dataSource.close();
                }
            }
        }, ExecutorsKt.asExecutor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
        this.LJIIIZ = new Rect();
        this.LJIIJ = new Rect();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.0wEQ, java.io.Closeable] */
    @Override // com.bytedance.common.ultra.danmaku.render.animation.IAnimationRender
    public final void render(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5) {
        boolean z;
        CloseableAnimatedImage closeableAnimatedImage;
        AnimatedImage image;
        CloseableStaticBitmap closeableStaticBitmap;
        Bitmap underlyingBitmap;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (!this.LIZIZ) {
            return;
        }
        int iIntValue4 = 1;
        if (i >= 0 && i < this.LIZLLL) {
            C1889980zAn c1889980zAn = this.LJI;
            if (i >= 0 && i < c1889980zAn.LIZ) {
                z = true;
            } else {
                z = false;
            }
            CloseableImage closeableImage = null;
            if (!z) {
                c1889980zAn.getClass();
                return;
            }
            Object obj = ((ArrayList) c1889980zAn.LIZIZ).get(i);
            CloseableReference closeableReferenceOf = Fresco.getImagePipeline().getBitmapMemoryCache().get(obj);
            if (closeableReferenceOf == null || !closeableReferenceOf.isValid()) {
                CloseableReference<CloseableImage> closeableReference = c1889980zAn.LIZJ;
                if (closeableReference != null && CloseableReference.isValid(closeableReference)) {
                    closeableImage = closeableReference.get();
                }
                if (!(closeableImage instanceof CloseableAnimatedImage) || (closeableAnimatedImage = (CloseableAnimatedImage) closeableImage) == null || (image = closeableAnimatedImage.getImage()) == null) {
                    return;
                }
                AnimatedImageFrame frame = image.getFrame(i);
                final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(frame.getWidth(), frame.getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                final QualityInfo FULL_QUALITY = ImmutableQualityInfo.FULL_QUALITY;
                Intrinsics.checkNotNullExpressionValue(FULL_QUALITY, "FULL_QUALITY");
                ?? r6 = new CloseableStaticBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, FULL_QUALITY) { // from class: X.0wEQ
                    public static final List<String> b = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"position_x", "position_y", "width", "height"});
                    public final Map<String, Object> a;

                    public final <T> T LIZ(String key) {
                        T t2;
                        Intrinsics.checkNotNullParameter(key, "key");
                        if (!b.contains(key) || (t2 = (T) ((LinkedHashMap) this.a).get(key)) == null) {
                            return null;
                        }
                        return t2;
                    }

                    {
                        ResourceReleaser resourceReleaser = new ResourceReleaser() { // from class: X.0wEL
                            @Override // com.facebook.common.references.ResourceReleaser
                            public final void release(Object obj2) {
                                Bitmap bitmap = (Bitmap) obj2;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                }
                            }
                        };
                        Intrinsics.checkNotNullParameter(resourceReleaser, "resourceReleaser");
                        Intrinsics.checkNotNullParameter(FULL_QUALITY, "qualityInfo");
                        this.a = new LinkedHashMap();
                    }

                    public final <E> void LIZIZ(String key, E e) {
                        Intrinsics.checkNotNullParameter(key, "key");
                        if (b.contains(key) && e != null) {
                            this.a.put(key, e);
                        }
                    }
                };
                try {
                    frame.renderFrame(frame.getWidth(), frame.getHeight(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    r6.LIZIZ("position_x", Integer.valueOf(frame.getXOffset()));
                    r6.LIZIZ("position_y", Integer.valueOf(frame.getYOffset()));
                    r6.LIZIZ("width", Integer.valueOf(frame.getWidth()));
                    r6.LIZIZ("height", Integer.valueOf(frame.getHeight()));
                    frame.dispose();
                    closeableReferenceOf = CloseableReference.of(r6);
                    Intrinsics.checkNotNullExpressionValue(closeableReferenceOf, "of(...)");
                    Fresco.getImagePipeline().getBitmapMemoryCache().cache(obj, closeableReferenceOf);
                } catch (Throwable th) {
                    frame.dispose();
                    throw th;
                }
            }
            Object obj2 = closeableReferenceOf.get();
            if ((obj2 instanceof CloseableStaticBitmap) && (closeableStaticBitmap = (CloseableStaticBitmap) obj2) != null && (underlyingBitmap = closeableStaticBitmap.getUnderlyingBitmap()) != null && (closeableStaticBitmap instanceof C1776910wEQ)) {
                C1776910wEQ c1776910wEQ = (C1776910wEQ) closeableStaticBitmap;
                Integer num = (Integer) c1776910wEQ.LIZ("position_x");
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer num2 = (Integer) c1776910wEQ.LIZ("position_y");
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                Integer num3 = (Integer) c1776910wEQ.LIZ("width");
                if (num3 != null) {
                    iIntValue3 = num3.intValue();
                } else {
                    iIntValue3 = 1;
                }
                Integer num4 = (Integer) c1776910wEQ.LIZ("height");
                if (num4 != null) {
                    iIntValue4 = num4.intValue();
                }
                this.LJIIIZ.set(0, 0, iIntValue3, iIntValue4);
                int i6 = i4 - i2;
                int i7 = i5 - i3;
                this.LJIIJ.set(((iIntValue * i6) / this.LJII) + i2, ((iIntValue2 * i7) / this.LJIIIIZZ) + i3, (((iIntValue + iIntValue3) * i6) / this.LJII) + i2, (((iIntValue2 + iIntValue4) * i7) / this.LJIIIIZZ) + i3);
                canvas.drawBitmap(underlyingBitmap, this.LJIIIZ, this.LJIIJ, paint);
            }
            closeableReferenceOf.close();
        }
    }
}
