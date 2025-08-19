package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixVideoCardUiStyleExperiment;
import com.ss.android.ugc.aweme.exp.SearchCustomImageCacheExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.ugc.aweme.VideoSharpInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865420XqT {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.isAd()) {
            return SearchAdDataUtils.INSTANCE.shouldQualityOptimization(AwemeRawAdExtensions.LIZIZ(aweme));
        }
        if (SearchMixVideoCardUiStyleExperiment.LIZLLL && !C21629519e6.LJJJIL(aweme) && !PadCommonServiceImpl.LIZJ().isPad()) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(Aweme aweme) {
        Video video;
        List<Integer> list;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            VideoSharpInfo videoSharpInfo = video.videoSharpInfo;
            List<Integer> list2 = null;
            if (videoSharpInfo != null) {
                list = videoSharpInfo.rectLeftUp;
                list2 = videoSharpInfo.rectRightDown;
            } else {
                list = null;
            }
            boolean zLIZJ = LIZJ(aweme);
            if (list != null && list.size() == 2 && list2 != null && list2.size() == 2 && zLIZJ) {
                return true;
            }
        }
        return false;
    }

    public static void LIZ(Activity activity, final Aweme aweme, UrlModel urlModel, final RemoteImageView remoteImageView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad, "load(...)");
        C1008210cEa.LIZ(lightenImageRequestBuilderLoad, SearchCustomImageCacheExp.LIZ());
        lightenImageRequestBuilderLoad.LIZLLL = activity;
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.093p
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                Video video;
                int width;
                float height;
                if (bitmap != null) {
                    Aweme aweme2 = aweme;
                    ImageView imageView = remoteImageView;
                    if (aweme2 != null && (video = aweme2.getVideo()) != null && (width = video.getWidth()) != 0) {
                        Video video2 = aweme2.getVideo();
                        if (video2 != null) {
                            height = video2.getHeight();
                        } else {
                            height = 0.0f;
                        }
                        float[] fArrLIZIZ = C865420XqT.LIZIZ(height / width, bitmap.getWidth(), bitmap.getHeight(), aweme2);
                        float f = 2;
                        int iAbs = (int) Math.abs(fArrLIZIZ[0] * f);
                        int iAbs2 = (int) Math.abs(f * fArrLIZIZ[1]);
                        int width2 = bitmap.getWidth() - iAbs;
                        int height2 = bitmap.getHeight() - iAbs2;
                        float f2 = fArrLIZIZ[0];
                        if (f2 < 0.0f && width2 > 0) {
                            bitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, iAbs, 0, width2, bitmap.getHeight());
                            Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
                        } else if (f2 > 0.0f && width2 > 0) {
                            bitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width2, bitmap.getHeight());
                            Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
                        } else {
                            float f3 = fArrLIZIZ[1];
                            if (f3 < 0.0f && height2 > 0) {
                                bitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, iAbs2, bitmap.getWidth(), height2);
                                Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
                            } else if (f3 > 0.0f && height2 > 0) {
                                bitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), height2);
                                Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
                            }
                        }
                        if (imageView != null) {
                            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            imageView.setImageBitmap(bitmap);
                        }
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static float[] LIZIZ(float r14, int r15, int r16, com.ss.android.ugc.aweme.feed.model.Aweme r17) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C865420XqT.LIZIZ(float, int, int, com.ss.android.ugc.aweme.feed.model.Aweme):float[]");
    }

    public static void LJ(float f, int i, int i2, KeepSurfaceTextureView keepSurfaceTextureView, Aweme aweme) {
        float f2;
        if (i2 > 0 && i > 0 && f > 0.0f) {
            float f3 = i2 / i;
            float f4 = 1.0f;
            if (f3 > f) {
                f4 = f3 / f;
                f2 = 1.0f;
            } else {
                f2 = f / f3;
            }
            int i3 = i / 2;
            int i4 = i2 / 2;
            float[] fArrLIZIZ = LIZIZ(f, i, i2, aweme);
            float f5 = fArrLIZIZ[0];
            float f6 = fArrLIZIZ[1];
            if (keepSurfaceTextureView != null) {
                Matrix matrix = new Matrix();
                matrix.setScale(f4, f2, i3, i4);
                matrix.postTranslate(f5, f6);
                keepSurfaceTextureView.setTransform(matrix);
            }
        }
    }
}
