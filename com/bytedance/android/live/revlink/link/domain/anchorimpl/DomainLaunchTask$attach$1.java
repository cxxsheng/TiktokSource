package com.bytedance.android.live.revlink.link.domain.anchorimpl;

import X.C0P7B;
import X.C20993716yq;
import X.C643790P6w;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DomainLaunchTask$attach$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public DomainLaunchTask$attach$1(Object obj) {
        super(0, obj, DomainLaunchTask.class, "onSwitchScene", "onSwitchScene()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        DomainLaunchTask domainLaunchTask = (DomainLaunchTask) this.receiver;
        int scene = domainLaunchTask.b.getScene();
        if (scene != 1) {
            if (scene == 7) {
                C0P7B.LLLIZZ.getClass();
                C0P7B c0p7b = C643790P6w.LIZIZ;
                if (c0p7b != null) {
                    domainLaunchTask.a.LLJJ(new C20993716yq(c0p7b), 7, 6);
                }
            }
        } else {
            C0P7B.LLLIZZ.getClass();
            C0P7B c0p7b2 = C643790P6w.LIZJ;
            if (c0p7b2 != null) {
                domainLaunchTask.a.LLJJ(new C20993716yq(c0p7b2), 1, 2);
            }
        }
        if (!domainLaunchTask.a.LLILII()) {
            domainLaunchTask.a.LJJJJZI("switch scene");
        }
        domainLaunchTask.LJIILL();
    }
}
