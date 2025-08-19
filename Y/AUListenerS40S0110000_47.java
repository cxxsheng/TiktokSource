package Y;

import X.AbstractC2232381CIv;
import X.AbstractC2232391CIw;
import android.animation.ValueAnimator;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import com.dragon.reader.lib.marking.MarkingHelper;
import com.dragon.reader.lib.pager.AbsFrameController;
import com.dragon.reader.lib.pager.FramePager;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.util.ReaderUtils;

/* loaded from: classes43.dex */
public class AUListenerS40S0110000_47 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS40S0110000_47 aUListenerS40S0110000_47, ValueAnimator valueAnimator) {
        AbstractC2232391CIw abstractC2232391CIw = (AbstractC2232391CIw) aUListenerS40S0110000_47.l0;
        boolean z = aUListenerS40S0110000_47.z1;
        abstractC2232391CIw.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (z) {
            fFloatValue = 1.0f - fFloatValue;
        }
        if (abstractC2232391CIw.g != null && abstractC2232391CIw.h != null && !abstractC2232391CIw.j.isEmpty()) {
            Rect rectEvaluate = abstractC2232391CIw.k.evaluate(fFloatValue, abstractC2232391CIw.g, abstractC2232391CIw.j);
            Rect rectEvaluate2 = abstractC2232391CIw.l.evaluate(fFloatValue, abstractC2232391CIw.h, abstractC2232391CIw.j);
            float f = abstractC2232391CIw.i * (1.0f - fFloatValue);
            if (rectEvaluate.equals(abstractC2232391CIw.j) && rectEvaluate2.equals(abstractC2232391CIw.j) && f == 0.0f) {
                abstractC2232391CIw.d = false;
                abstractC2232391CIw.e = false;
                abstractC2232391CIw.f = false;
                return;
            }
            abstractC2232391CIw.a.set(rectEvaluate);
            if (f > 0.0f) {
                abstractC2232391CIw.b.rewind();
                abstractC2232391CIw.b.addRoundRect(abstractC2232391CIw.a, f, f, Path.Direction.CCW);
                abstractC2232391CIw.e = true;
            } else {
                abstractC2232391CIw.d = true;
            }
            abstractC2232391CIw.c.set(rectEvaluate2);
            abstractC2232391CIw.f = !abstractC2232391CIw.c.equals(abstractC2232391CIw.a);
            abstractC2232391CIw.invalidate();
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS40S0110000_47 aUListenerS40S0110000_47, ValueAnimator valueAnimator) {
        AbsFrameController controller = ((MarkingHelper) aUListenerS40S0110000_47.l0).LIZLLL.getController();
        if (controller != null && controller.isClientAvailable()) {
            MarkingHelper markingHelper = (MarkingHelper) aUListenerS40S0110000_47.l0;
            if (markingHelper.LJIIJJI == 2) {
                markingHelper.LJIIIZ.set(markingHelper.LJIIJ);
                IDragonPage currentPageData = controller.getCurrentPageData();
                View currentView = controller.getCurrentView();
                if (aUListenerS40S0110000_47.z1) {
                    if (currentView.getTop() <= 0) {
                        currentPageData = controller.getNextPageData();
                    }
                } else if (currentView.getTop() >= 0) {
                    currentPageData = controller.getPreviousPageData();
                }
                if (currentPageData == null) {
                    ((MarkingHelper) aUListenerS40S0110000_47.l0).LJIJ();
                    return;
                }
                MarkingHelper markingHelper2 = (MarkingHelper) aUListenerS40S0110000_47.l0;
                MarkingHelper.OnSelectionListener onSelectionListener = markingHelper2.LJIIZILJ;
                if (onSelectionListener != null && !onSelectionListener.canScroll(markingHelper2.LJIILLIIL, controller.getCurrentPageData(), currentPageData)) {
                    ((MarkingHelper) aUListenerS40S0110000_47.l0).LJIJ();
                    return;
                }
                MarkingHelper markingHelper3 = (MarkingHelper) aUListenerS40S0110000_47.l0;
                markingHelper3.LIZLLL(currentPageData, markingHelper3.LJIIIZ);
                int iDp2px = ReaderUtils.dp2px(((MarkingHelper) aUListenerS40S0110000_47.l0).LIZLLL.getContext(), 3);
                FramePager framePager = ((MarkingHelper) aUListenerS40S0110000_47.l0).LIZLLL;
                if (aUListenerS40S0110000_47.z1) {
                    iDp2px = -iDp2px;
                }
                framePager.readerTurnPageDelegate.LJII(iDp2px);
                return;
            }
        }
        ((MarkingHelper) aUListenerS40S0110000_47.l0).LJIJ();
    }

    public static final void onAnimationUpdate$2(AUListenerS40S0110000_47 aUListenerS40S0110000_47, ValueAnimator valueAnimator) {
        AbstractC2232381CIv abstractC2232381CIv = (AbstractC2232381CIv) aUListenerS40S0110000_47.l0;
        boolean z = aUListenerS40S0110000_47.z1;
        abstractC2232381CIv.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (z) {
            fFloatValue = 1.0f - fFloatValue;
        }
        if (abstractC2232381CIv.g != null && abstractC2232381CIv.h != null && !abstractC2232381CIv.j.isEmpty()) {
            Rect rectEvaluate = abstractC2232381CIv.k.evaluate(fFloatValue, abstractC2232381CIv.g, abstractC2232381CIv.j);
            Rect rectEvaluate2 = abstractC2232381CIv.l.evaluate(fFloatValue, abstractC2232381CIv.h, abstractC2232381CIv.j);
            float f = abstractC2232381CIv.i * (1.0f - fFloatValue);
            if (rectEvaluate.equals(abstractC2232381CIv.j) && rectEvaluate2.equals(abstractC2232381CIv.j) && f == 0.0f) {
                abstractC2232381CIv.d = false;
                abstractC2232381CIv.e = false;
                abstractC2232381CIv.f = false;
                return;
            }
            abstractC2232381CIv.a.set(rectEvaluate);
            if (f > 0.0f) {
                abstractC2232381CIv.b.rewind();
                abstractC2232381CIv.b.addRoundRect(abstractC2232381CIv.a, f, f, Path.Direction.CCW);
                abstractC2232381CIv.e = true;
            } else {
                abstractC2232381CIv.d = true;
            }
            abstractC2232381CIv.c.set(rectEvaluate2);
            abstractC2232381CIv.f = !abstractC2232381CIv.c.equals(abstractC2232381CIv.a);
            abstractC2232381CIv.invalidate();
        }
    }

    public AUListenerS40S0110000_47(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
