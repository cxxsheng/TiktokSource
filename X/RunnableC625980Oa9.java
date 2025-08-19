package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;

/* renamed from: X.0Oa9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC625980Oa9 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a = true;
    public final /* synthetic */ int b;
    public final /* synthetic */ C625990OaA c;

    @Override // java.lang.Runnable
    public final void run() {
        C625990OaA c625990OaA = this.c;
        int i = c625990OaA.LJFF;
        if (this.a) {
            int i2 = this.b;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                c625990OaA.LJFF = 0;
                            } else {
                                c625990OaA.LJFF = 7;
                            }
                        } else {
                            c625990OaA.LJFF = 6;
                        }
                    } else {
                        c625990OaA.LJFF = 5;
                    }
                } else if (c625990OaA.LIZJ) {
                    c625990OaA.LJFF = 4;
                } else {
                    c625990OaA.LJFF = 2;
                }
            } else if (c625990OaA.LIZJ) {
                c625990OaA.LJFF = 3;
            } else {
                c625990OaA.LJFF = 1;
            }
        } else {
            c625990OaA.LJFF = 0;
            c625990OaA.LJIIIIZZ = 0;
            ((ArrayList) c625990OaA.LJIIJ).clear();
        }
        C625990OaA c625990OaA2 = this.c;
        if (i != c625990OaA2.LJFF) {
            c625990OaA2.LIZIZ.postDelayed(new Runnable() { // from class: X.0OaD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c.LJFF();
                }
            }, 1000L);
        }
    }

    public RunnableC625980Oa9(C625990OaA c625990OaA, int i) {
        this.c = c625990OaA;
        this.b = i;
    }
}
