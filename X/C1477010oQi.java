package X;

import com.bytedance.android.live.broadcastgame.opengame.runtime.OpenApiSupportPluginRuntime;
import com.bytedance.android.live.core.utils.StateMachine;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477010oQi {
    public final C1464590o6g LIZ;
    public final InterfaceC1466590o9u LIZIZ;
    public final Function1<AbstractC1465510o8A, Unit> LIZJ;
    public final StateMachine<AbstractC1478310oSo, AbstractC1465510o8A, AbstractC1477020oQj> LIZLLL;

    public final void LIZ(AbstractC1465510o8A event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZLLL.transition(event, null);
    }

    public C1477010oQi(C1464590o6g gameInfo, OpenApiSupportPluginRuntime pluginLifecycle, Function1 function1) {
        Intrinsics.checkNotNullParameter(gameInfo, "gameInfo");
        Intrinsics.checkNotNullParameter(pluginLifecycle, "pluginLifecycle");
        this.LIZ = gameInfo;
        this.LIZIZ = pluginLifecycle;
        this.LIZJ = function1;
        this.LIZLLL = C909600ZfX.LIZ(new ALambdaS914S0100000_30(this, 631));
    }
}
