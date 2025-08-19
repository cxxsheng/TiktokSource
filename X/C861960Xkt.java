package X;

import Y.ACallableS408S0100000_21;
import android.view.View;
import bolts.Task;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xkt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861960Xkt extends SearchBasePresenter {
    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        String str;
        Runnable runnable = new Runnable() { // from class: X.0Xku
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Task.callInBackground(new ACallableS408S0100000_21(this.a, 1));
            }
        };
        View viewRootView = getQContext().getUiManager().rootView();
        Aweme aweme = getAweme();
        if (aweme == null || (str = aweme.fp) == null) {
            str = "";
        }
        C1192970h2a.LIZIZ(viewRootView, runnable, str, Boolean.TRUE);
    }
}
