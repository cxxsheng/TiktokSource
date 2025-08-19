package com.bytedance.android.live.messagewindow.framework.schedule.action;

import X.AbstractC1625780sIf;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS416S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class AbsAction<State> implements Runnable {
    public CallbackRunnable _d_p;
    public final AbstractC1625780sIf a;
    public final PropertyOwner<State> b;
    public final PropertyOwner c;

    public AbsAction(AbstractC1625780sIf cmd, State initState) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        Intrinsics.checkNotNullParameter(initState, "initState");
        this.a = cmd;
        PropertyOwner<State> propertyOwner = new PropertyOwner<>(initState, AFLambdaS416S0000000_3.get$arr$(2));
        this.b = propertyOwner;
        this.c = propertyOwner;
    }
}
