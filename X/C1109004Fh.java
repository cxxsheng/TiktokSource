package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.04Fh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1109004Fh extends Drawable {
    public final Paint LIZ = new Paint();

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.LIZ.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.LIZ.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        canvas.drawColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF"));
        Context topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            topActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        Drawable drawable = ContextCompat.getDrawable(topActivity, R.drawable.__res_0x7f0844b0);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (drawable != null) {
            int i = iRoundToInt / 2;
            drawable.setBounds(new Rect((getBounds().width() / 2) - i, (getBounds().height() / 2) - i, (getBounds().width() / 2) + i, (getBounds().height() / 2) + i));
            drawable.draw(canvas);
        }
    }
}
