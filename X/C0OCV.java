package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OCV, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OCV extends Drawable {
    public final Context LIZ;
    public final String LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final Paint LJ;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = getBounds().right;
        int i2 = getBounds().bottom;
        this.LJ.setColor(PluginResourcesKt.color(this.LIZ, R.color.__res_0x7f061a2a));
        this.LJ.setAntiAlias(true);
        this.LJ.setTextSize(UIUtils.dip2Px(this.LIZ, this.LIZLLL));
        canvas.save();
        canvas.rotate(this.LIZJ);
        float fMeasureText = this.LJ.measureText(this.LIZIZ);
        int dp = DimensUtilKt.getDp(Float.valueOf(120.0f));
        if (dp > 0) {
            int i3 = 0;
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, i2, dp);
            if (progressionLastElement >= 0) {
                int i4 = 0;
                while (true) {
                    int i5 = i3 + 1;
                    int i6 = (int) ((-i) + ((i3 % 2) * fMeasureText));
                    int dp2 = (int) (DimensUtilKt.getDp(Float.valueOf(64.0f)) + fMeasureText);
                    if (dp2 > 0) {
                        int progressionLastElement2 = ProgressionUtilKt.getProgressionLastElement(i6, i, dp2);
                        if (i6 <= progressionLastElement2) {
                            while (true) {
                                canvas.drawText(this.LIZIZ, i6, i4, this.LJ);
                                if (i6 == progressionLastElement2) {
                                    break;
                                } else {
                                    i6 += dp2;
                                }
                            }
                        }
                        if (i4 == progressionLastElement) {
                            break;
                        }
                        i4 += dp;
                        i3 = i5;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Step must be positive, was: ");
                        sb.append(dp2);
                        sb.append('.');
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
            }
            canvas.restore();
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Step must be positive, was: ");
        sb2.append(dp);
        sb2.append('.');
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public C0OCV(Context context, String label) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(label, "label");
        this.LIZ = context;
        this.LIZIZ = label;
        this.LIZJ = -15.0f;
        this.LIZLLL = 12.0f;
        this.LJ = new Paint();
    }
}
