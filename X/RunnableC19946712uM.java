package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;

/* renamed from: X.12uM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC19946712uM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ C19948512ue b;

    public RunnableC19946712uM(C19948512ue c19948512ue, String str) {
        this.a = str;
        this.b = c19948512ue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (C19946512uK.c.contains(this.a)) {
            final String str = this.a;
            final C19948512ue c19948512ue = this.b;
            C19946012uF.LIZ(new Runnable() { // from class: X.12uN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Set<String> set = C19955112vi.LIZ;
                    C19955112vi.LIZ(str, c19948512ue);
                }
            });
        }
        if (C19946512uK.d.contains(this.a)) {
            final String str2 = this.a;
            final C19948512ue c19948512ue2 = this.b;
            C19946012uF.LIZ(new Runnable() { // from class: X.02Do
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C595102Dq.LIZ().LIZIZ(str2, c19948512ue2);
                }
            });
        }
    }
}
