package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0hvT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1227000hvT implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ VisualSearchBehavior<V> c;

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

    public RunnableC1227000hvT(VisualSearchBehavior visualSearchBehavior, View mView, int i) {
        Intrinsics.checkNotNullParameter(mView, "mView");
        this.c = visualSearchBehavior;
        this.a = mView;
        this.b = i;
    }
}
