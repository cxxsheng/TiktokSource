package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0YTS, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YTS {
    public static final boolean LIZIZ(Aweme aweme) {
        if (aweme == null || !C1670660tT3.LIZ(aweme) || aweme.getAwemeType() != 0) {
            return false;
        }
        return true;
    }

    public static final void LIZ(int i, int i2, final View view) {
        ViewGroup.LayoutParams layoutParams;
        View view2;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        Object parent = view.getParent();
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            Integer numValueOf = Integer.valueOf(view2.getWidth());
            if (numValueOf.intValue() > 0) {
                int iIntValue = numValueOf.intValue();
                Integer numValueOf2 = Integer.valueOf(view2.getHeight());
                if (numValueOf2.intValue() > 0) {
                    int iIntValue2 = numValueOf2.intValue();
                    if (i > 0 && i2 > 0) {
                        layoutParams.width = iIntValue;
                        layoutParams.height = (iIntValue * i2) / i;
                    } else if (iIntValue > 0 && iIntValue2 > 0) {
                        layoutParams.width = view2.getWidth();
                        layoutParams.height = view2.getHeight();
                    }
                    if (view.isInLayout()) {
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0YTU
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                view.requestLayout();
                            }
                        });
                    } else {
                        view.requestLayout();
                    }
                }
            }
        }
    }
}
