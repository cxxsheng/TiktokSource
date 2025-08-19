package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* renamed from: X.0WdM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final /* synthetic */ class RunnableC831810WdM implements Runnable {
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ LifecycleOwner b;
    public final /* synthetic */ Observer c;

    public /* synthetic */ RunnableC831810WdM(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, Observer observer) {
        this.a = fragmentActivity;
        this.b = lifecycleOwner;
        this.c = observer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentActivity fragmentActivity = this.a;
        C831880WdT.LIZJ(fragmentActivity).observe(this.b, this.c);
    }
}
