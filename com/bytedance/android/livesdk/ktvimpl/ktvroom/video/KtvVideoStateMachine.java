package com.bytedance.android.livesdk.ktvimpl.ktvroom.video;

import X.AbstractC315830CJm;
import X.AbstractC658900Pm9;
import X.AbstractC909630Zfa;
import X.C0CKB;
import X.C909600ZfX;
import com.bytedance.android.live.core.utils.StateMachine;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvVideoStateMachine {
    public final boolean LIZ;
    public final Function1<AbstractC909630Zfa<? extends AbstractC658900Pm9, ? extends AbstractC315830CJm, ? extends C0CKB>, Unit> LIZIZ;
    public final StateMachine<AbstractC658900Pm9, AbstractC315830CJm, C0CKB> LIZJ;

    public final void LIZ(AbstractC315830CJm event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZJ.transition(event, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public KtvVideoStateMachine(boolean z, Function1<? super AbstractC909630Zfa<? extends AbstractC658900Pm9, ? extends AbstractC315830CJm, ? extends C0CKB>, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = z;
        this.LIZIZ = listener;
        this.LIZJ = C909600ZfX.LIZ(new ALambdaS937S0100000_53(this, 49));
    }
}
