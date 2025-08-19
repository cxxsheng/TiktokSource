package Y;

import X.AbstractC1820110xM6;
import X.C1866560yZ1;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerContainerFragment;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.AddKeyWordReplyActivity;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectShareDelegate;
import com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ATListenerS642S0100000_36 implements View.OnTouchListener {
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
            default:
                return false;
        }
    }

    public ATListenerS642S0100000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$0(ATListenerS642S0100000_36 aTListenerS642S0100000_36, View view, MotionEvent motionEvent) {
        return ((AbstractC1820110xM6) aTListenerS642S0100000_36.l0).n.onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$7(ATListenerS642S0100000_36 aTListenerS642S0100000_36, View view, MotionEvent motionEvent) {
        KeyboardUtils.dismissKeyboard(((ImBaseSearchActivity) aTListenerS642S0100000_36.l0).Z3());
        return false;
    }

    public static final boolean onTouch$3(ATListenerS642S0100000_36 aTListenerS642S0100000_36, View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        ((BaseSessionViewHolder) aTListenerS642S0100000_36.l0).t2(v, event);
        GestureDetector gestureDetectorP2 = ((BaseSessionViewHolder) aTListenerS642S0100000_36.l0).p2();
        if (gestureDetectorP2 != null) {
            gestureDetectorP2.onTouchEvent(event);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$5(ATListenerS642S0100000_36 aTListenerS642S0100000_36, View view, MotionEvent motionEvent) {
        Window window = ((RelationSelectShareDelegate) aTListenerS642S0100000_36.l0).a.getWindow();
        if (window != null && motionEvent != null && motionEvent.getAction() == 0) {
            window.setSoftInputMode(16);
        }
        return false;
    }

    public static final boolean onTouch$6(ATListenerS642S0100000_36 aTListenerS642S0100000_36, View view, MotionEvent motionEvent) {
        return ((GestureDetector) ((ImBaseSearchActivity) aTListenerS642S0100000_36.l0).s.getValue()).onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$8(ATListenerS642S0100000_36 aTListenerS642S0100000_36, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
            View view2 = (View) aTListenerS642S0100000_36.l0;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            c1866560yZ1.getClass();
            C1866560yZ1.LJ(x, y, view2);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$1(ATListenerS642S0100000_36 aTListenerS642S0100000_36, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0 && ((GroupManagerContainerFragment) aTListenerS642S0100000_36.l0).isOutOfBounds(motionEvent)) {
            ((GroupManagerContainerFragment) aTListenerS642S0100000_36.l0).handleBackPressedEvent(new KeyEvent(1, 4));
        }
        return true;
    }

    public static final boolean onTouch$2(ATListenerS642S0100000_36 aTListenerS642S0100000_36, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() != 1 && numValueOf.intValue() != 3) {
                if (numValueOf.intValue() == 0) {
                    ((ServiceTabListUI) aTListenerS642S0100000_36.l0).setBtnPressColor();
                    return false;
                }
                return false;
            }
            ((ServiceTabListUI) aTListenerS642S0100000_36.l0).restoreBtnColor();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$4(ATListenerS642S0100000_36 aTListenerS642S0100000_36, View view, MotionEvent motionEvent) {
        if (view.getId() == R.id.hhg) {
            AddKeyWordReplyActivity addKeyWordReplyActivity = (AddKeyWordReplyActivity) aTListenerS642S0100000_36.l0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(addKeyWordReplyActivity.X3());
            if (addKeyWordReplyActivity.X3().getLayout().getHeight() - ((addKeyWordReplyActivity.X3().getHeight() - addKeyWordReplyActivity.X3().getCompoundPaddingTop()) - addKeyWordReplyActivity.X3().getCompoundPaddingBottom()) > 0) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
                if (motionEvent.getAction() == 1) {
                    view.getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
        }
        return false;
    }
}
