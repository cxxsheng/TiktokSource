package X;

import Y.ASListenerS14S0100000_23;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0baM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983270baM extends C858520XfL {
    public final InterfaceC983260baL a;
    public boolean b;
    public RecyclerView c;
    public long d;
    public final ASListenerS14S0100000_23 e;

    public C983270baM(InterfaceC983260baL clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.a = clickListener;
        this.e = new ASListenerS14S0100000_23(this, 1);
    }

    public final void LIZ(RecyclerView recyclerView) {
        this.c = recyclerView;
        if (recyclerView != null) {
            recyclerView.addOnItemTouchListener(this);
        }
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(this.e);
        }
    }

    @Override // X.C858520XfL, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e, "e");
        if (e.getAction() == 0) {
            this.d = System.currentTimeMillis();
        } else if (e.getAction() == 1) {
            if (System.currentTimeMillis() - this.d <= 500 && !this.b) {
                CrashlyticsWrapper.log("C2FeedClick", "recognition feed click");
                this.a.LIZ();
            }
            this.d = 0L;
        }
        return super.onInterceptTouchEvent(rv, e);
    }
}
