package X;

import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.05MK, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05MK implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C05MJ a;
    public final /* synthetic */ boolean b;

    public C05MK(C05MJ c05mj, boolean z) {
        this.a = c05mj;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CommonItemView commonItemView = this.a.c;
        if (commonItemView != null) {
            commonItemView.setChecked(this.b);
        }
    }
}
