package com.bytedance.android.live.messagewindow.preview.widget;

import X.C1528505rs;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public /* synthetic */ class PreviewMsgWinBottomRightWidget$onLoad$5$1 extends FunctionReferenceImpl implements Function1<C1528505rs, Unit> {
    public PreviewMsgWinBottomRightWidget$onLoad$5$1(Object obj) {
        super(1, obj, PreviewMsgWinBottomRightWidget.class, "onEvent", "onEvent(Lcom/bytedance/android/live/core/tetris/layer/core/event/LayerEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1528505rs c1528505rs) {
        invoke2(c1528505rs);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1528505rs p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PreviewMsgWinBottomRightWidget) this.receiver).onEvent(p0);
    }
}
