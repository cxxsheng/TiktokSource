package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.0hve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class RunnableC1227110hve implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ SearchAbstractBottomSheetBehavior c;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        ViewDragHelper viewDragHelper = this.c.k;
        if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
            ViewCompat.postOnAnimation(this.a, this);
            if (this.b == 4) {
                int top = this.a.getTop();
                SearchAbstractBottomSheetBehavior searchAbstractBottomSheetBehavior = this.c;
                if (top == searchAbstractBottomSheetBehavior.f && !searchAbstractBottomSheetBehavior.h) {
                    C1199820hDd.LJIILJJIL = System.currentTimeMillis();
                    C1199810hDc.LIZ();
                    this.c.h = true;
                    return;
                }
                return;
            }
            return;
        }
        this.c.setStateInternal(this.b);
    }

    public RunnableC1227110hve(SearchAbstractBottomSheetBehavior searchAbstractBottomSheetBehavior, View view, int i) {
        this.c = searchAbstractBottomSheetBehavior;
        this.a = view;
        this.b = i;
    }
}
