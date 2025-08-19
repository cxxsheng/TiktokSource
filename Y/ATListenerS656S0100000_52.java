package Y;

import X.C08M3;
import X.C1H2B;
import X.C2381221I3h;
import android.app.Activity;
import android.app.Dialog;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class ATListenerS656S0100000_52 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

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

    public ATListenerS656S0100000_52(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$0(ATListenerS656S0100000_52 aTListenerS656S0100000_52, View view, MotionEvent motionEvent) {
        if (((NLEImagePreviewView) aTListenerS656S0100000_52.l0).getCurTemplateData() != null) {
            C1H2B c1h2b = ((NLEImagePreviewView) aTListenerS656S0100000_52.l0).g;
            Intrinsics.checkNotNull(motionEvent);
            c1h2b.onTouchEvent(motionEvent);
            return true;
        }
        return true;
    }

    public static final boolean onTouch$1(ATListenerS656S0100000_52 aTListenerS656S0100000_52, View view, MotionEvent motionEvent) {
        View view2;
        View viewLIZ;
        C2381221I3h c2381221I3h = (C2381221I3h) aTListenerS656S0100000_52.l0;
        if (c2381221I3h.LJI) {
            view2 = c2381221I3h.LIZJ;
        } else if (c2381221I3h.LJII) {
            view2 = c2381221I3h.LIZLLL;
        } else {
            view2 = null;
        }
        if (view2 != null && (viewLIZ = C08M3.LIZ(motionEvent, view2)) != null) {
            viewLIZ.dispatchTouchEvent(motionEvent);
            return true;
        }
        Dialog dialog = ((C2381221I3h) aTListenerS656S0100000_52.l0).LJIJJ;
        if (dialog != null && dialog.isShowing()) {
            if (!((C2381221I3h) aTListenerS656S0100000_52.l0).LJIJJLI) {
                int[] iArr = new int[2];
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
                } else {
                    Arrays.fill(iArr, 0);
                }
                int[] iArr2 = new int[2];
                Window window = ((C2381221I3h) aTListenerS656S0100000_52.l0).LJIJJ.getWindow();
                if (window != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), iArr2);
                }
                motionEvent.offsetLocation(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
            }
            ((C2381221I3h) aTListenerS656S0100000_52.l0).LJIJJ.dispatchTouchEvent(motionEvent);
        } else {
            Activity activity = ((C2381221I3h) aTListenerS656S0100000_52.l0).LJJ;
            if (activity != null) {
                activity.dispatchTouchEvent(motionEvent);
                return false;
            }
        }
        return false;
    }
}
