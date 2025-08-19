package Y;

import X.C1383500lzt;
import X.ViewOnClickListenerC1328430kZ4;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailFloatEntrancePresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class ATListenerS450S0200000_28 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS450S0200000_28(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final boolean onTouch$0(ATListenerS450S0200000_28 aTListenerS450S0200000_28, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 && (System.currentTimeMillis() - ((ViewOnClickListenerC1328430kZ4) aTListenerS450S0200000_28.l0).s < ((LongPressLayout) aTListenerS450S0200000_28.l1).getTimeInterval() || !((ViewOnClickListenerC1328430kZ4) aTListenerS450S0200000_28.l0).q)) {
                ViewOnClickListenerC1328430kZ4 viewOnClickListenerC1328430kZ4 = (ViewOnClickListenerC1328430kZ4) aTListenerS450S0200000_28.l0;
                Intrinsics.checkNotNull(view);
                viewOnClickListenerC1328430kZ4.onClick(view);
            }
            return true;
        }
        ((ViewOnClickListenerC1328430kZ4) aTListenerS450S0200000_28.l0).s = System.currentTimeMillis();
        return true;
    }

    public static final boolean onTouch$1(ATListenerS450S0200000_28 aTListenerS450S0200000_28, View view, MotionEvent motionEvent) throws Resources.NotFoundException {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(((View) aTListenerS450S0200000_28.l0).getContext(), R.anim.__res_0x7f0101ca);
                DuxButton duxButton = (DuxButton) aTListenerS450S0200000_28.l1;
                animationLoadAnimation.setInterpolator(new C1383500lzt());
                duxButton.startAnimation(animationLoadAnimation);
                return false;
            }
            return false;
        }
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(((View) aTListenerS450S0200000_28.l0).getContext(), R.anim.__res_0x7f0101c9);
        DuxButton duxButton2 = (DuxButton) aTListenerS450S0200000_28.l1;
        animationLoadAnimation2.setInterpolator(new C1383500lzt());
        duxButton2.startAnimation(animationLoadAnimation2);
        return false;
    }

    public static final boolean onTouch$2(ATListenerS450S0200000_28 aTListenerS450S0200000_28, View view, MotionEvent motionEvent) throws Resources.NotFoundException {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(((LearningBookDetailFloatEntrancePresenter) aTListenerS450S0200000_28.l0).getQContext().context(), R.anim.__res_0x7f0101ca);
                DuxButton duxButton = (DuxButton) aTListenerS450S0200000_28.l1;
                animationLoadAnimation.setInterpolator(new C1383500lzt());
                duxButton.startAnimation(animationLoadAnimation);
                return false;
            }
            return false;
        }
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(((LearningBookDetailFloatEntrancePresenter) aTListenerS450S0200000_28.l0).getQContext().context(), R.anim.__res_0x7f0101c9);
        DuxButton duxButton2 = (DuxButton) aTListenerS450S0200000_28.l1;
        animationLoadAnimation2.setInterpolator(new C1383500lzt());
        duxButton2.startAnimation(animationLoadAnimation2);
        return false;
    }
}
