package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Picture;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.live.artist.render.RenderEntity;
import com.bytedance.live.zdanmaku.render.canvas.template.SnapType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rg0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1601810rg0<T, V extends View> implements InterfaceC1601690rfo<T> {
    public final V LIZ;
    public final InterfaceC1602100rgT LIZIZ;
    public final SnapType LIZJ;
    public final boolean LIZLLL;

    @Override // X.InterfaceC1601690rfo
    public final AbstractC1601750rfu LIZ() {
        Bitmap.Config config;
        LIZJ(this.LIZ);
        this.LIZ.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = this.LIZ.getMeasuredWidth();
        int measuredHeight = this.LIZ.getMeasuredHeight();
        this.LIZ.layout(0, 0, measuredWidth, measuredHeight);
        int i = C1602070rgQ.LIZ[this.LIZJ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                final Picture picture = new Picture();
                Canvas canvasBeginRecording = picture.beginRecording(measuredWidth, measuredHeight);
                Intrinsics.checkExpressionValueIsNotNull(canvasBeginRecording, "picture.beginRecording(width, height)");
                this.LIZ.draw(canvasBeginRecording);
                picture.endRecording();
                return new AbstractC1601750rfu(picture) { // from class: X.0rfx
                    public final Picture LIZLLL;

                    @Override // X.AbstractC1601660rfl
                    public final void LIZLLL() {
                    }

                    @Override // X.AbstractC1601740rft, X.AbstractC1601660rfl
                    public final void LJ() {
                        float width = this.LIZLLL.getWidth();
                        float height = this.LIZLLL.getHeight();
                        RenderEntity renderEntity = this.LIZ;
                        if (renderEntity == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("entity");
                        }
                        C1601790rfy c1601790rfy = renderEntity.LIZJ;
                        c1601790rfy.a = width;
                        c1601790rfy.b = height;
                    }

                    @Override // X.AbstractC1601660rfl
                    public final void LJFF() {
                        Canvas canvas = this.LIZJ;
                        if (canvas != null) {
                            canvas.save();
                            RenderEntity renderEntity = this.LIZ;
                            if (renderEntity == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("entity");
                            }
                            float f = renderEntity.LIZLLL.a;
                            RenderEntity renderEntity2 = this.LIZ;
                            if (renderEntity2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("entity");
                            }
                            canvas.translate(f, renderEntity2.LIZLLL.b);
                            this.LIZLLL.draw(canvas);
                            canvas.restore();
                        }
                    }

                    {
                        this.LIZLLL = picture;
                    }
                };
            }
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC1602100rgT interfaceC1602100rgT = this.LIZIZ;
        if (this.LIZ.isOpaque()) {
            config = Bitmap.Config.RGB_565;
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapLIZ = interfaceC1602100rgT.LIZ(measuredWidth, measuredHeight, config);
        this.LIZ.draw(new Canvas(bitmapLIZ));
        return new C1601770rfw(measuredWidth, measuredHeight, bitmapLIZ, this.LIZIZ, this.LIZLLL);
    }

    public static void LIZJ(View view) {
        view.forceLayout();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                Intrinsics.checkExpressionValueIsNotNull(childAt, "getChildAt(i)");
                LIZJ(childAt);
            }
        }
    }

    public /* synthetic */ AbstractC1601810rg0(View view, C1606990roM c1606990roM, SnapType snapType, int i) {
        this(view, c1606990roM, (i & 4) != 0 ? SnapType.Bitmap : snapType, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1601810rg0(View view, C1606990roM c1606990roM, SnapType snapType, boolean z) {
        this.LIZ = view;
        this.LIZIZ = c1606990roM;
        this.LIZJ = snapType;
        this.LIZLLL = z;
    }
}
