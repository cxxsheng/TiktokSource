package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoRatioStyleExperiment;
import com.ss.android.ugc.aweme.exp.SearchCustomImageCacheExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865410XqS {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LJ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        boolean zLJJJIL = C21629519e6.LJJJIL(aweme);
        boolean zIsAd = aweme.isAd();
        if (zLJJJIL || zIsAd) {
            return false;
        }
        return true;
    }

    public static final String LIZLLL(float f) {
        if (LIZ(f, 0.75f)) {
            return "3d4";
        }
        if (f < 0.75f) {
            return "··3d4";
        }
        if (LIZ(f, 1.0f)) {
            return "1d1";
        }
        if (f < 1.0f) {
            return "3d4··1d1";
        }
        if (LIZ(f, 1.3333334f)) {
            return "4d3";
        }
        if (f < 1.3333334f) {
            return "1d1··4d3";
        }
        if (LIZ(f, 1.7777778f)) {
            return "16d9";
        }
        if (f < 1.7777778f) {
            return "4d3··16d9";
        }
        return "16d9··";
    }

    @JvmStatic
    public static final boolean LIZ(float f, float f2) {
        if (Math.abs(f - f2) < 0.01d) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final float LIZJ(int i, int i2, int i3) {
        float f = i / i2;
        if (i3 != 1 && i3 != 2) {
            if (i3 != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[calculateViewWdH] illegal expValue:");
                sb.append(i3);
                C1181120gjT.LIZJ("GeneralSearchVideoRatio", StringBuilderCache.release(sb), null);
                return 0.75f;
            }
            if (f <= 0.75f) {
                return 0.75f;
            }
            if (f < 1.3333334f) {
                return 1.0f;
            }
            return 1.7777778f;
        }
        if (f <= 0.75f) {
            return 0.75f;
        }
        if (f <= 1.0f) {
            return f;
        }
        return 1.7777778f;
    }

    @JvmStatic
    public static final boolean LIZIZ(Activity activity, Aweme aweme, UrlModel urlModel, final RemoteImageView remoteImageView) {
        final Video video;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!GeneralSearchVideoRatioStyleExperiment.LIZ()) {
            C1181120gjT.LIZLLL("GeneralSearchVideoRatio", "[bindCover ] return. exp disabled");
            return false;
        }
        final String strLIZ = C0YYD.LIZ(aweme);
        if (remoteImageView == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[bindCover ] return. coverView==null ");
            sb.append(strLIZ);
            C1181120gjT.LIZ("GeneralSearchVideoRatio", StringBuilderCache.release(sb));
            return false;
        }
        if (aweme != null && (video = aweme.getVideo()) != null) {
            if (!LJ(aweme)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[bindCover ] return. awemeIllegal ");
                sb2.append(strLIZ);
                C1181120gjT.LIZ("GeneralSearchVideoRatio", StringBuilderCache.release(sb2));
                return false;
            }
            remoteImageView.setBackground(null);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad, "load(...)");
            C1008210cEa.LIZ(lightenImageRequestBuilderLoad, SearchCustomImageCacheExp.LIZ());
            lightenImageRequestBuilderLoad.LIZLLL = activity;
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0XqR
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    int iLIZIZ;
                    ImageView.ScaleType scaleType;
                    if (bitmap == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[bindCover ] [onCompleted] return. bitmap == null ");
                        sb3.append(strLIZ);
                        C1181120gjT.LIZ("GeneralSearchVideoRatio", StringBuilderCache.release(sb3));
                        return;
                    }
                    int width = video.getWidth();
                    int height = video.getHeight();
                    if (GeneralSearchVideoRatioStyleExperiment.LIZ()) {
                        iLIZIZ = GeneralSearchVideoRatioStyleExperiment.LIZIZ();
                    } else {
                        iLIZIZ = 0;
                    }
                    float fLIZJ = C865410XqS.LIZJ(width, height, iLIZIZ);
                    float f = width / height;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[bindCover ] videoWdH:");
                    sb4.append(C865410XqS.LIZLLL(f));
                    sb4.append(" videoW:");
                    sb4.append(width);
                    sb4.append(" videoH:");
                    sb4.append(height);
                    sb4.append(" bitmapWdH:");
                    sb4.append(C865410XqS.LIZLLL(bitmap.getWidth() / bitmap.getHeight()));
                    sb4.append(" bitmapW:");
                    sb4.append(bitmap.getWidth());
                    sb4.append(" bitmapH:");
                    sb4.append(bitmap.getHeight());
                    sb4.append(" viewWdH:");
                    sb4.append(C865410XqS.LIZLLL(fLIZJ));
                    sb4.append(" viewW:");
                    sb4.append(remoteImageView.getWidth());
                    sb4.append(" viewH:");
                    sb4.append(remoteImageView.getHeight());
                    sb4.append(' ');
                    sb4.append(strLIZ);
                    C1181120gjT.LIZ("GeneralSearchVideoRatio", StringBuilderCache.release(sb4));
                    ImageView imageView = remoteImageView;
                    if (C865410XqS.LIZ(fLIZJ, 1.7777778f) && f < 1.7777778f) {
                        scaleType = ImageView.ScaleType.FIT_CENTER;
                    } else {
                        scaleType = ImageView.ScaleType.CENTER_CROP;
                    }
                    imageView.setScaleType(scaleType);
                    remoteImageView.setImageBitmap(bitmap);
                }
            });
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[bindCover ] return. video==null ");
        sb3.append(strLIZ);
        C1181120gjT.LIZ("GeneralSearchVideoRatio", StringBuilderCache.release(sb3));
        return false;
    }

    @JvmStatic
    public static final boolean LJFF(float f, int i, int i2, KeepSurfaceTextureView keepSurfaceTextureView, Aweme aweme) {
        Video video;
        View view;
        float f2;
        float f3;
        if (!GeneralSearchVideoRatioStyleExperiment.LIZ()) {
            C1181120gjT.LIZLLL("GeneralSearchVideoRatio", "[updateTTVs] return. exp disabled");
            return false;
        }
        String strLIZ = C0YYD.LIZ(aweme);
        if (keepSurfaceTextureView == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[updateTTVs] return. textureView==null ");
            sb.append(strLIZ);
            C1181120gjT.LIZ("GeneralSearchVideoRatio", StringBuilderCache.release(sb));
            return false;
        }
        if (aweme != null && (video = aweme.getVideo()) != null) {
            if (!LJ(aweme)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[updateTTVs] return. awemeIllegal ");
                sb2.append(strLIZ);
                C1181120gjT.LIZ("GeneralSearchVideoRatio", StringBuilderCache.release(sb2));
                return false;
            }
            if (i > 0 && i2 > 0 && f > 0.0f) {
                float f4 = 1;
                float f5 = f4 / f;
                float f6 = i2;
                float f7 = i;
                float f8 = f6 / f7;
                float f9 = f4 / f8;
                Object parent = keepSurfaceTextureView.getParent();
                if (parent instanceof ViewGroup) {
                    view = (View) parent;
                } else {
                    view = null;
                }
                if (LIZ(f9, 1.7777778f)) {
                    f3 = f8 / f;
                    if (view != null) {
                        view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                    }
                } else {
                    if (view != null) {
                        view.setBackground(null);
                    }
                    if (f8 > f) {
                        f3 = f8 / f;
                    } else {
                        f2 = f / f8;
                        f3 = 1.0f;
                        Matrix matrix = new Matrix();
                        matrix.setScale(f3, f2, f7 / 2.0f, f6 / 2.0f);
                        keepSurfaceTextureView.setTransform(matrix);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[updateTTVs] viewWdH:");
                        sb3.append(LIZLLL(f9));
                        sb3.append(" viewW:");
                        sb3.append(i);
                        sb3.append(" viewH:");
                        sb3.append(i2);
                        sb3.append(" videoWdH:");
                        sb3.append(LIZLLL(f5));
                        sb3.append(" videoW:");
                        sb3.append(video.getWidth());
                        sb3.append(" videoH:");
                        sb3.append(video.getHeight());
                        sb3.append(" scaleX:");
                        sb3.append(f3);
                        sb3.append(" scaleY:");
                        sb3.append(f2);
                        sb3.append(' ');
                        sb3.append(strLIZ);
                        C1181120gjT.LIZ("GeneralSearchVideoRatio", StringBuilderCache.release(sb3));
                        return true;
                    }
                }
                f2 = 1.0f;
                Matrix matrix2 = new Matrix();
                matrix2.setScale(f3, f2, f7 / 2.0f, f6 / 2.0f);
                keepSurfaceTextureView.setTransform(matrix2);
                StringBuilder sb32 = StringBuilderCache.get();
                sb32.append("[updateTTVs] viewWdH:");
                sb32.append(LIZLLL(f9));
                sb32.append(" viewW:");
                sb32.append(i);
                sb32.append(" viewH:");
                sb32.append(i2);
                sb32.append(" videoWdH:");
                sb32.append(LIZLLL(f5));
                sb32.append(" videoW:");
                sb32.append(video.getWidth());
                sb32.append(" videoH:");
                sb32.append(video.getHeight());
                sb32.append(" scaleX:");
                sb32.append(f3);
                sb32.append(" scaleY:");
                sb32.append(f2);
                sb32.append(' ');
                sb32.append(strLIZ);
                C1181120gjT.LIZ("GeneralSearchVideoRatio", StringBuilderCache.release(sb32));
                return true;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[updateTTVs] return. viewW:");
            sb4.append(i);
            sb4.append(" viewH:");
            sb4.append(i2);
            sb4.append(" videoHdW:");
            sb4.append(f);
            sb4.append(' ');
            sb4.append(strLIZ);
            C1181120gjT.LIZ("GeneralSearchVideoRatio", StringBuilderCache.release(sb4));
            return false;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("[updateTTVs] return. video==null ");
        sb5.append(strLIZ);
        C1181120gjT.LIZ("GeneralSearchVideoRatio", StringBuilderCache.release(sb5));
        return false;
    }
}
