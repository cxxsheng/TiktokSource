package X;

import android.view.View;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.10qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class RunnableC19415710qu implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IProfileCardEntryView a;
    public final /* synthetic */ Runnable b;

    public RunnableC19415710qu(IProfileCardEntryView iProfileCardEntryView, RunnableC1036080cxX runnableC1036080cxX) {
        this.a = iProfileCardEntryView;
        this.b = runnableC1036080cxX;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TimonTransmit.android_view_View_removeCallbacks((View) this.a, this.b);
    }
}
