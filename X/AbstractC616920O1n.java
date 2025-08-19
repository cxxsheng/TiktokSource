package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC616920O1n<V extends View, LP extends ViewGroup.LayoutParams> implements InterfaceC616950O1q<V>, InterfaceC616940O1p<LP, Object> {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final int LIZIZ;
    public final C0O1Z LIZJ;
    public final String LIZLLL;
    public final InterfaceC616940O1p<LP, Object> LJ;

    @Override // X.InterfaceC616940O1p
    public final void LIZIZ(Object obj, LP lp, List<? extends AbstractC616920O1n<?, LP>> allElements) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        Intrinsics.checkNotNullParameter(allElements, "allElements");
        this.LJ.LIZIZ(obj, lp, allElements);
    }

    @Override // X.InterfaceC616940O1p
    public final LP LIZJ(C0O1Z uiParam) {
        Intrinsics.checkNotNullParameter(uiParam, "uiParam");
        return (LP) this.LJ.LIZJ(uiParam);
    }

    public void LJ(V v) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.setVisibility(this.LIZJ.LJ);
        v.setAlpha(this.LIZJ.LIZLLL);
        v.setId(this.LIZIZ);
        SceneContextHookUtil.setViewInvokePoint(v, "com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewElement.onViewCreated()");
        v.setTag(R.id.haz, this.LIZ);
        v.setTag(R.id.hc8, this.LIZLLL);
    }

    public final V LIZLLL(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        V view = LIZ(context);
        LJ(view);
        if (z) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                final Resources resources = view.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                view.setForeground(new Drawable(resources) { // from class: X.0Wme
                    public static final /* synthetic */ int LJIIIIZZ = 0;
                    public final CharSequence LIZ;
                    public final TextPaint LIZIZ;
                    public final Paint LIZJ;
                    public final int LIZLLL;
                    public final int LJ;
                    public final int LJFF;
                    public final int LJI;
                    public final Rect LJII;

                    @Override // android.graphics.drawable.Drawable
                    public final int getIntrinsicHeight() {
                        return this.LJI;
                    }

                    @Override // android.graphics.drawable.Drawable
                    public final int getIntrinsicWidth() {
                        return this.LJFF;
                    }

                    @Override // android.graphics.drawable.Drawable
                    public final int getOpacity() {
                        return this.LIZIZ.getAlpha();
                    }

                    @Override // android.graphics.drawable.Drawable
                    public final void setAlpha(int i) {
                        this.LIZIZ.setAlpha(i);
                    }

                    @Override // android.graphics.drawable.Drawable
                    public final void setColorFilter(ColorFilter colorFilter) {
                        this.LIZIZ.setColorFilter(colorFilter);
                    }

                    @Override // android.graphics.drawable.Drawable
                    public final void draw(Canvas canvas) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        canvas.drawRect(this.LJII, this.LIZJ);
                        CharSequence charSequence = this.LIZ;
                        canvas.drawText(charSequence, 0, charSequence.length(), this.LIZLLL, (this.LJI - this.LIZIZ.getFontMetricsInt().descent) - this.LJ, this.LIZIZ);
                    }

                    {
                        Intrinsics.checkNotNullParameter(resources, "res");
                        this.LIZ = "DynamicView";
                        TextPaint textPaint = new TextPaint(1);
                        textPaint.setColor(-1);
                        textPaint.setTextAlign(Paint.Align.LEFT);
                        textPaint.setTextSize(TypedValue.applyDimension(1, 11.0f, resources.getDisplayMetrics()));
                        this.LIZIZ = textPaint;
                        Paint paint = new Paint(1);
                        paint.setColor(-1593857349);
                        this.LIZJ = paint;
                        this.LIZLLL = 8;
                        this.LJ = 4;
                        int iMeasureText = ((int) (textPaint.measureText((CharSequence) "DynamicView", 0, "DynamicView".length()) + 0.5f)) + 16;
                        this.LJFF = iMeasureText;
                        int i = (textPaint.getFontMetricsInt().bottom - textPaint.getFontMetricsInt().top) + 8;
                        this.LJI = i;
                        this.LJII = new Rect(0, 0, iMeasureText, i);
                    }
                });
            }
        }
        return view;
    }

    public AbstractC616920O1n(String uniqueId, int i, C0O1Z uiParam, String viewType, InterfaceC616940O1p<LP, Object> filler) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(uiParam, "uiParam");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(filler, "filler");
        this.LIZ = uniqueId;
        this.LIZIZ = i;
        this.LIZJ = uiParam;
        this.LIZLLL = viewType;
        this.LJ = filler;
    }
}
