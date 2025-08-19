package X;

import android.os.Handler;
import com.bytedance.live.richcontent.utils.MainThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rWA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1595710rWA implements Runnable, InterfaceC1577670r34 {
    public CallbackRunnable _d_p;
    public final C1592980rRl a;
    public final InterfaceC1595970rWa b;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b == null) {
            return;
        }
        ((Handler) MainThreadUtils.LIZ.getValue()).post(new Runnable() { // from class: X.0rWD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RunnableC1595710rWA runnableC1595710rWA = this.a;
                runnableC1595710rWA.b.LIZLLL(runnableC1595710rWA.a);
            }
        });
    }

    public RunnableC1595710rWA(InterfaceC1595970rWa interfaceC1595970rWa, C1592980rRl result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.a = result;
        this.b = interfaceC1595970rWa;
    }
}
