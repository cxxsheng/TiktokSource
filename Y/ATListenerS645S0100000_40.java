package Y;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.c2page.impl.dislike.LPPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui.TabLandGuideModule;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder;

/* loaded from: classes36.dex */
public class ATListenerS645S0100000_40 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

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

    public ATListenerS645S0100000_40(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$1(ATListenerS645S0100000_40 aTListenerS645S0100000_40, View view, MotionEvent motionEvent) {
        ((TabLandGuideModule) aTListenerS645S0100000_40.l0).nc1(false, null);
        return true;
    }

    public static final boolean onTouch$2(ATListenerS645S0100000_40 aTListenerS645S0100000_40, View view, MotionEvent motionEvent) {
        ((TabLandGuideVideoViewHolder) aTListenerS645S0100000_40.l0).LJLLILLLL(false, null);
        return true;
    }

    public static final boolean onTouch$0(ATListenerS645S0100000_40 aTListenerS645S0100000_40, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            ((Point) ((LPPresenter) aTListenerS645S0100000_40.l0).LJII.getValue()).x = (int) motionEvent.getRawX();
            ((Point) ((LPPresenter) aTListenerS645S0100000_40.l0).LJII.getValue()).y = (int) motionEvent.getRawY();
            return false;
        }
        return false;
    }
}
