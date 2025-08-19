package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.social.util.ImageBitmapUtils;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L2e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C540650L2e {
    public static final Bitmap LIZ(Bitmap origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        C2317371Fga.LJIILJJIL.LIZ();
        int i = C2382801I9j.LIZ;
        C2317371Fga.LJIILJJIL.LIZ();
        Pair pair = new Pair(Integer.valueOf(i), Integer.valueOf(C2382801I9j.LIZIZ));
        Lazy lazy = ImageBitmapUtils.LIZ;
        int[] iArrLIZJ = ImageBitmapUtils.LIZJ(origin);
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iIntValue, iIntValue2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        float f = iIntValue2;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, iArrLIZJ, (float[]) null, Shader.TileMode.CLAMP));
        paint.setDither(true);
        canvas.drawRect(0.0f, 0.0f, iIntValue, f, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
