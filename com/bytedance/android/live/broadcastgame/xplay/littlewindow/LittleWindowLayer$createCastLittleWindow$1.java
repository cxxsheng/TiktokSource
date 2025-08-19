package com.bytedance.android.live.broadcastgame.xplay.littlewindow;

import X.InterfaceC1467510oBO;
import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final /* synthetic */ class LittleWindowLayer$createCastLittleWindow$1 extends FunctionReferenceImpl implements Function1<ViewGroup, Unit> {
    public LittleWindowLayer$createCastLittleWindow$1(Object obj) {
        super(1, obj, InterfaceC1467510oBO.class, "onCreateView", "onCreateView(Landroid/view/ViewGroup;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ViewGroup viewGroup) {
        invoke2(viewGroup);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ViewGroup p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InterfaceC1467510oBO) this.receiver).LIZ(p0);
    }
}
