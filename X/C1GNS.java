package X;

import android.view.Choreographer;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GNS, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GNS {
    public static final C1GNO LIZ = new C1GNO();

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1GNQ] */
    public static C1GNQ LIZ(final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final C1GNO c1gno = LIZ;
        c1gno.getClass();
        ((ArrayList) c1gno.LJ).add(callback);
        if (!c1gno.LJFF) {
            c1gno.LJFF = true;
            Choreographer.getInstance().postFrameCallback(c1gno.LJI);
        }
        return new AutoCloseable() { // from class: X.1GNQ
            @Override // java.lang.AutoCloseable
            public final void close() {
                ((ArrayList) c1gno.LJ).remove(callback);
                C1GNO c1gno2 = c1gno;
                if (((ArrayList) c1gno2.LIZLLL).isEmpty() && ((ArrayList) c1gno2.LJ).isEmpty()) {
                    c1gno2.LJFF = false;
                    Choreographer.getInstance().removeFrameCallback(c1gno2.LJI);
                    QmiHandler.removeCallbacksAndMessages2(c1gno2.LIZ, null);
                    c1gno2.LIZIZ = -1L;
                    c1gno2.LIZJ = -1L;
                }
            }
        };
    }
}
