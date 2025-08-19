package com.bytedance.android.livesdk.ktvimpl.ktvroom.widget;

import com.bytedance.android.livesdkapi.model.SeiAppData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public /* synthetic */ class KtvRoomGuestWidget$realOnCreate$videoSeiCallback$1 extends FunctionReferenceImpl implements Function1<SeiAppData, Unit> {
    public KtvRoomGuestWidget$realOnCreate$videoSeiCallback$1(Object obj) {
        super(1, obj, KtvRoomGuestWidget.class, "talkStateUpdatedBySei", "talkStateUpdatedBySei(Lcom/bytedance/android/livesdkapi/model/SeiAppData;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SeiAppData seiAppData) {
        invoke2(seiAppData);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SeiAppData seiAppData) {
        ((KtvRoomGuestWidget) this.receiver).Gl(seiAppData);
    }
}
