package Y;

import X.C1326500kVx;
import X.C20140813kZ;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import com.ss.android.ugc.aweme.challenge.ui.header.ChallengeFilterBlock;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class ATListenerS444S0200000_4 implements View.OnTouchListener {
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
            default:
                return false;
        }
    }

    public ATListenerS444S0200000_4(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final boolean onTouch$0(ATListenerS444S0200000_4 aTListenerS444S0200000_4, View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!((PopupWindow) aTListenerS444S0200000_4.l0).isShowing()) {
            return false;
        }
        if (ChallengeFilterBlock.LIZLLL(event, ((ChallengeFilterBlock) aTListenerS444S0200000_4.l1).LIZIZ)) {
            View view = ((ChallengeFilterBlock) aTListenerS444S0200000_4.l1).LIZIZ;
            if (view != null) {
                view.onTouchEvent(event);
            }
            return true;
        }
        ChallengeFilterBlock challengeFilterBlock = (ChallengeFilterBlock) aTListenerS444S0200000_4.l1;
        View contentView = ((PopupWindow) aTListenerS444S0200000_4.l0).getContentView();
        challengeFilterBlock.getClass();
        if (ChallengeFilterBlock.LIZLLL(event, contentView)) {
            return false;
        }
        ChallengeFilterBlock challengeFilterBlock2 = (ChallengeFilterBlock) aTListenerS444S0200000_4.l1;
        PopupWindow popupWindow = (PopupWindow) aTListenerS444S0200000_4.l0;
        challengeFilterBlock2.getClass();
        View contentView2 = popupWindow.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView2, "getContentView(...)");
        challengeFilterBlock2.LIZ(contentView2, false);
        return false;
    }

    public static final boolean onTouch$1(ATListenerS444S0200000_4 aTListenerS444S0200000_4, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && ((int) (((C1326500kVx) aTListenerS444S0200000_4.l0).f - motionEvent.getRawX())) > ((C1326500kVx) aTListenerS444S0200000_4.l0).itemView.getWidth() / 10) {
                    C1326500kVx c1326500kVx = (C1326500kVx) aTListenerS444S0200000_4.l0;
                    if (!c1326500kVx.g) {
                        int height = c1326500kVx.itemView.getHeight();
                        int iAbs = Math.abs((int) motionEvent.getY());
                        if (1 <= iAbs && iAbs < height) {
                            C1326500kVx c1326500kVx2 = (C1326500kVx) aTListenerS444S0200000_4.l0;
                            c1326500kVx2.b.LIZJ((C20140813kZ) aTListenerS444S0200000_4.l1, c1326500kVx2);
                            ((C1326500kVx) aTListenerS444S0200000_4.l0).g = true;
                        }
                    }
                }
                return false;
            }
            ((C1326500kVx) aTListenerS444S0200000_4.l0).g = false;
            return false;
        }
        ((C1326500kVx) aTListenerS444S0200000_4.l0).f = motionEvent.getRawX();
        ((C1326500kVx) aTListenerS444S0200000_4.l0).g = false;
        return false;
    }
}
