package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import t.TimonTransmit;

/* renamed from: X.0xbp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1829860xbp implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1829840xbn a;
    public final /* synthetic */ Function0 b;

    public RunnableC1829860xbp(C1829840xbn c1829840xbn, Function0 function0) {
        this.a = c1829840xbn;
        this.b = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TimonTransmit.android_view_View_post(this.a.LIZIZ(), new Runnable() { // from class: X.0xbt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function0 function0 = this.a.b;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
    }
}
