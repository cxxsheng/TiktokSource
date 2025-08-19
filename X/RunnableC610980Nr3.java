package X;

import com.bytedance.android.window.shop.widget.ECWindowTabLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;

/* renamed from: X.0Nr3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC610980Nr3 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ECWindowTabLayout a;

    public RunnableC610980Nr3(ECWindowTabLayout eCWindowTabLayout) {
        this.a = eCWindowTabLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ECWindowTabLayout eCWindowTabLayout = this.a;
        ((ArrayList) eCWindowTabLayout.a).add(0, eCWindowTabLayout.d);
        ECWindowTabLayout eCWindowTabLayout2 = this.a;
        super/*com.bytedance.android.ui.base.widget.tablayout.ECTabLayout*/.addOnTabSelectedListener(eCWindowTabLayout2.c);
    }
}
