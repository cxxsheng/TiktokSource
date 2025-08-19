package Y;

import X.C1555720qTf;
import X.C1555810qTo;
import X.C1555950qU2;
import X.C1556000qU7;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.commercialize.views.AdBottomSheetContainer;
import com.ss.android.ugc.aweme.commercialize.views.popupwebpage.AdPopUpWebBottomSheetContainer;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;

/* loaded from: classes26.dex */
public class ATListenerS637S0100000_31 implements View.OnTouchListener {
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
            default:
                return false;
        }
    }

    public ATListenerS637S0100000_31(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$2(ATListenerS637S0100000_31 aTListenerS637S0100000_31, View view, MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        ((C1555720qTf) aTListenerS637S0100000_31.l0).getActionMode().LIZJ(motionEvent);
        return false;
    }

    public static final boolean onTouch$0(ATListenerS637S0100000_31 aTListenerS637S0100000_31, View view, MotionEvent motionEvent) {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior;
        if (motionEvent == null || motionEvent.getAction() != 0 || ((bottomSheetBehavior = ((C1556000qU7) aTListenerS637S0100000_31.l0).j) != null && bottomSheetBehavior.getState() == 4)) {
            return false;
        }
        ((C1556000qU7) aTListenerS637S0100000_31.l0).getMBottomSheet().setTouchable(false);
        return false;
    }

    public static final boolean onTouch$1(ATListenerS637S0100000_31 aTListenerS637S0100000_31, View view, MotionEvent motionEvent) {
        boolean zOnTouchEvent = ((C1555950qU2) aTListenerS637S0100000_31.l0).z.onTouchEvent(motionEvent);
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && !zOnTouchEvent) {
            AdBottomSheetContainer mBottomSheet = ((C1555950qU2) aTListenerS637S0100000_31.l0).getMBottomSheet();
            SSWebView webView = ((C1555950qU2) aTListenerS637S0100000_31.l0).getMBulletWebView().getWebView();
            boolean z = false;
            if (webView == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(webView) <= 0) {
                z = true;
            }
            mBottomSheet.setHideable(z);
        }
        return true;
    }

    public static final boolean onTouch$3(ATListenerS637S0100000_31 aTListenerS637S0100000_31, View view, MotionEvent motionEvent) {
        AwemeRawAd awemeRawAd;
        if (motionEvent == null) {
            return false;
        }
        ((C1555720qTf) aTListenerS637S0100000_31.l0).getActionMode().LIZJ(motionEvent);
        if (motionEvent.getAction() == 0) {
            C1555720qTf c1555720qTf = (C1555720qTf) aTListenerS637S0100000_31.l0;
            c1555720qTf.d = true;
            C1555810qTo params = c1555720qTf.getParams();
            if (params == null || (awemeRawAd = params.LJ) == null || awemeRawAd.getMaskAutoShowWebType() <= 0) {
                AdPopUpWebBottomSheetContainer.e = false;
                return false;
            }
        }
        return false;
    }

    public static final boolean onTouch$4(ATListenerS637S0100000_31 aTListenerS637S0100000_31, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                ((C1556000qU7) aTListenerS637S0100000_31.l0).getMBottomSheet().setHideable(true);
                ((C1556000qU7) aTListenerS637S0100000_31.l0).getMBottomSheet().setTouchFilterBar(true);
                return false;
            }
            if (numValueOf.intValue() == 2) {
                ((C1556000qU7) aTListenerS637S0100000_31.l0).getMBottomSheet().setTouchFilterBar(true);
                return false;
            }
        }
        ((C1556000qU7) aTListenerS637S0100000_31.l0).getMBottomSheet().setTouchFilterBar(false);
        return false;
    }
}
