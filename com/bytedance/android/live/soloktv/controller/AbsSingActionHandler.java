package com.bytedance.android.live.soloktv.controller;

import X.AbstractC653120Pcp;
import X.AbstractC653140Pcr;
import X.InterfaceC653150Pcs;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public abstract class AbsSingActionHandler<T extends AbstractC653120Pcp> implements InterfaceC653150Pcs<T> {
    public AbstractC653140Pcr actionController;
    public final ViewGroup container;
    public final Context context;
    public final LifecycleOwner owner;

    public abstract /* synthetic */ void handle(T t2);

    public abstract void initFuntionView();

    @Override // X.InterfaceC653150Pcs
    public void onClear() {
    }

    public final AbstractC653140Pcr getActionController() {
        return this.actionController;
    }

    public final ViewGroup getContainer() {
        return this.container;
    }

    public final Context getContext() {
        return this.context;
    }

    public final LifecycleOwner getOwner() {
        return this.owner;
    }

    public final void setActionController(AbstractC653140Pcr abstractC653140Pcr) {
        this.actionController = abstractC653140Pcr;
    }

    public void sendAction(AbstractC653120Pcp action) {
        Intrinsics.checkNotNullParameter(action, "action");
        AbstractC653140Pcr abstractC653140Pcr = this.actionController;
        if (abstractC653140Pcr != null) {
            abstractC653140Pcr.LIZ(action);
        }
    }

    public final boolean transitionSingAction(AbstractC653120Pcp action) {
        Intrinsics.checkNotNullParameter(action, "action");
        handle(action);
        return true;
    }

    public AbsSingActionHandler(LifecycleOwner owner, ViewGroup container) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(container, "container");
        this.owner = owner;
        this.container = container;
        this.context = container.getContext();
    }
}
