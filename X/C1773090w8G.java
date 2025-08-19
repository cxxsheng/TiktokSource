package X;

import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w8G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773090w8G {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("moment_camera_frame", 1);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    static {
        new AtomicBoolean(false);
    }

    public static void LIZ(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        String string = LIZ.getString("now_preview_frame_path", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("read frame path=");
        sb.append(string);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(string, "also(...)");
        ColorDrawable colorDrawable = new ColorDrawable(-14540254);
        if (string.length() > 0) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new File(string));
            lightenImageRequestBuilderLoad.intoImageView(imageView);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
            lightenImageRequestBuilderLoad.LJIJJ = colorDrawable;
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        imageView.setImageDrawable(colorDrawable);
    }
}
