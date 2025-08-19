package com.bytedance.android.live.soloktv.controller;

import X.AbstractC653120Pcp;
import X.InterfaceC653150Pcs;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public abstract class MultiActionHandler<T extends AbstractC653120Pcp> implements InterfaceC653150Pcs<T> {
    public List<Class<? extends AbstractC653120Pcp>> declareAction() {
        return null;
    }

    public abstract /* synthetic */ void handle(T t2);

    @Override // X.InterfaceC653150Pcs
    public void onClear() {
    }

    public final boolean transitionSingAction(AbstractC653120Pcp action) {
        Intrinsics.checkNotNullParameter(action, "action");
        handle(action);
        return true;
    }
}
