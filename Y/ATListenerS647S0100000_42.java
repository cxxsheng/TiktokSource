package Y;

import X.C15VD;
import X.C15VL;
import X.C2244241Clv;
import X.CountDownTimerC20587615aR;
import X.InterfaceC20847716bI;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.livesdk.livecommerce.broadcast.bindcoupon.ui.ECBindCouponFragment;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.view.GroupAnnouncementDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAnnouncementFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.SelectableTextViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.creatorfeedback.basicpanel.CreatorFeedbackPanelViewHolder;
import com.ss.android.ugc.aweme.poi.photodraweeview.viewholder.PoiVideoVH;

/* loaded from: classes38.dex */
public class ATListenerS647S0100000_42 implements View.OnTouchListener {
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
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            case 8:
                return onTouch$8(this, view, motionEvent);
            case 9:
                return onTouch$9(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS647S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$1(ATListenerS647S0100000_42 aTListenerS647S0100000_42, View view, MotionEvent motionEvent) {
        ((C15VD) aTListenerS647S0100000_42.l0).f.getParent().requestDisallowInterceptTouchEvent(true);
        return false;
    }

    public static final boolean onTouch$2(ATListenerS647S0100000_42 aTListenerS647S0100000_42, View view, MotionEvent motionEvent) {
        ((C15VL) aTListenerS647S0100000_42.l0).g.getParent().requestDisallowInterceptTouchEvent(true);
        return false;
    }

    public static final boolean onTouch$3(ATListenerS647S0100000_42 aTListenerS647S0100000_42, View view, MotionEvent motionEvent) {
        InterfaceC20847716bI callback = ((C2244241Clv) aTListenerS647S0100000_42.l0).getCallback();
        if (callback != null) {
            callback.LLJI();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS647S0100000_42 aTListenerS647S0100000_42, View view, MotionEvent motionEvent) {
        ((ECBindCouponFragment) aTListenerS647S0100000_42.l0).mEditWrapper.setVisibility(0);
        ((ECBindCouponFragment) aTListenerS647S0100000_42.l0).mNoCouponHost.setVisibility(8);
        return false;
    }

    public static final boolean onTouch$4(ATListenerS647S0100000_42 aTListenerS647S0100000_42, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ((GroupAnnouncementDialog) aTListenerS647S0100000_42.l0).getSelectableTextViewModel().b.setValue(Boolean.TRUE);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$5(ATListenerS647S0100000_42 aTListenerS647S0100000_42, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            ((GroupAnnouncementDialog) aTListenerS647S0100000_42.l0).getSelectableTextViewModel().b.setValue(Boolean.TRUE);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$7(ATListenerS647S0100000_42 aTListenerS647S0100000_42, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            ((SelectableTextViewModel) ((GroupAnnouncementFragment) aTListenerS647S0100000_42.l0).f10611J.getValue()).b.setValue(Boolean.TRUE);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$6(ATListenerS647S0100000_42 aTListenerS647S0100000_42, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ((SelectableTextViewModel) ((GroupAnnouncementFragment) aTListenerS647S0100000_42.l0).f10611J.getValue()).b.setValue(Boolean.TRUE);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$8(ATListenerS647S0100000_42 aTListenerS647S0100000_42, View view, MotionEvent motionEvent) {
        CountDownTimerC20587615aR countDownTimerC20587615aR;
        if (view == null || motionEvent == null || ((CreatorFeedbackPanelViewHolder) aTListenerS647S0100000_42.l0).LIZIZ().onTouch(view, motionEvent)) {
            return true;
        }
        int action = motionEvent.getAction();
        if ((action == 1 || action == 3) && (countDownTimerC20587615aR = ((CreatorFeedbackPanelViewHolder) aTListenerS647S0100000_42.l0).LJJIIJ) != null) {
            countDownTimerC20587615aR.cancel();
        }
        return true;
    }

    public static final boolean onTouch$9(ATListenerS647S0100000_42 aTListenerS647S0100000_42, View view, MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (motionEvent.getActionMasked() == 0) {
                ((PoiVideoVH) aTListenerS647S0100000_42.l0).g.setDisallowInterceptTouchEvent(true);
            } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                ((PoiVideoVH) aTListenerS647S0100000_42.l0).g.setDisallowInterceptTouchEvent(false);
                return false;
            }
        }
        return false;
    }
}
