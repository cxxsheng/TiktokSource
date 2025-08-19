package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.0hvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class RunnableC1227020hvV implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ SearchBottomSheetBehavior c;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        ViewDragHelper viewDragHelper = this.c.l;
        if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
            ViewCompat.postOnAnimation(this.a, this);
            if (this.b == 4) {
                int top = this.a.getTop();
                SearchBottomSheetBehavior searchBottomSheetBehavior = this.c;
                if (top == searchBottomSheetBehavior.g && !searchBottomSheetBehavior.i) {
                    C1199820hDd.LJIILJJIL = System.currentTimeMillis();
                    C1199810hDc.LIZ();
                    this.c.i = true;
                    return;
                }
                return;
            }
            return;
        }
        this.c.setStateInternal(this.b);
    }

    public RunnableC1227020hvV(SearchBottomSheetBehavior searchBottomSheetBehavior, View view, int i) {
        this.c = searchBottomSheetBehavior;
        this.a = view;
        this.b = i;
    }
}
