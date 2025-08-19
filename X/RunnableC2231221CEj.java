package X;

import android.os.Bundle;
import android.os.IBinder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;

/* renamed from: X.1CEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class RunnableC2231221CEj implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ Bundle b;
    public final /* synthetic */ C2231201CEh c;

    @Override // java.lang.Runnable
    public final void run() {
        Iterator<IBinder> it = this.c.LIZLLL.b.keySet().iterator();
        while (it.hasNext()) {
            this.c.LJI(this.c.LIZLLL.b.get(it.next()), this.a, this.b);
        }
    }

    public RunnableC2231221CEj(C2231201CEh c2231201CEh, String str, Bundle bundle) {
        this.c = c2231201CEh;
        this.a = str;
        this.b = bundle;
    }
}
