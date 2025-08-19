package com.bytedance.android.live.profile.event;

import X.C954440apr;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import kotlin.jvm.internal.AFLambdaS435S0000000_22;

/* loaded from: classes16.dex */
public final class EventHub {
    public final PropertyOwner<C954440apr> LIZ;
    public final PropertyOwner<C954440apr> LIZIZ;

    public EventHub() {
        SpreadStateType spreadStateType = SpreadStateType.Close;
        this.LIZ = new PropertyOwner<>(new C954440apr(spreadStateType), AFLambdaS435S0000000_22.get$arr$(51));
        this.LIZIZ = new PropertyOwner<>(new C954440apr(spreadStateType), AFLambdaS435S0000000_22.get$arr$(50));
    }
}
