package com.bytedance.android.livesdk.ktvimpl.ktvroom.view.previewsongs;

import X.AbstractC651110PZa;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvPreviewSongsWidget$initData$1 extends FunctionReferenceImpl implements Function1<AbstractC651110PZa, Unit> {
    public KtvPreviewSongsWidget$initData$1(Object obj) {
        super(1, obj, KtvPreviewSongsWidget.class, "onRefreshEvent", "onRefreshEvent(Lcom/bytedance/android/livesdk/ktvimpl/ktvroom/previewsongs/KtvPreviewSongsViewModel$RefreshPreviewCard;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC651110PZa abstractC651110PZa) {
        invoke2(abstractC651110PZa);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC651110PZa p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((KtvPreviewSongsWidget) this.receiver).onRefreshEvent(p0);
    }
}
