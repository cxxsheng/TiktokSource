package X;

import com.bytedance.android.live.core.utils.StateMachine;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rqx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1608600rqx {
    public final StateMachine<C1IT7, AbstractC1608570rqu, C1IT1> LIZ;

    public final void LIZ(AbstractC1608570rqu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ.transition(event, null);
    }

    public C1608600rqx(C1608540rqr controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = C909600ZfX.LIZ(new ALambdaS936S0100000_52(controller, 71));
    }
}
