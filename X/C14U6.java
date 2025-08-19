package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.14U6, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14U6 {
    public final float LIZ;
    public final Runnable LIZIZ;
    public final C14U5 LIZJ = new Runnable() { // from class: X.14U5
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            Runtime runtime = Runtime.getRuntime();
            long jMaxMemory = runtime.maxMemory();
            float fFreeMemory = runtime.totalMemory() - runtime.freeMemory();
            C14U6 c14u6 = this.a;
            if (fFreeMemory > jMaxMemory * c14u6.LIZ) {
                c14u6.LIZIZ.run();
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [X.14U5] */
    public C14U6(float f, C14U7 c14u7) {
        this.LIZ = f;
        this.LIZIZ = c14u7;
    }
}
