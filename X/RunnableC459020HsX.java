package X;

import com.bytedance.mira.plugin.Plugin;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC459020HsX implements Runnable {
    public CallbackRunnable _d_p;
    public final Plugin a;
    public final C459040HsZ b;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJIILIIL(new C459080Hsd(this));
    }

    public RunnableC459020HsX(Plugin plugin, C459040HsZ c459040HsZ) {
        this.a = plugin;
        this.b = c459040HsZ;
    }
}
