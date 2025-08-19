package com.bytedance.android.live.revlink.link.biz.component;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class AudioPunishComponent$attach$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AudioPunishComponent$attach$1(Object obj) {
        super(0, obj, AudioPunishComponent.class, "onSwitchSceneEvent", "onSwitchSceneEvent()V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((AudioPunishComponent) this.receiver).onSwitchSceneEvent();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }
}
