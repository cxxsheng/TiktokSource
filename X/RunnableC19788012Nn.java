package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.cjpay.hostimpl.container.CJLiveDummyActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.12Nn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19788012Nn implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CJLiveDummyActivity a;
    public final /* synthetic */ Fragment b;
    public final /* synthetic */ boolean c;

    public RunnableC19788012Nn(CJLiveDummyActivity cJLiveDummyActivity, Fragment fragment, boolean z) {
        this.a = cJLiveDummyActivity;
        this.b = fragment;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CJLiveDummyActivity cJLiveDummyActivity = this.a;
        Object obj = cJLiveDummyActivity.b;
        Fragment fragment = this.b;
        boolean z = this.c;
        synchronized (obj) {
            cJLiveDummyActivity.a = null;
            super/*com.ss.android.ugc.aweme.live.LiveDummyActivity*/.addNewFragment(fragment, z);
        }
    }
}
