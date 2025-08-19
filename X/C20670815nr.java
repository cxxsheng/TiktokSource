package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15nr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20670815nr {
    public static final int LIZ(String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        if (Intrinsics.areEqual(channelKey, "weixin") || !Intrinsics.areEqual(channelKey, "qq")) {
            return R.drawable.__res_0x7f085a35;
        }
        return R.drawable.__res_0x7f085a14;
    }

    public static final Bitmap LIZIZ(int i, View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(v.getWidth(), i, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        canvas.drawColor(-1);
        v.draw(canvas);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
