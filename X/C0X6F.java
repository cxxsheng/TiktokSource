package X;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;

/* renamed from: X.0X6F, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X6F {
    public View LIZ;
    public TextView LIZIZ;
    public TextView LIZJ;
    public View LIZLLL;
    public float LJ = -1000.0f;
    public float LJFF = -1000.0f;
    public ObjectAnimator LJI;
    public final /* synthetic */ TextStickerInputLayoutV3 LJII;

    public final void LIZ() {
        View view = this.LIZLLL;
        if (view != null && view.getX() != this.LJ) {
            ObjectAnimator objectAnimator = this.LJI;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", view.getX(), this.LJ);
            this.LJI = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(100L);
            }
            ObjectAnimator objectAnimator2 = this.LJI;
            if (objectAnimator2 != null) {
                objectAnimator2.start();
            }
        }
        TextView textView = this.LIZIZ;
        if (textView != null) {
            textView.getPaint().setFakeBoldText(true);
            textView.invalidate();
        }
        TextView textView2 = this.LIZJ;
        if (textView2 != null) {
            textView2.getPaint().setFakeBoldText(false);
            textView2.invalidate();
        }
    }

    public final void LIZIZ() {
        View view = this.LIZLLL;
        if (view != null && view.getX() != this.LJFF) {
            ObjectAnimator objectAnimator = this.LJI;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, view.getX(), this.LJFF);
            this.LJI = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(100L);
            }
            ObjectAnimator objectAnimator2 = this.LJI;
            if (objectAnimator2 != null) {
                objectAnimator2.start();
            }
        }
        TextView textView = this.LIZIZ;
        if (textView != null) {
            textView.getPaint().setFakeBoldText(false);
            textView.invalidate();
        }
        TextView textView2 = this.LIZJ;
        if (textView2 != null) {
            textView2.getPaint().setFakeBoldText(true);
            textView2.invalidate();
        }
    }

    public C0X6F(TextStickerInputLayoutV3 textStickerInputLayoutV3) {
        this.LJII = textStickerInputLayoutV3;
    }
}
