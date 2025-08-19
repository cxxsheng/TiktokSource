package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextPaint;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.049z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10952049z {
    public static final /* synthetic */ int LIZ = 0;

    public static Bitmap LIZ(Bitmap bitmap, String str) {
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Canvas canvas = new Canvas(bitmapCopy);
        TextPaint textPaint = new TextPaint();
        textPaint.setFilterBitmap(true);
        textPaint.setTextSize(UIUtils.dip2Px(UGFileUtilsKt.getContext(), 12.0f));
        float f = 2;
        float width = (bitmapCopy.getWidth() / 2.0f) - (textPaint.measureText(str) / f);
        float height = (bitmapCopy.getHeight() / 2.0f) - ((textPaint.descent() + textPaint.ascent()) / f);
        textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(UGFileUtilsKt.getContext().getResources(), R.color.ConstTextInverse));
        canvas.drawText(str, width, height, textPaint);
        Intrinsics.checkNotNull(bitmapCopy);
        return bitmapCopy;
    }
}
