package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc;

/* renamed from: X.0Wor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838940Wor {
    public static Bitmap LIZ(MaskSrc maskSrc) {
        if (TextUtils.isEmpty(maskSrc.getText())) {
            return null;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setStyle(Paint.Style.FILL);
        if (maskSrc.isBold()) {
            textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        }
        if (maskSrc.getTextSize() <= 0) {
            maskSrc.setTextSize(36);
        }
        textPaint.setTextSize(maskSrc.getTextSize() * 0.6f);
        if (TextUtils.isEmpty(maskSrc.getTextColor())) {
            maskSrc.setTextColor("#FF000000");
        }
        textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(maskSrc.getTextColor()));
        Rect rect = new Rect();
        textPaint.getTextBounds(maskSrc.getText(), 0, maskSrc.getText().length(), rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        if (maskSrc.isFixSpecialSymbolHeight()) {
            Rect rect2 = new Rect();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(maskSrc.getText());
            sb.append("a");
            String strRelease = StringBuilderCache.release(sb);
            textPaint.getTextBounds(strRelease, 0, strRelease.length(), rect2);
            iHeight = Math.max(iHeight, rect2.height());
        }
        rect.set(0, 0, iWidth, iHeight);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iWidth, iHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.eraseColor(0);
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        int iCenterY = rect.centerY();
        int i = fontMetricsInt.bottom;
        canvas.drawText(maskSrc.getText(), rect.centerX(), (iCenterY + ((i - fontMetricsInt.top) / 2)) - i, textPaint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
