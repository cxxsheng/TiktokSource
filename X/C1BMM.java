package X;

import android.os.Build;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1BMM, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BMM implements Runnable {
    public CallbackRunnable _d_p;
    public float a;
    public float b;
    public final /* synthetic */ C1BML c;

    @Override // java.lang.Runnable
    public final void run() {
        if (Build.VERSION.SDK_INT >= 24) {
            if (this.c.b.performLongClick(this.a, this.b)) {
                this.c.j = true;
            }
        } else {
            if (!this.c.b.performLongClick()) {
                return;
            }
            this.c.j = true;
        }
    }

    public C1BMM(C1BML c1bml) {
        this.c = c1bml;
    }
}
