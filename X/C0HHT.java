package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HHT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HHT implements Runnable {
    public static final C0HHT a = new C0HHT();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C0HHU.LIZ.set(C0HHR.LIZIZ(AppContextManager.INSTANCE.getApplicationContext()));
    }
}
