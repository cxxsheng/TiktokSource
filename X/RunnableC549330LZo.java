package X;

import android.view.View;
import com.ss.android.ugc.aweme.videoanalyzeentrance.v2.PrivateStatusSettingNewStyleView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0LZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC549330LZo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PrivateStatusSettingNewStyleView a;
    public final /* synthetic */ View b;

    public RunnableC549330LZo(View view, PrivateStatusSettingNewStyleView privateStatusSettingNewStyleView) {
        this.a = privateStatusSettingNewStyleView;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        int measuredWidth = 0;
        if (this.a.LJIILL().getVisibility() == 0 && (view = this.a.q) != null && view.getVisibility() == 0) {
            measuredWidth = this.b.getMeasuredWidth();
        }
        this.a.i.getViewModel().n.setValue(Float.valueOf(measuredWidth));
    }
}
