package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HHJ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0HHJ {
    public int LIZ;
    public final C0HHK LIZIZ;

    public abstract void LIZ();

    public abstract void LIZIZ();

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0HHK] */
    public C0HHJ() {
        this.LIZ = 30000;
        this.LIZIZ = new Runnable() { // from class: X.0HHK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C0HHI.b) {
                    C0HHI.b = false;
                    this.a.LIZ();
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0HHK] */
    public C0HHJ(int i) {
        this.LIZIZ = new Runnable() { // from class: X.0HHK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C0HHI.b) {
                    C0HHI.b = false;
                    this.a.LIZ();
                }
            }
        };
        this.LIZ = 30000;
    }
}
