package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvComponentUIWidget$initView$7 extends FunctionReferenceImpl implements Function0<Unit> {
    public KtvComponentUIWidget$initView$7(Object obj) {
        super(0, obj, KtvComponentUIWidget.class, "switchUiByKtvChallenge", "switchUiByKtvChallenge()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        KtvComponentUIWidget ktvComponentUIWidget = (KtvComponentUIWidget) this.receiver;
        ktvComponentUIWidget.getClass();
        if (KtvComponentUIWidget.Th()) {
            ktvComponentUIWidget.ai();
        } else {
            ktvComponentUIWidget.Zh();
        }
    }
}
