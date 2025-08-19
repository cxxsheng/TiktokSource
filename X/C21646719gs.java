package X;

import Y.ARunnableS365S0100000_29;
import android.R;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.GlobalProxyLancet;
import t.TimonTransmit;

/* renamed from: X.19gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21646719gs extends C21646919gu {
    public final View LIZ;

    public void LIZ() {
        View view = this.LIZ;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.LIZ.getWindowToken(), 0);
        }
    }

    public void LIZIZ() {
        View viewFindFocus = this.LIZ;
        if (viewFindFocus == null) {
            return;
        }
        if (!viewFindFocus.isInEditMode() && !viewFindFocus.onCheckIsTextEditor()) {
            viewFindFocus = viewFindFocus.getRootView().findFocus();
            if (viewFindFocus == null && (viewFindFocus = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.getRootView(), R.id.content)) == null) {
                return;
            }
        } else {
            viewFindFocus.requestFocus();
        }
        if (viewFindFocus.hasWindowFocus()) {
            TimonTransmit.android_view_View_post(viewFindFocus, new ARunnableS365S0100000_29(viewFindFocus, 0));
        }
    }

    public C21646719gs(View view) {
        this.LIZ = view;
    }
}
