package com.bytedance.android.ecom.arch.slice.render.elements.list;

import X.C359550DwU;
import X.C359560DwV;
import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import kotlin.jvm.internal.ALambdaS532S0200000_7;

/* loaded from: classes53.dex */
public final class SlcListElementViewManager$onScrollListener$1 extends RecyclerView.OnScrollListener {
    public final /* synthetic */ C359550DwU a;

    public SlcListElementViewManager$onScrollListener$1(C359550DwU c359550DwU) {
        this.a = c359550DwU;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        IAction iAction = this.a.Q4;
        if (iAction == null || recyclerView.getScrollState() == 0) {
            return;
        }
        super.onScrolled(recyclerView, i, i2);
        C359550DwU c359550DwU = this.a;
        C359560DwV c359560DwV = c359550DwU.R4;
        if (c359560DwV == null) {
            c359560DwV = new C359560DwV();
            c359550DwU.R4 = c359560DwV;
        }
        long scrollCallbackThreshold = iAction.getScrollCallbackThreshold();
        ALambdaS532S0200000_7 aLambdaS532S0200000_7 = new ALambdaS532S0200000_7(this, iAction, 22);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - c359560DwV.LIZ >= scrollCallbackThreshold) {
            aLambdaS532S0200000_7.invoke();
            c359560DwV.LIZ = jElapsedRealtime;
        }
    }
}
