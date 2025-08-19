package Y;

import X.C1024530ceu;
import X.C984700bcf;
import X.InterfaceC980900bWX;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.bytedance.locallife.aweme.groupon.bizmodule.gesture.NearbyC2GestureView;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.hlightlightdialog.NearbyHighlightStyleDialog;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.panel.LifeMallTopToolsPanel;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.NearbyTabPopupMenu;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupCloseType;
import com.ss.android.ugc.aweme.discover.helper.ViewPagerSwitchHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class ATListenerS629S0100000_23 implements View.OnTouchListener {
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
            default:
                return false;
        }
    }

    public ATListenerS629S0100000_23(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$1(ATListenerS629S0100000_23 aTListenerS629S0100000_23, View view, MotionEvent motionEvent) {
        ((NearbyHighlightStyleDialog) aTListenerS629S0100000_23.l0).dismiss();
        return false;
    }

    public static final boolean onTouch$5(ATListenerS629S0100000_23 aTListenerS629S0100000_23, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((C1024530ceu) aTListenerS629S0100000_23.l0).V(true);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS629S0100000_23 aTListenerS629S0100000_23, View view, MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getAction() != 4) {
            return false;
        }
        LifeMallTopToolsPanel lifeMallTopToolsPanel = (LifeMallTopToolsPanel) aTListenerS629S0100000_23.l0;
        if (lifeMallTopToolsPanel.isClickArea(motionEvent, lifeMallTopToolsPanel.targetOnScreen)) {
            return true;
        }
        ((LifeMallTopToolsPanel) aTListenerS629S0100000_23.l0).close(false);
        return true;
    }

    public static final boolean onTouch$3(ATListenerS629S0100000_23 aTListenerS629S0100000_23, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && view.getVisibility() == 0 && view.getAlpha() >= 1.0f && ((NearbyTabPopupMenu) aTListenerS629S0100000_23.l0).LJIIJJI()) {
            ((NearbyTabPopupMenu) aTListenerS629S0100000_23.l0).LIZ(NearbyTabPopupCloseType.PANEL_OUTER, true);
            return true;
        }
        return false;
    }

    public static final boolean onTouch$4(final ATListenerS629S0100000_23 aTListenerS629S0100000_23, View view, MotionEvent motionEvent) {
        if (!((ViewPagerSwitchHelper) aTListenerS629S0100000_23.l0).mEnableAutoScroll) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 2) {
            ((ViewPagerSwitchHelper) aTListenerS629S0100000_23.l0).stopAutoSwitch();
        } else if (action == 1) {
            ((ViewPagerSwitchHelper) aTListenerS629S0100000_23.l0).mHandler.postDelayed(new Runnable() { // from class: X.0cWR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((ViewPagerSwitchHelper) this.a.l0).startAutoSwitch();
                }
            }, 2000L);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS629S0100000_23 aTListenerS629S0100000_23, View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - ((NearbyC2GestureView) aTListenerS629S0100000_23.l0).LJIJI;
            float x = event.getX();
            float y = event.getY();
            NearbyC2GestureView nearbyC2GestureView = (NearbyC2GestureView) aTListenerS629S0100000_23.l0;
            float f = x - nearbyC2GestureView.LJIJJ;
            float f2 = y - nearbyC2GestureView.LJIJJLI;
            double dSqrt = Math.sqrt((f * f) + (f2 * f2));
            if (jCurrentTimeMillis < ViewConfiguration.getLongPressTimeout()) {
                final NearbyC2GestureView nearbyC2GestureView2 = (NearbyC2GestureView) aTListenerS629S0100000_23.l0;
                if (dSqrt < nearbyC2GestureView2.LJIL) {
                    InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(nearbyC2GestureView2.LIZ);
                    if (interfaceC980900bWXLIZ != null) {
                        interfaceC980900bWXLIZ.TO0(1, true, 0, 0);
                    }
                    TimonTransmit.android_view_View_postDelayed(nearbyC2GestureView2.LIZIZ, new Runnable() { // from class: X.0bm8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            nearbyC2GestureView2.LIZIZ();
                            nearbyC2GestureView2.LIZ(6);
                        }
                    }, 300L);
                    return true;
                }
            }
            ((NearbyC2GestureView) aTListenerS629S0100000_23.l0).LIZ(1);
            ((NearbyC2GestureView) aTListenerS629S0100000_23.l0).LIZIZ();
            return true;
        }
        NearbyC2GestureView nearbyC2GestureView3 = (NearbyC2GestureView) aTListenerS629S0100000_23.l0;
        nearbyC2GestureView3.LJIJ = true;
        nearbyC2GestureView3.LJIJI = System.currentTimeMillis();
        ((NearbyC2GestureView) aTListenerS629S0100000_23.l0).LJIJJ = event.getX();
        ((NearbyC2GestureView) aTListenerS629S0100000_23.l0).LJIJJLI = event.getY();
        return true;
    }
}
