package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1GoR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2347721GoR {
    public final C046R LIZ;

    public AbstractC2347721GoR(C046R floatingContainer) {
        Intrinsics.checkNotNullParameter(floatingContainer, "floatingContainer");
        this.LIZ = floatingContainer;
    }

    public final void LIZIZ(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        TimonTransmit.android_view_View_post(this.LIZ, new Runnable(action) { // from class: X.1GoT
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(action, "function");
                this.a = action;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
    }

    public final C2335081GLv LIZ(C2335081GLv area) {
        Intrinsics.checkNotNullParameter(area, "area");
        if (Intrinsics.areEqual(area, C2335081GLv.LJ)) {
            return new C2335081GLv(0, 0, this.LIZ.getWidth(), this.LIZ.getHeight());
        }
        return area;
    }
}
