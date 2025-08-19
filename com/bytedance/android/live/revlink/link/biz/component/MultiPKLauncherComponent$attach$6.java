package com.bytedance.android.live.revlink.link.biz.component;

import X.AbstractC20930516oe;
import X.C20900316jm;
import X.InterfaceC20912116lg;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.revlink.link.domain.anchorimpl.AlertBizType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiPKLauncherComponent$attach$6 extends FunctionReferenceImpl implements Function0<Unit> {
    public MultiPKLauncherComponent$attach$6(Object obj) {
        super(0, obj, MultiPKLauncherComponent.class, "onPkStateChange", "onPkStateChange()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        LiveData<AbstractC20930516oe> liveDataN61;
        AbstractC20930516oe value;
        MultiPKLauncherComponent multiPKLauncherComponent = (MultiPKLauncherComponent) this.receiver;
        multiPKLauncherComponent.getClass();
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(multiPKLauncherComponent);
        if (interfaceC20912116lgLJJL != null && (liveDataN61 = interfaceC20912116lgLJJL.n61()) != null && (value = liveDataN61.getValue()) != null && value.LIZIZ()) {
            multiPKLauncherComponent.a.mj0().LIZLLL(AlertBizType.BattleInvite);
        }
    }
}
