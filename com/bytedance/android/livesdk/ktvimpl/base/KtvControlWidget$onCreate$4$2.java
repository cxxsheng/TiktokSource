package com.bytedance.android.livesdk.ktvimpl.base;

import X.C0C5M;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class KtvControlWidget$onCreate$4$2 extends FunctionReferenceImpl implements Function1<C0C5M, Unit> {
    public KtvControlWidget$onCreate$4$2(Object obj) {
        super(1, obj, KtvControlWidget.class, "handleVideoSceneChange", "handleVideoSceneChange(Lcom/bytedance/android/livesdk/chatroom/viewmodel/SwitchSceneWithPlayModeEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0C5M c0c5m) {
        invoke2(c0c5m);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0C5M p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        KtvControlWidget ktvControlWidget = (KtvControlWidget) this.receiver;
        ktvControlWidget.getClass();
        if (p0.LIZ == 8 && p0.LIZJ == 63) {
            ktvControlWidget.l = true;
        } else {
            ktvControlWidget.l = false;
        }
    }
}
