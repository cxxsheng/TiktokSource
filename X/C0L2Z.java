package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.bytedance.lighten.core.listener.IBitmapFactory;
import com.bytedance.lighten.core.listener.ITransform;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L2Z, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L2Z implements ITransform {
    public final float LIZ;
    public final float LIZIZ;

    @Override // com.bytedance.lighten.core.listener.ITransform
    public final String getKey() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lpp_icon_hollow_transform_");
        sb.append(this.LIZ);
        sb.append('_');
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C0L2Z(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }

    @Override // com.bytedance.lighten.core.listener.ITransform
    public final BitmapSupplier transform(Bitmap bitmap, IBitmapFactory iBitmapFactory) {
        if (bitmap == null || iBitmapFactory == null) {
            return null;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Paint paint = new Paint();
        float height = bitmap.getHeight() * (this.LIZIZ / this.LIZ);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF2 = new RectF(bitmap.getWidth() - height, bitmap.getHeight() - height, bitmap.getWidth(), bitmap.getHeight());
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-1);
        canvas.drawRect(rectF, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), rect, paint);
        paint.setColor(0);
        canvas.drawRoundRect(rectF2, height, height, paint);
        return iBitmapFactory.createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
    }
}
