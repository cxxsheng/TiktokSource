package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;

/* renamed from: X.0fdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138830fdG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view, String str) {
        ImageView imageView;
        if (view != null && (view instanceof ImageView) && (imageView = (ImageView) view) != null) {
            int rightTopLuckyBagResource = GoldBoosterDowngradeImpl.LIZ().getRightTopLuckyBagResource();
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(rightTopLuckyBagResource);
                return;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
            ScaleType scaleType = ScaleType.FIT_XY;
            lightenImageRequestBuilderLoad.actualImageScaleType(scaleType);
            lightenImageRequestBuilderLoad.LJIJI = rightTopLuckyBagResource;
            lightenImageRequestBuilderLoad.LJIJJLI = scaleType;
            lightenImageRequestBuilderLoad.intoImageView(imageView);
            lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0fdH
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onRelease(Uri uri) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onStart(Uri uri, View view2) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view2, Throwable th) {
                    String message;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("skyChange onFailed:");
                    sb.append(uri);
                    sb.append(" view:");
                    sb.append(view2);
                    sb.append(" throwable:");
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    C779860Ubl.LIZ("SkyChangeHelper", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("skyChange onComplete:");
                    sb.append(uri);
                    sb.append(" view:");
                    sb.append(view2);
                    sb.append(" imageInfo:");
                    sb.append(imageInfo);
                    C779860Ubl.LIZ("SkyChangeHelper", StringBuilderCache.release(sb));
                }
            });
        }
    }
}
