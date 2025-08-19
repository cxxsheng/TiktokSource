package X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.videoprocess.watercompose.WaterMarkPositionConfig;
import com.ss.android.vesdk.VEWaterMarkPosition;
import java.io.File;

/* renamed from: X.0mJu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395910mJu implements InterfaceC1395990mK2 {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    @Override // X.InterfaceC1395990mK2
    public final void reset() {
    }

    @Override // X.InterfaceC1395990mK2
    public final WaterMarkPositionConfig LIZIZ() {
        float f = this.LIZIZ / 720.0f;
        int i = (int) (26.0f * f);
        int i2 = (int) (f * 28.0f);
        WaterMarkPositionConfig waterMarkPositionConfig = new WaterMarkPositionConfig();
        waterMarkPositionConfig.xOffset = i;
        waterMarkPositionConfig.yOffset = i2;
        waterMarkPositionConfig.position = VEWaterMarkPosition.BR;
        return waterMarkPositionConfig;
    }

    @Override // X.InterfaceC1395990mK2
    public final String[] LIZ(boolean z, C0TIK c0tik) {
        String uniqueId;
        boolean z2;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        float width;
        float width2;
        String strMd5Hex = DigestUtils.md5Hex(this.LIZ);
        if (TextUtils.isEmpty(c0tik.getUniqueId())) {
            uniqueId = c0tik.getShortId();
        } else {
            uniqueId = c0tik.getUniqueId();
        }
        if (TextUtils.isEmpty(uniqueId)) {
            C1G59.LJIIIZ(C530450KkS.LIZIZ, new IllegalArgumentException("userId is empty"));
            return null;
        }
        String string = C2317371Fga.LIZ.getString(R.string.__res_0x7f1107e7, uniqueId);
        String str = C1FEY.LJIIJJI;
        File file = new File(str);
        if (!file.exists() && !file.mkdirs()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.LIZIZ == 0 || this.LIZJ == 0) {
            return null;
        }
        if (!z2) {
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("provide error ");
            sb.append(z2);
            sb.append(" ");
            sb.append(this.LIZIZ);
            sb.append(" ");
            sb.append(this.LIZJ);
            C1G59.LJIIIZ(c530450KkS, new IllegalStateException(StringBuilderCache.release(sb)));
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(File.separator);
        sb2.append(strMd5Hex);
        sb2.append(".png");
        String strRelease = StringBuilderCache.release(sb2);
        C1392740mEn c1392740mEn = new C1392740mEn();
        int i = this.LIZIZ;
        Resources resources = C2317371Fga.LIZ.getResources();
        float f = i / (OpenOptimizeTakePhotoMaxW.OPTION_W * 1.0f);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(BitmapFactory.decodeResource(resources, R.drawable.__res_0x7f085cb6, null), (int) (208 * f), (int) (56 * f), true);
        if (TextUtils.isEmpty(string)) {
            c1392740mEn.LIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
        } else {
            TextPaint textPaint = new TextPaint();
            textPaint.setAntiAlias(true);
            textPaint.setTypeface(Typeface.DEFAULT_BOLD);
            textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f061afb));
            textPaint.setTextSize(22 * f);
            float f2 = 4.0f * f;
            textPaint.setShadowLayer(f2, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060967));
            float f3 = 6.0f * f;
            int iMeasureText = ((int) f3) + ((int) textPaint.measureText(string));
            if (iMeasureText >= bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth()) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iMeasureText, (int) (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight() + (f * 32.0f)), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                if (z) {
                    width2 = 0.0f;
                } else {
                    width2 = iMeasureText - bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth();
                }
                canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, width2, 0.0f, paint);
                canvas.drawText(string, 0.0f, (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight() + f2) - textPaint.ascent(), textPaint);
            } else {
                int width3 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth();
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width3, (int) (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight() + (f * 32.0f)), Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                Paint paint2 = new Paint();
                paint2.setAntiAlias(true);
                if (z) {
                    width = 0.0f;
                } else {
                    width = width3 - bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth();
                }
                canvas2.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, width, 0.0f, paint2);
                canvas2.drawText(string, (width3 - r5) - f3, (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight() + f2) - textPaint.ascent(), textPaint);
            }
            c1392740mEn.LIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        c1392740mEn.LIZIZ(strRelease);
        return new String[]{strRelease};
    }

    public C1395910mJu(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
